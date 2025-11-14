package com.yourcompany.aihybris.plugin.service;

import com.google.gson.Gson;
import com.yourcompany.aihybris.midlayer.dto.PluginRequest;
import com.yourcompany.aihybris.midlayer.dto.PluginResponse;
import okhttp3.*;

import java.io.IOException;

public class MidlayerCommunicator {

    private final OkHttpClient httpClient = new OkHttpClient();
    private final Gson gson = new Gson();
    private final String midlayerUrl;

    public MidlayerCommunicator(String midlayerUrl) {
        this.midlayerUrl = midlayerUrl;
    }

    public PluginResponse sendRequest(PluginRequest request) throws IOException {
        RequestBody body = RequestBody.create(
                gson.toJson(request),
                MediaType.get("application/json; charset=utf-8")
        );

        Request httpRequest = new Request.Builder()
                .url(midlayerUrl)
                .post(body)
                .build();

        try (Response response = httpClient.newCall(httpRequest).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected code " + response);
            }
            return gson.fromJson(response.body().string(), PluginResponse.class);
        }
    }
}
