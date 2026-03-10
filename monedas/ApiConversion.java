package com.conversion.monedas;

import com.google.gson.Gson;


import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiConversion {

    private String API_KEY = "1f492f7c59c7a8b02151899b";
    private String BASE_URL = "https://v6.exchangerate-api.com/v6/";



    public ApiConversion(){

    }



    public void convert (String baseCurr, String targetCurr, int amount) throws IOException, InterruptedException {

        String url = BASE_URL + API_KEY + "/pair/" + baseCurr + "/" + targetCurr + "/" + amount;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());


        System.out.println(response.body());



        Gson gson = new Gson();

        CurrencyConversion data = gson.fromJson(response.body(), CurrencyConversion.class);

        System.out.println(data.getConversionResult());

        FileWriter escritura = new FileWriter("example.txt");
        escritura.write(data.toString());
        escritura.close();

    }


}
