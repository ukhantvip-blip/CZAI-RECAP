package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.tN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2242tN {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2242tN f2553a;
    public static final EnumC2242tN b;
    public static final /* synthetic */ EnumC2242tN[] c;

    static {
        EnumC2242tN enumC2242tN = new EnumC2242tN("Vertical", 0);
        f2553a = enumC2242tN;
        EnumC2242tN enumC2242tN2 = new EnumC2242tN("Horizontal", 1);
        b = enumC2242tN2;
        c = new EnumC2242tN[]{enumC2242tN, enumC2242tN2};
    }

    public static EnumC2242tN valueOf(String str) {
        return (EnumC2242tN) Enum.valueOf(EnumC2242tN.class, str);
    }

    public static EnumC2242tN[] values() {
        return (EnumC2242tN[]) c.clone();
    }
}
