# TP 10 — Client REST Android Retrofit (XML & JSON)

Application Android native (`ma.projet.restclient`) consommant l'API bancaire REST via **Retrofit 2**,
avec conversion **JSON (Gson)** et **XML (SimpleXML)**.

## Liste des comptes (données réelles de l'API)

![Liste des comptes](screenshots/01-app-comptes.png)

## Fonctionnalités

| Écran | Action |
|---|---|
| Liste | `GET /banque/comptes` — solde, type, date, solde total |
| Bouton **+** | `POST /banque/comptes` (dialogue solde/date/type) |
| **Modifier** | `PUT /banque/comptes/{id}` |
| **Supprimer** | `DELETE /banque/comptes/{id}` |

## Architecture

```
app/src/main/java/ma/projet/restclient
├── entities/     Compte (Gson + SimpleXML), CompteList
├── api/          CompteService (annotations @GET/@POST/@PUT/@DELETE),
│                 RetrofitClient (10.0.2.2:8082), JsonFirstConverterFactory
├── repository/   CompteRepository
├── adapter/      CompteAdapter (RecyclerView)
└── MainActivity.java
```

`res/xml/network_security_config.xml` autorise le trafic HTTP clair vers `10.0.2.2`
(localhost de la machine hôte vu depuis l'émulateur).

## Exécution

```bash
# 1. Backend REST (TP 7 : /banque/comptes) sur le port 8082
cd backend && java -jar ms-banque-jaxrs.jar

# 2. Application Android
gradle assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n ma.projet.restclient/.MainActivity
```

Testé sur l'émulateur `KSSIBA_Pixel_API_35` (Android API 35).
