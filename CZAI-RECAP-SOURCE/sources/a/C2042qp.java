package a;

/* JADX INFO: renamed from: a.qp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2042qp {
    public static final C2042qp b = new C2042qp(new Md0(29));
    public static final C2042qp c = new C2042qp(new C2119rp(3));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1964pp f2414a;

    static {
        new C2042qp(new C2119rp(5));
        new C2042qp(new C2119rp(4));
        new C2042qp(new C2119rp(0));
        new C2042qp(new C2119rp(2));
        new C2042qp(new C2119rp(1));
    }

    public C2042qp(InterfaceC2197sp interfaceC2197sp) {
        if (AbstractC2228t90.b.get()) {
            this.f2414a = new C1964pp(interfaceC2197sp, 2);
        } else if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            this.f2414a = new C1964pp(interfaceC2197sp, 0);
        } else {
            this.f2414a = new C1964pp(interfaceC2197sp, 1);
        }
    }
}
