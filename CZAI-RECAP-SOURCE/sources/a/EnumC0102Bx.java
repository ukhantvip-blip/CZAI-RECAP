package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.Bx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0102Bx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC0102Bx f218a;
    public static final EnumC0102Bx b;
    public static final EnumC0102Bx c;
    public static final /* synthetic */ EnumC0102Bx[] d;

    static {
        EnumC0102Bx enumC0102Bx = new EnumC0102Bx("Focused", 0);
        f218a = enumC0102Bx;
        EnumC0102Bx enumC0102Bx2 = new EnumC0102Bx("UnfocusedEmpty", 1);
        b = enumC0102Bx2;
        EnumC0102Bx enumC0102Bx3 = new EnumC0102Bx("UnfocusedNotEmpty", 2);
        c = enumC0102Bx3;
        d = new EnumC0102Bx[]{enumC0102Bx, enumC0102Bx2, enumC0102Bx3};
    }

    public static EnumC0102Bx valueOf(String str) {
        return (EnumC0102Bx) Enum.valueOf(EnumC0102Bx.class, str);
    }

    public static EnumC0102Bx[] values() {
        return (EnumC0102Bx[]) d.clone();
    }
}
