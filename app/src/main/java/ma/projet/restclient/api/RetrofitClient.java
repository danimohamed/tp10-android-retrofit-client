package ma.projet.restclient.api;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;

/**
 * Fabrique Retrofit : 10.0.2.2 correspond au localhost de la machine hote
 * vue depuis l'emulateur Android.
 */
public final class RetrofitClient {

    public static final String BASE_URL = "http://10.0.2.2:8082/";

    private static Retrofit retrofit;

    private RetrofitClient() {
    }

    public static Retrofit getInstance() {
        return getInstance(BASE_URL);
    }

    public static Retrofit getInstance(String baseUrl) {
        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BASIC);
        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(logging)
                .connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(10, TimeUnit.SECONDS)
                .build();

        retrofit = new Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(client)
                .addConverterFactory(new JsonFirstConverterFactory())
                .build();
        return retrofit;
    }

    public static CompteService getService() {
        return getInstance().create(CompteService.class);
    }
}
