package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.xY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2565xY {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2565xY f2790a;
    public static final EnumC2565xY b;
    public static final EnumC2565xY c;
    public static final EnumC2565xY d;
    public static final EnumC2565xY e;
    public static final /* synthetic */ EnumC2565xY[] f;

    static {
        EnumC2565xY enumC2565xY = new EnumC2565xY("TopBar", 0);
        f2790a = enumC2565xY;
        EnumC2565xY enumC2565xY2 = new EnumC2565xY("MainContent", 1);
        b = enumC2565xY2;
        EnumC2565xY enumC2565xY3 = new EnumC2565xY("Snackbar", 2);
        c = enumC2565xY3;
        EnumC2565xY enumC2565xY4 = new EnumC2565xY("Fab", 3);
        d = enumC2565xY4;
        EnumC2565xY enumC2565xY5 = new EnumC2565xY("BottomBar", 4);
        e = enumC2565xY5;
        f = new EnumC2565xY[]{enumC2565xY, enumC2565xY2, enumC2565xY3, enumC2565xY4, enumC2565xY5};
    }

    public static EnumC2565xY valueOf(String str) {
        return (EnumC2565xY) Enum.valueOf(EnumC2565xY.class, str);
    }

    public static EnumC2565xY[] values() {
        return (EnumC2565xY[]) f.clone();
    }
}
