package ma.projet.restclient.api;

import java.util.List;

import ma.projet.restclient.entities.Compte;
import ma.projet.restclient.entities.CompteList;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

/**
 * Interface Retrofit du service REST bancaire (JSON et XML).
 */
public interface CompteService {

    @GET("banque/comptes")
    Call<List<Compte>> getAllComptesJson();

    @GET("banque/comptes")
    Call<CompteList> getAllComptesXml();

    /** Liste JSON : le backend renvoie un objet {"compte":[...]}. */
    @GET("banque/comptes")
    Call<CompteList> getAllComptesList();

    @GET("banque/comptes/{id}")
    Call<Compte> getCompte(@Path("id") Long id);

    @POST("banque/comptes")
    Call<Compte> addCompte(@Body Compte compte);
    @PUT("banque/comptes/{id}")
    Call<Compte> updateCompte(@Path("id") Long id, @Body Compte compte);

    @DELETE("banque/comptes/{id}")
    Call<Void> deleteCompte(@Path("id") Long id);
}
