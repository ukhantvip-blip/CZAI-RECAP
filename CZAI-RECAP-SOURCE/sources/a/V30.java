package a;

/* JADX INFO: loaded from: classes.dex */
public final class V30 extends AbstractC0621Vx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1261a;
    public final /* synthetic */ U30 b;

    public V30(U30 u30) {
        this.b = u30;
    }

    @Override // a.AbstractC0621Vx
    public final int a() {
        int i = this.f1261a;
        this.f1261a = i + 1;
        return this.b.c(i);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1261a < this.b.e();
    }
}
