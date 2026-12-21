package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.vW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2407vW {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2407vW f2674a;
    public static final EnumC2407vW b;
    public static final /* synthetic */ EnumC2407vW[] c;

    static {
        EnumC2407vW enumC2407vW = new EnumC2407vW("Ltr", 0);
        f2674a = enumC2407vW;
        EnumC2407vW enumC2407vW2 = new EnumC2407vW("Rtl", 1);
        b = enumC2407vW2;
        c = new EnumC2407vW[]{enumC2407vW, enumC2407vW2};
    }

    public static EnumC2407vW valueOf(String str) {
        return (EnumC2407vW) Enum.valueOf(EnumC2407vW.class, str);
    }

    public static EnumC2407vW[] values() {
        return (EnumC2407vW[]) c.clone();
    }
}
