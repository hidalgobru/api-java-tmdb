import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TmdbApiClient {

	public static void main(String[] args) throws IOException, InterruptedException, URISyntaxException {
		String apiKey = System.getenv("TMDB_API_KEY");

		URI uri = new URI("https://api.themoviedb.org/3/movie/top_rated?api_key=" + apiKey);

		HttpRequest request = HttpRequest
				.newBuilder()
				.uri(uri)
            	.GET()
				.build();

		HttpClient client = HttpClient.newHttpClient();

		HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
		String json = response.body();

		//System.out.println("Response body: " + response.body()); - Imprimir o json

		List<String> titles = parseTitles(json);
		List<String> urlImages = parseUrlImages(json);

		System.out.println("Títulos dos Filmes:");
		titles.forEach(System.out::println);

		System.out.println("\nURLs dos Pôsteres:");
		urlImages.forEach(System.out::println);
	}

	private static List<String> parseTitles(String json) {
		List<String> titles = new ArrayList<>();

		Pattern pattern = Pattern.compile("\"title\":\"(.*?)\"");
		Matcher matcher = pattern.matcher(json);

		while (matcher.find()) {
			titles.add(matcher.group(1));
		}

		return titles;
	}

	private static List<String> parseUrlImages(String json) {
		List<String> urlImages = new ArrayList<>();

		Pattern pattern = Pattern.compile("\"poster_path\":\"(.*?)\"");
		Matcher matcher = pattern.matcher(json);

		while (matcher.find()) {
			urlImages.add(matcher.group(1));
		}

		return urlImages;

	}

}