package ma.projet.restclient.api;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

import javax.xml.transform.stream.StreamSource;

import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.simplexml.SimpleXmlConverterFactory;

/**
 * Fabrique de convertisseurs : Gson pour JSON (le format de l'API REST)
 * et SimpleXML pour une reponse explicitement demandee en XML.
 * Permet a Retrofit de traiter les deux formats sans conflit.
 */
public class JsonFirstConverterFactory extends Converter.Factory {

    private final Converter.Factory json = GsonConverterFactory.create();
    private final Converter.Factory xml = SimpleXmlConverterFactory.createNonStrict();

    @Override
    public Converter<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotations, Retrofit retrofit) {
        return (Converter<ResponseBody, Object>) body -> {
            MediaType contentType = body.contentType();
            String media = contentType == null ? "application/json" : contentType.type() + "/" + contentType.subtype();
            if (media.contains("xml")) {
                String raw = body.string();
                return xml.responseBodyConverter(type, annotations, retrofit)
                        .convert(ResponseBody.create(raw, contentType));
            }
            return json.responseBodyConverter(type, annotations, retrofit).convert(body);
        };
    }

    @Override
    @SuppressWarnings("unchecked")
    public Converter<?, RequestBody> requestBodyConverter(Type type, Annotation[] parameterAnnotations,
                                                          Annotation[] methodAnnotations, Retrofit retrofit) {
        Converter<?, RequestBody> delegate =
                json.requestBodyConverter(type, parameterAnnotations, methodAnnotations, retrofit);
        return value -> ((Converter<Object, RequestBody>) delegate).convert(value);
    }
}
