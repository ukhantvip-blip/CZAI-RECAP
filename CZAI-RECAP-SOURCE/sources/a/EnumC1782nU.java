package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.nU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1782nU {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC1782nU f2236a;
    public static final /* synthetic */ EnumC1782nU[] b;

    static {
        EnumC1782nU enumC1782nU = new EnumC1782nU("ALLOW", 0);
        f2236a = enumC1782nU;
        b = new EnumC1782nU[]{enumC1782nU, new EnumC1782nU("PREVENT_WHEN_EMPTY", 1), new EnumC1782nU("PREVENT", 2)};
    }

    public static EnumC1782nU valueOf(String str) {
        return (EnumC1782nU) Enum.valueOf(EnumC1782nU.class, str);
    }

    public static EnumC1782nU[] values() {
        return (EnumC1782nU[]) b.clone();
    }
}
