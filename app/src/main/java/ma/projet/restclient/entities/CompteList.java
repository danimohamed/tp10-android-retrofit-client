package ma.projet.restclient.entities;

import com.google.gson.annotations.SerializedName;

import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;

import java.util.List;

/**
 * Enveloppe renvoyee par l'API pour la liste des comptes.
 * Le backend recapitule la liste sous la forme {"compte":[...]} en JSON
 * et &lt;compte&gt;...&lt;/compte&gt; en XML.
 */
@Root(name = "comptes")
public class CompteList {

    @ElementList(inline = true, name = "compte", required = false)
    @SerializedName("compte")
    private List<Compte> comptes;

    public CompteList() {
    }

    public List<Compte> getComptes() {
        return comptes;
    }

    public void setComptes(List<Compte> comptes) {
        this.comptes = comptes;
    }
}
