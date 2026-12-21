package com.recapai.app.data.license;

import a.AbstractC2146s70;
import com.recapai.app.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class LicenseConfig {
    public static final int $stable = 0;
    public static final String CONTACT_URL = "https://t.me/TeamBettermm";
    public static final LicenseConfig INSTANCE = new LicenseConfig();
    private static final String supabaseUrl = BuildConfig.SUPABASE_URL;
    private static final String publishableKey = BuildConfig.SUPABASE_PUBLISHABLE_KEY;
    private static final String functionsBaseUrl = AbstractC2146s70.k(BuildConfig.SUPABASE_URL, "/functions/v1");

    private LicenseConfig() {
    }

    public final String getFunctionsBaseUrl() {
        return functionsBaseUrl;
    }

    public final String getPublishableKey() {
        return publishableKey;
    }

    public final String getSupabaseUrl() {
        return supabaseUrl;
    }
}
