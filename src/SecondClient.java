import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;


public class SecondClient {

    static void main() {
        // Начало адреса сервиса; код валюты допишем в конец
        String ratesBase = "https://open.er-api.com/v6/latest/";

        // Спрашиваем код валюты
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите код валюты: ");
        String name = sc.nextLine();

        // Убираем пробелы по краям и переводим код в заглавные буквы
        name = name.trim();
        name = name.toUpperCase();

        // Клиент — «браузер» внутри программы: отправляет запросы и ждёт ответов
        HttpClient client = HttpClient.newHttpClient();

        // Адрес из начала и кода валюты
        URI address = URI.create("https://open.er-api.com/v6/latest/" + name);

        // Готовый запрос с этим адресом
        HttpRequest request = HttpRequest.newBuilder(address).build();

        // Отправка запроса может не удаться — обрабатываем оба случая
        try {
            HttpResponse.BodyHandler<String> bodyAsString = HttpResponse.BodyHandlers.ofString();
            HttpResponse<String> response = client.send(request, bodyAsString);
            int code = response.statusCode();
            String body = response.body();

            System.out.println("Код: " + code);

            if (code == 200) {
                System.out.println("Символов в ответе: " + body.length());
                System.out.println("ответ: " + body);
            } else {
                System.out.println("Курсов нет: " + body);
            }                               // ← ✅ закрывает else
        } catch (IOException e) {           // ← теперь catch на своём месте
            System.out.println("Нет связи: " + e);
        } catch (InterruptedException e) {
            System.out.println("Ожидание прервали");
        }
    }
}

