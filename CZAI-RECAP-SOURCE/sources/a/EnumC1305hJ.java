package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.hJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1305hJ {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC1305hJ f1904a;
    public static final EnumC1305hJ b;
    public static final /* synthetic */ EnumC1305hJ[] c;

    static {
        EnumC1305hJ enumC1305hJ = new EnumC1305hJ("Default", 0);
        f1904a = enumC1305hJ;
        EnumC1305hJ enumC1305hJ2 = new EnumC1305hJ("UserInput", 1);
        b = enumC1305hJ2;
        c = new EnumC1305hJ[]{enumC1305hJ, enumC1305hJ2, new EnumC1305hJ("PreventUserInput", 2)};
    }

    public static EnumC1305hJ valueOf(String str) {
        return (EnumC1305hJ) Enum.valueOf(EnumC1305hJ.class, str);
    }

    public static EnumC1305hJ[] values() {
        return (EnumC1305hJ[]) c.clone();
    }
}
