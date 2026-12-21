package a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class HT {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final GT f511a = new GT();
    public static final AbstractC2365v0 b;

    static {
        Integer num = AbstractC1040dz.f1735a;
        b = (num == null || num.intValue() >= 34) ? new PQ() : new C0406Nq();
    }

    public abstract int a(int i);

    public float b() {
        return a(24) / 1.6777216E7f;
    }
}
