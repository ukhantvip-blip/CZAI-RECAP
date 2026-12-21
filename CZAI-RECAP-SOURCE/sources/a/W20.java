package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class W20 {
    private static final /* synthetic */ InterfaceC0172Ep $ENTRIES;
    private static final /* synthetic */ W20[] $VALUES;
    public static final W20 DIP_BLACK;
    public static final W20 NONE;
    public static final W20 WHITE_FLASH;
    public static final W20 ZOOM_PUNCH;

    static {
        W20 w20 = new W20("NONE", 0);
        NONE = w20;
        W20 w21 = new W20("DIP_BLACK", 1);
        DIP_BLACK = w21;
        W20 w22 = new W20("WHITE_FLASH", 2);
        WHITE_FLASH = w22;
        W20 w23 = new W20("ZOOM_PUNCH", 3);
        ZOOM_PUNCH = w23;
        W20[] w20Arr = {w20, w21, w22, w23};
        $VALUES = w20Arr;
        $ENTRIES = AbstractC0155Dy.E(w20Arr);
    }

    public static W20 valueOf(String str) {
        return (W20) Enum.valueOf(W20.class, str);
    }

    public static W20[] values() {
        return (W20[]) $VALUES.clone();
    }
}
