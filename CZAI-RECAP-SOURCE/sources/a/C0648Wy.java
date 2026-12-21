package a;

import java.util.Iterator;

/* JADX INFO: renamed from: a.Wy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0648Wy extends AbstractC0097Bs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterable f1364a;
    public final /* synthetic */ InterfaceC2168sR b;

    public C0648Wy(Iterable iterable, androidx.media3.effect.i iVar) {
        this.f1364a = iterable;
        this.b = iVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.f1364a.iterator();
        it.getClass();
        InterfaceC2168sR interfaceC2168sR = this.b;
        interfaceC2168sR.getClass();
        return new C0674Xy(it, interfaceC2168sR);
    }
}
