package com.recapai.app.data;

import a.InterfaceC1567ki;
import com.recapai.app.data.remote.LlmCallKind;
import com.recapai.app.data.remote.StructuredOutput;

/* JADX INFO: loaded from: classes.dex */
public interface LlmTextClient {

    public static final class DefaultImpls {
        public static void beginCall(LlmTextClient llmTextClient) {
        }

        public static Object complete(LlmTextClient llmTextClient, String str, StructuredOutput structuredOutput, InterfaceC1567ki<? super String> interfaceC1567ki) {
            return llmTextClient.complete(str, interfaceC1567ki);
        }

        public static void endCall(LlmTextClient llmTextClient) {
        }

        public static String getKeySlot(LlmTextClient llmTextClient) {
            return null;
        }

        public static String getModel(LlmTextClient llmTextClient) {
            return "unknown";
        }

        public static String getProvider(LlmTextClient llmTextClient) {
            return "unknown";
        }

        public static Object complete(LlmTextClient llmTextClient, String str, StructuredOutput structuredOutput, LlmCallKind llmCallKind, InterfaceC1567ki<? super String> interfaceC1567ki) {
            return llmTextClient.complete(str, structuredOutput, interfaceC1567ki);
        }
    }

    void beginCall();

    Object complete(String str, InterfaceC1567ki<? super String> interfaceC1567ki);

    Object complete(String str, StructuredOutput structuredOutput, InterfaceC1567ki<? super String> interfaceC1567ki);

    Object complete(String str, StructuredOutput structuredOutput, LlmCallKind llmCallKind, InterfaceC1567ki<? super String> interfaceC1567ki);

    void endCall();

    String getKeySlot();

    String getModel();

    String getProvider();
}
