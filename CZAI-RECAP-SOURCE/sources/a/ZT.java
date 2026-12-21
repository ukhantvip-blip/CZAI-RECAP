package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ZT {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ZT f1500a;
    public static final ZT b;
    public static final ZT c;
    public static final ZT d;
    public static final ZT e;
    public static final ZT f;
    public static final /* synthetic */ ZT[] g;

    static {
        ZT zt = new ZT("ShutDown", 0);
        f1500a = zt;
        ZT zt2 = new ZT("ShuttingDown", 1);
        b = zt2;
        ZT zt3 = new ZT("Inactive", 2);
        c = zt3;
        ZT zt4 = new ZT("InactivePendingWork", 3);
        d = zt4;
        ZT zt5 = new ZT("Idle", 4);
        e = zt5;
        ZT zt6 = new ZT("PendingWork", 5);
        f = zt6;
        g = new ZT[]{zt, zt2, zt3, zt4, zt5, zt6};
    }

    public static ZT valueOf(String str) {
        return (ZT) Enum.valueOf(ZT.class, str);
    }

    public static ZT[] values() {
        return (ZT[]) g.clone();
    }
}
