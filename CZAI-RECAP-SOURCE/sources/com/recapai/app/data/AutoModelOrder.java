package com.recapai.app.data;

import a.AbstractC0394Ne;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AutoModelOrder {
    public static final String AUTO_DISPLAY_NAME = "Auto (အကောင်းဆုံး model ကို အလိုလို ရွေးမယ်)";
    public static final String AUTO_MODEL_ID = "auto";
    public static final AutoModelOrder INSTANCE = new AutoModelOrder();
    private static final List<String> GEMINI_ORDER = AbstractC0394Ne.l0("gemini-4-hydrogen", "gemini-3.8-flash", "gemini-3.6-flash", "gemini-flash-latest", "gemini-3.5-flash-lite", "gemini-3.1-flash-lite");
    public static final String OPENROUTER_DEEPSEEK = "deepseek/deepseek-v4-flash-0731:free";
    private static final List<String> OPENROUTER_RECOMMENDED = AbstractC0394Ne.l0(OPENROUTER_DEEPSEEK, "google/gemma-4-31b-it:free", "google/gemma-4-26b-a4b-it:free", "nvidia/nemotron-3-ultra-550b-a55b:free");
    public static final int $stable = 8;

    private AutoModelOrder() {
    }

    public final List<String> getGEMINI_ORDER() {
        return GEMINI_ORDER;
    }

    public final List<String> getOPENROUTER_RECOMMENDED() {
        return OPENROUTER_RECOMMENDED;
    }
}
