import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;
import java.net.URISyntaxException;

public class TmdbApiClient {

	public static void main(String[] args) throws IOException, InterruptedException, URISyntaxException {

		// 1 - Guardar sua chave da API
		String apiKey = System.getenv("TMDB_API_KEY");

		// 2 - Montar a URL para os filmes Top Rated
		String url = "https://api.themoviedb.org/3/movie/top_rated?api_key=" + apiKey;

		// 3 - Criar o objeto URI (o endereço "oficial")
		URI uri = new URI(url);

		// 4 - Criar o objeto HttpRequest (a requisição)
		HttpRequest request = HttpRequest
				.newBuilder()
				.uri(uri)
            	.GET()
				.build();

		// 5 - Classe responsável por fazer uma requisição HTTP
		HttpClient client = HttpClient.newHttpClient();

		// 6 - Enviar a requisição e pegar a resposta
		HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

		// 7 - Imprimir o json
		System.out.println("Response body: " + response.body());
	}
}