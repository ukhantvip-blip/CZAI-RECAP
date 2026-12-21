package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class RD {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RD f1036a;
    public static final RD b;
    public static final RD c;
    public static final RD d;
    public static final RD e;
    public static final /* synthetic */ RD[] f;

    static {
        RD rd = new RD("DESTROYED", 0);
        f1036a = rd;
        RD rd2 = new RD("INITIALIZED", 1);
        b = rd2;
        RD rd3 = new RD("CREATED", 2);
        c = rd3;
        RD rd4 = new RD("STARTED", 3);
        d = rd4;
        RD rd5 = new RD("RESUMED", 4);
        e = rd5;
        f = new RD[]{rd, rd2, rd3, rd4, rd5};
    }

    public static RD valueOf(String str) {
        return (RD) Enum.valueOf(RD.class, str);
    }

    public static RD[] values() {
        return (RD[]) f.clone();
    }

    public final boolean a(RD rd) {
        return compareTo(rd) >= 0;
    }
}
