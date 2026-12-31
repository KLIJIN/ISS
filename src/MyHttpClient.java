import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


public class MyHttpClient {

    public static void main() {
        HttpClient client = HttpClient.newHttpClient();
        URI address = URI.create("https://api.wheretheiss.at/v1/satellites/25544");
        HttpRequest request = HttpRequest.newBuilder(address).build();

        try {
            HttpResponse.BodyHandler<String> bodyAsString = HttpResponse.BodyHandlers.ofString();
            HttpResponse<String> response = client.send(request, bodyAsString);
            int code = response.statusCode();
            String body = response.body();

            System.out.println("Код: " + code);

            if (code == 200) {  // сначала код, потом тело
                System.out.println(body);
            } else {
                System.out.println("Сервер ответил кодом " + code + ": " + body);
            }

        } catch (IOException e) {
            System.out.println("Нет связи: " + e);
        } catch (InterruptedException e) {
            System.out.println("Ожидание прервали");
        }
    }

    public MyHttpClient() {
        System.out.println("constructor");
    }

}
