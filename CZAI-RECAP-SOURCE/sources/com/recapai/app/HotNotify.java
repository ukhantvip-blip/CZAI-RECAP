package com.recapai.app;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class HotNotify {
    public static final int $stable = 0;
    public static final String CHANNEL_ID = "render_hot";
    public static final HotNotify INSTANCE = new HotNotify();
    public static final int NOTIFICATION_ID = 4102;
    public static final float REARM_C = 39.0f;
    public static final float THRESHOLD_C = 43.0f;
    public static final String TITLE = "ဖုန်း အရမ်းပူနေပါတယ်";

    private HotNotify() {
    }

    public final String formatText(float f) {
        return String.format(Locale.US, "Battery %.1f °C · Render ကို ခေတ္တရပ်ဖို့ စဉ်းစားပါ", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
    }
}
