package a;

import java.util.Iterator;

/* JADX INFO: renamed from: a.As, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0071As extends AbstractC0097Bs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterable[] f159a;

    public C0071As(Iterable[] iterableArr) {
        this.f159a = iterableArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C2746zs c2746zs = new C2746zs(this, this.f159a.length);
        C0726Zy c0726Zy = new C0726Zy();
        c0726Zy.b = C0700Yy.d;
        c0726Zy.c = c2746zs;
        return c0726Zy;
    }
}
