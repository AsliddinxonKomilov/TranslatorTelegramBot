package service;

import com.google.gson.Gson;
import model.TranslateResponse;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class TranslateService {
    public String getTranslation(String text, String from, String to) {
        try {
            HttpClient httpClient = HttpClient.newBuilder().build();
            String url = "https://api.mymemory.translated.net/get?q="
                    + text.replace(" ", "%20")
                    + "&langpair=" + from + "%7C" + to;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();

            HttpResponse<String> httpResponse = httpClient.send(request,
                    HttpResponse.BodyHandlers.ofString());
            String jsonData = httpResponse.body();
            Gson gson = new Gson();
            TranslateResponse translateResponse = gson.fromJson(jsonData, TranslateResponse.class);
            gson.fromJson(jsonData, FileService.class);
            return translateResponse.responseData.translatedText;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "Tizimda xatolik yuz berdi!";
    }
}
