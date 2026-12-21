package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.n20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1747n20 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC1747n20 f2211a;
    public static final EnumC1747n20 b;
    public static final /* synthetic */ EnumC1747n20[] c;

    static {
        EnumC1747n20 enumC1747n20 = new EnumC1747n20("THUMB", 0);
        f2211a = enumC1747n20;
        EnumC1747n20 enumC1747n21 = new EnumC1747n20("TRACK", 1);
        b = enumC1747n21;
        c = new EnumC1747n20[]{enumC1747n20, enumC1747n21};
    }

    public static EnumC1747n20 valueOf(String str) {
        return (EnumC1747n20) Enum.valueOf(EnumC1747n20.class, str);
    }

    public static EnumC1747n20[] values() {
        return (EnumC1747n20[]) c.clone();
    }
}
