package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.Uu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0592Uu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC0592Uu f1252a;
    public static final EnumC0592Uu b;
    public static final EnumC0592Uu c;
    public static final /* synthetic */ EnumC0592Uu[] d;

    static {
        EnumC0592Uu enumC0592Uu = new EnumC0592Uu("Cursor", 0);
        f1252a = enumC0592Uu;
        EnumC0592Uu enumC0592Uu2 = new EnumC0592Uu("SelectionStart", 1);
        b = enumC0592Uu2;
        EnumC0592Uu enumC0592Uu3 = new EnumC0592Uu("SelectionEnd", 2);
        c = enumC0592Uu3;
        d = new EnumC0592Uu[]{enumC0592Uu, enumC0592Uu2, enumC0592Uu3};
    }

    public static EnumC0592Uu valueOf(String str) {
        return (EnumC0592Uu) Enum.valueOf(EnumC0592Uu.class, str);
    }

    public static EnumC0592Uu[] values() {
        return (EnumC0592Uu[]) d.clone();
    }
}
