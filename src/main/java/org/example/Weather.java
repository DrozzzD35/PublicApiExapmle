package org.example;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Weather {

    public static void main(String[] args) throws URISyntaxException {
        try {
            HttpClient client = HttpClient.newHttpClient();

            String apiKey = "a3252327489db53eeeb82175771a3d65";

            String url = String.format(
                    "https://api.openweathermap.org/data/3.0/onecall?lat=33.44&lon=-94.04&appid=%s", apiKey
            );


            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI(url))
                    .GET()
                    .build();


            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if(response.statusCode() == 200){
                JsonObject weather = JsonParser.parseString(response.body()).getAsJsonObject();

                JsonObject current = weather.getAsJsonObject("current");
                double temp = current.get("temp").getAsDouble();
                System.out.println(temp);


            }

        }catch (Exception e){
            System.out.println("ошибка: " + e.getMessage());
        }



    }


}
