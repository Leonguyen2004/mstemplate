package code;

import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Template {
    public static void main(String[] args) {
        String studentCode = "B22DCCN508";
        String qCode = "3TntseOe";
        String svIp = "36.50.135.242";
        int port = 2230;
        String baseUrl = "http://" + svIp + ":" + port + "/api/rest/object";

        try {
            HttpClient client = HttpClient.newHttpClient();

            //a
            String getUrl = baseUrl + "?studentCode=" + studentCode + "&qCode=" + qCode;
            HttpRequest getRequest = HttpRequest.newBuilder()
                    .uri(URI.create(getUrl))
                    .GET()
                    .build();
            HttpResponse<String> getResponse = client.send(getRequest, HttpResponse.BodyHandlers.ofString());
            System.out.println("GetResponse: " + getResponse.body());

            //b
            JSONObject jsonResponse = new JSONObject(getResponse.body());
            String requestId = jsonResponse.getString("requestId");



            JSONObject submitBody = new JSONObject();
            submitBody.put("studentCode", studentCode);
            submitBody.put("qCode", qCode);
            submitBody.put("requestId", requestId);


            //c
            String postUrl = baseUrl + "/submit";
            HttpRequest postRequest = HttpRequest.newBuilder()
                    .uri(URI.create(postUrl))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(submitBody.toString()))
                    .build();
            HttpResponse<String> postResponse = client.send(postRequest, HttpResponse.BodyHandlers.ofString());
            System.out.println("postResponse: " + postResponse.body());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

