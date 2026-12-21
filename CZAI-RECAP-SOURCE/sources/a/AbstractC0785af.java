package a;

/* JADX INFO: renamed from: a.af, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0785af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f1565a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final /* synthetic */ int e = 0;

    static {
        long j = 3;
        long j2 = j << 32;
        f1565a = (((long) 0) & 4294967295L) | j2;
        b = (((long) 1) & 4294967295L) | j2;
        c = j2 | (((long) 2) & 4294967295L);
        d = (j & 4294967295L) | (((long) 4) << 32);
    }

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static String b(long j) {
        if (a(j, f1565a)) {
            return "Rgb";
        }
        if (a(j, b)) {
            return "Xyz";
        }
        if (a(j, c)) {
            return "Lab";
        }
        return a(j, d) ? "Cmyk" : "Unknown";
    }
}
