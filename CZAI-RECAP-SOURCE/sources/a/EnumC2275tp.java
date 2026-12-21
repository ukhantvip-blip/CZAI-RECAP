package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.tp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2275tp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2275tp f2581a;
    public static final EnumC2275tp b;
    public static final EnumC2275tp c;
    public static final /* synthetic */ EnumC2275tp[] d;

    static {
        EnumC2275tp enumC2275tp = new EnumC2275tp("PreEnter", 0);
        f2581a = enumC2275tp;
        EnumC2275tp enumC2275tp2 = new EnumC2275tp("Visible", 1);
        b = enumC2275tp2;
        EnumC2275tp enumC2275tp3 = new EnumC2275tp("PostExit", 2);
        c = enumC2275tp3;
        d = new EnumC2275tp[]{enumC2275tp, enumC2275tp2, enumC2275tp3};
    }

    public static EnumC2275tp valueOf(String str) {
        return (EnumC2275tp) Enum.valueOf(EnumC2275tp.class, str);
    }

    public static EnumC2275tp[] values() {
        return (EnumC2275tp[]) d.clone();
    }
}
