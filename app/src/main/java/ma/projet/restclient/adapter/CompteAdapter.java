package ma.projet.restclient.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import ma.projet.restclient.R;
import ma.projet.restclient.entities.Compte;

public class CompteAdapter extends RecyclerView.Adapter<CompteAdapter.CompteViewHolder> {

    public interface CompteActionListener {
        void onUpdate(Compte compte);

        void onDelete(Compte compte);
    }

    private final List<Compte> comptes = new ArrayList<>();
    private final CompteActionListener listener;

    public CompteAdapter(CompteActionListener listener) {
        this.listener = listener;
    }

    public void setComptes(List<Compte> list) {
        comptes.clear();
        if (list != null) {
            comptes.addAll(list);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CompteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_compte, parent, false);
        return new CompteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CompteViewHolder holder, int position) {
        Compte compte = comptes.get(position);
        holder.tvSolde.setText(String.format(Locale.FRENCH, "%.2f DH", compte.getSolde()));
        holder.tvInfos.setText(String.format(Locale.getDefault(), "#%s — %s — %s",
                compte.getId(), compte.getType(), compte.getDateCreation()));
        holder.btnUpdate.setOnClickListener(v -> listener.onUpdate(compte));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(compte));
    }

    @Override
    public int getItemCount() {
        return comptes.size();
    }

    static class CompteViewHolder extends RecyclerView.ViewHolder {
        final TextView tvSolde;
        final TextView tvInfos;
        final Button btnUpdate;
        final Button btnDelete;

        CompteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSolde = itemView.findViewById(R.id.tvSolde);
            tvInfos = itemView.findViewById(R.id.tvInfos);
            btnUpdate = itemView.findViewById(R.id.btnUpdate);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
