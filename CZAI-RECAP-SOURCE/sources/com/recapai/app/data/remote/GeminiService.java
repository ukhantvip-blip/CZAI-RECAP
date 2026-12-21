package com.recapai.app.data.remote;

import a.InterfaceC1567ki;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes.dex */
public interface GeminiService {
    @POST("v1beta/models/{model}:generateContent")
    Object generateContent(@Path("model") String str, @Query("key") String str2, @Body GeminiGenerateRequest geminiGenerateRequest, InterfaceC1567ki<? super GeminiGenerateResponse> interfaceC1567ki);

    @GET("v1beta/models")
    Object listModels(@Query("key") String str, InterfaceC1567ki<? super GeminiListModelsResponse> interfaceC1567ki);
}
