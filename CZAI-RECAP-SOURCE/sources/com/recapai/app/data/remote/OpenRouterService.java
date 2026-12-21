package com.recapai.app.data.remote;

import a.InterfaceC1567ki;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes.dex */
public interface OpenRouterService {
    @POST("api/v1/chat/completions")
    Object chatCompletion(@Header("Authorization") String str, @Body OpenRouterChatRequest openRouterChatRequest, InterfaceC1567ki<? super OpenRouterChatResponse> interfaceC1567ki);

    @GET("api/v1/auth/key")
    Object keyInfo(@Header("Authorization") String str, InterfaceC1567ki<? super OpenRouterKeyInfoResponse> interfaceC1567ki);

    @GET("api/v1/models")
    Object listModels(InterfaceC1567ki<? super OpenRouterListModelsResponse> interfaceC1567ki);
}
