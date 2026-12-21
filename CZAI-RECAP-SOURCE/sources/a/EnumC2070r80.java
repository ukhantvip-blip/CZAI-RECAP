package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.r80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2070r80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2070r80 f2430a;
    public static final /* synthetic */ EnumC2070r80[] b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC2070r80 EF0;

    static {
        EnumC2070r80 enumC2070r80 = new EnumC2070r80("Filled", 0);
        EnumC2070r80 enumC2070r81 = new EnumC2070r80("Outlined", 1);
        f2430a = enumC2070r81;
        b = new EnumC2070r80[]{enumC2070r80, enumC2070r81};
    }

    public static EnumC2070r80 valueOf(String str) {
        return (EnumC2070r80) Enum.valueOf(EnumC2070r80.class, str);
    }

    public static EnumC2070r80[] values() {
        return (EnumC2070r80[]) b.clone();
    }
}
