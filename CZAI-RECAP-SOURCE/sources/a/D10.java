package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class D10 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D10 f276a;
    public static final D10 b;
    public static final D10 c;
    public static final /* synthetic */ D10[] d;

    static {
        D10 d10 = new D10("Hidden", 0);
        f276a = d10;
        D10 d11 = new D10("Expanded", 1);
        b = d11;
        D10 d12 = new D10("PartiallyExpanded", 2);
        c = d12;
        d = new D10[]{d10, d11, d12};
    }

    public static D10 valueOf(String str) {
        return (D10) Enum.valueOf(D10.class, str);
    }

    public static D10[] values() {
        return (D10[]) d.clone();
    }
}
