package de.btegermany.healthcheck.api;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class UptimeKumaClient {
    private String baseUrl;
    private String pushKey;

    public UptimeKumaClient(String baseUrl, String pushKey) {
        this.baseUrl = baseUrl;
        this.pushKey = pushKey;
    }

    public boolean sendHealthCheck() {
        try {
            URL url = new URL(String.format("%s/api/push/%s?status=up&msg=OK&ping=", baseUrl, pushKey));
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            int responseCode = con.getResponseCode();
            con.disconnect();

            if (responseCode == HttpURLConnection.HTTP_OK) {
                return true;
            } else {
                return false;
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
