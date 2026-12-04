package ma.projet.restclient;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import ma.projet.restclient.adapter.CompteAdapter;
import ma.projet.restclient.entities.Compte;
import ma.projet.restclient.entities.CompteList;
import ma.projet.restclient.repository.CompteRepository;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity implements CompteAdapter.CompteActionListener {

    private CompteRepository repository;
    private CompteAdapter adapter;
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        repository = new CompteRepository();
        status = findViewById(R.id.status);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CompteAdapter(this);
        recyclerView.setAdapter(adapter);

        FloatingActionButton fab = findViewById(R.id.fabAdd);
        fab.setOnClickListener(v -> showCompteDialog(null));

        loadComptes();
    }

    private void loadComptes() {
        setStatus("Chargement depuis " + ma.projet.restclient.api.RetrofitClient.BASE_URL);
        repository.getAll().enqueue(new Callback<CompteList>() {
            @Override
            public void onResponse(Call<CompteList> call, Response<CompteList> response) {
                List<Compte> comptes = response.isSuccessful() && response.body() != null
                        ? response.body().getComptes() : null;
                if (comptes == null) {
                    comptes = java.util.Collections.emptyList();
                }
                adapter.setComptes(comptes);
                double total = comptes.stream().mapToDouble(Compte::getSolde).sum();
                setStatus(String.format(Locale.FRENCH, "%d comptes — solde total %.2f DH (JSON)",
                        comptes.size(), total));
            }

            @Override
            public void onFailure(Call<CompteList> call, Throwable t) {
                setStatus("Echec reseau : " + t.getMessage());
            }
        });
    }

    private void setStatus(String text) {
        status.setText(text);
    }

    private void showCompteDialog(Compte existing) {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_compte, null);
        EditText etSolde = view.findViewById(R.id.etSolde);
        EditText etDate = view.findViewById(R.id.etDate);
        Spinner spType = view.findViewById(R.id.spType);

        ArrayAdapter<String> types = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, new String[]{"COURANT", "EPARGNE"});
        types.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spType.setAdapter(types);

        if (existing != null) {
            etSolde.setText(String.valueOf(existing.getSolde()));
            etDate.setText(existing.getDateCreation());
            spType.setSelection("EPARGNE".equals(existing.getType()) ? 1 : 0);
        } else {
            etDate.setText(new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date()));
        }

        new AlertDialog.Builder(this)
                .setTitle(existing == null ? "Nouveau compte" : "Modifier le compte")
                .setView(view)
                .setPositiveButton("Enregistrer", (d, w) -> {
                    String date = etDate.getText().toString().trim();
                    Compte compte = new Compte(
                            existing != null ? existing.getId() : null,
                            parseSolde(etSolde.getText().toString()),
                            spType.getSelectedItem().toString(),
                            date.isEmpty() ? null : date);
                    if (existing == null) {
                        repository.add(compte).enqueue(refreshCallback());
                    } else {
                        repository.update(existing.getId(), compte).enqueue(refreshCallback());
                    }
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private double parseSolde(String value) {
        try {
            return Double.parseDouble(value.replace(',', '.'));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private <T> Callback<T> refreshCallback() {
        return new Callback<T>() {
            @Override
            public void onResponse(Call<T> call, Response<T> response) {
                loadComptes();
            }

            @Override
            public void onFailure(Call<T> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Erreur : " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        };
    }

    @Override
    public void onUpdate(Compte compte) {
        showCompteDialog(compte);
    }

    @Override
    public void onDelete(Compte compte) {
        new AlertDialog.Builder(this)
                .setTitle("Supprimer le compte #" + compte.getId())
                .setMessage("Confirmer la suppression ?")
                .setPositiveButton("Supprimer", (d, w) ->
                        repository.delete(compte.getId()).enqueue(refreshCallback()))
                .setNegativeButton("Annuler", null)
                .show();
    }
}
