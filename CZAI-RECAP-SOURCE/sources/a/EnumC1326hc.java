package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.hc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC1326hc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC1326hc f1917a;
    public static final EnumC1326hc b;
    public static final EnumC1326hc c;
    public static final /* synthetic */ EnumC1326hc[] d;

    static {
        EnumC1326hc enumC1326hc = new EnumC1326hc("SUSPEND", 0);
        f1917a = enumC1326hc;
        EnumC1326hc enumC1326hc2 = new EnumC1326hc("DROP_OLDEST", 1);
        b = enumC1326hc2;
        EnumC1326hc enumC1326hc3 = new EnumC1326hc("DROP_LATEST", 2);
        c = enumC1326hc3;
        EnumC1326hc[] enumC1326hcArr = {enumC1326hc, enumC1326hc2, enumC1326hc3};
        d = enumC1326hcArr;
        AbstractC0155Dy.E(enumC1326hcArr);
    }

    public static EnumC1326hc valueOf(String str) {
        return (EnumC1326hc) Enum.valueOf(EnumC1326hc.class, str);
    }

    public static EnumC1326hc[] values() {
        return (EnumC1326hc[]) d.clone();
    }
}
