package servico;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ServicoCambio {

    private static final String API_KEY = "07b184c8663eebfd3c08d635";
    private final HttpClient client = HttpClient.newHttpClient();

    public double obterTaxa(String origem, String destino) throws Exception {

        String url = "https://v6.exchangerate-api.com/v6/"
                + API_KEY + "/latest/" + origem;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        String json = response.body();

        String busca = "\"" + destino + "\":";
        int inicio = json.indexOf(busca) + busca.length();
        int fim = json.indexOf(",", inicio);

        if (fim == -1) {
            fim = json.indexOf("}", inicio);
        }

        return Double.parseDouble(json.substring(inicio, fim));
    }
}