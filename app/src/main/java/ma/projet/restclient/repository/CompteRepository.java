package ma.projet.restclient.repository;

import java.util.List;

import ma.projet.restclient.api.CompteService;
import ma.projet.restclient.api.RetrofitClient;
import ma.projet.restclient.entities.Compte;
import ma.projet.restclient.entities.CompteList;
import retrofit2.Call;

/**
 * Couche intermediaire entre l'UI et l'API : centralise les appels Retrofit.
 */
public class CompteRepository {

    private final CompteService service;

    public CompteRepository() {
        this(RetrofitClient.getService());
    }

    public CompteRepository(CompteService service) {
        this.service = service;
    }

    public Call<List<Compte>> getAllJson() {
        return service.getAllComptesJson();
    }

    public Call<CompteList> getAll() {
        return service.getAllComptesList();
    }

    public Call<Compte> add(Compte compte) {
        return service.addCompte(compte);
    }

    public Call<Compte> update(Long id, Compte compte) {
        return service.updateCompte(id, compte);
    }

    public Call<Void> delete(Long id) {
        return service.deleteCompte(id);
    }
}
