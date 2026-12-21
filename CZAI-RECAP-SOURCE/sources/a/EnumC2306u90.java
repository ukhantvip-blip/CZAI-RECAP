package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.u90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2306u90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2306u90 f2600a;
    public static final EnumC2306u90 b;
    public static final /* synthetic */ EnumC2306u90[] c;

    static {
        EnumC2306u90 enumC2306u90 = new EnumC2306u90("On", 0);
        f2600a = enumC2306u90;
        EnumC2306u90 enumC2306u91 = new EnumC2306u90("Off", 1);
        b = enumC2306u91;
        c = new EnumC2306u90[]{enumC2306u90, enumC2306u91, new EnumC2306u90("Indeterminate", 2)};
    }

    public static EnumC2306u90 valueOf(String str) {
        return (EnumC2306u90) Enum.valueOf(EnumC2306u90.class, str);
    }

    public static EnumC2306u90[] values() {
        return (EnumC2306u90[]) c.clone();
    }
}
