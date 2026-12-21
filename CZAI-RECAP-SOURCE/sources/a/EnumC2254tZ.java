package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.tZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2254tZ {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2254tZ f2562a;
    public static final /* synthetic */ EnumC2254tZ[] b;

    static {
        EnumC2254tZ enumC2254tZ = new EnumC2254tZ("Inherit", 0);
        f2562a = enumC2254tZ;
        b = new EnumC2254tZ[]{enumC2254tZ, new EnumC2254tZ("SecureOn", 1), new EnumC2254tZ("SecureOff", 2)};
    }

    public static EnumC2254tZ valueOf(String str) {
        return (EnumC2254tZ) Enum.valueOf(EnumC2254tZ.class, str);
    }

    public static EnumC2254tZ[] values() {
        return (EnumC2254tZ[]) b.clone();
    }
}
