package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class YA {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final YA f1432a;
    public static final YA b;
    public static final /* synthetic */ YA[] c;

    static {
        YA ya = new YA("Ltr", 0);
        f1432a = ya;
        YA ya2 = new YA("Rtl", 1);
        b = ya2;
        c = new YA[]{ya, ya2};
    }

    public static YA valueOf(String str) {
        return (YA) Enum.valueOf(YA.class, str);
    }

    public static YA[] values() {
        return (YA[]) c.clone();
    }
}
