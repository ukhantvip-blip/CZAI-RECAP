package com.recapai.app.ui.screens;

import a.J7;

/* JADX INFO: loaded from: classes2.dex */
public final class MusicPanelLayout {
    public static final int $stable = 0;
    public static final int CARD_PADDING_V_DP = 16;
    public static final MusicPanelLayout INSTANCE = new MusicPanelLayout();

    private MusicPanelLayout() {
    }

    public final int editContentHeightDp(float f) {
        return J7.a(Math.max(36, textH(12, f) + textH(14, f) + 1), 46, Math.max(24, textH(14, f)), 84);
    }

    public final int emptyContentHeightDp(float f) {
        return (textH(12, f) * 2) + textH(15, f) + 66 + 72;
    }

    public final int savedContentHeightDp(float f) {
        return J7.a(textH(15, f), 60, textH(11, f) + 6, 60);
    }

    public final int textH(int i, float f) {
        return (int) (i * 1.4f * f);
    }
}
