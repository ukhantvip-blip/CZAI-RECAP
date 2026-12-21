package a;

import java.util.Iterator;

/* JADX INFO: renamed from: a.hx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1350hx implements Iterable, InterfaceC0156Dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1932a;
    public final Object b;

    public /* synthetic */ C1350hx(Object obj, int i) {
        this.f1932a = i;
        this.b = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f1932a) {
            case 0:
                return new C1418io((Iterator) ((InterfaceC0695Yt) this.b).invoke());
            case 1:
                return ((InterfaceC2132s00) this.b).iterator();
            default:
                return new J20((H20) this.b, null);
        }
    }

    public C1350hx(H20 h20, AbstractC0566Tu abstractC0566Tu) {
        this.f1932a = 2;
        this.b = h20;
        abstractC0566Tu.getClass();
    }
}
