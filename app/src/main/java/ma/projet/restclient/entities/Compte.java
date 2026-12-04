package ma.projet.restclient.entities;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

import com.google.gson.annotations.SerializedName;

@Root(name = "compte")
public class Compte {

    @Element(name = "id", required = false)
    @SerializedName("id")
    private Long id;

    @Element(name = "solde")
    @SerializedName("solde")
    private double solde;

    @Element(name = "type")
    @SerializedName("type")
    private String type;

    @Element(name = "dateCreation", required = false)
    @SerializedName("dateCreation")
    private String dateCreation;

    public Compte() {
    }

    public Compte(Long id, double solde, String type, String dateCreation) {
        this.id = id;
        this.solde = solde;
        this.type = type;
        this.dateCreation = dateCreation;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(String dateCreation) {
        this.dateCreation = dateCreation;
    }

    @Override
    public String toString() {
        return "Compte #" + id + " — " + solde + " DH (" + type + ")";
    }
}
