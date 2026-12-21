package a;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: a.Ow, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0438Ow extends AbstractC1788na implements DE, Serializable {
    public final transient AbstractC0516Rw e = C0849bV.g;
    public final transient int f = 0;

    @Override // a.InterfaceC1770nI
    public final Collection a() {
        Collection collectionG = this.f2366a;
        if (collectionG == null) {
            collectionG = g();
            this.f2366a = collectionG;
        }
        return (AbstractC0231Gw) collectionG;
    }

    @Override // a.AbstractC1976q0
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // a.InterfaceC1770nI
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // a.AbstractC1976q0
    public final Iterator d() {
        return new C0542Sw(this);
    }

    @Override // a.AbstractC1976q0
    public final Iterator f() {
        return new C0568Tw(this);
    }

    public final Collection g() {
        return new C0594Uw(this);
    }

    public final Collection h() {
        return new C0620Vw(this);
    }

    @Override // a.InterfaceC1770nI
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final AbstractC0386Mw get(Object obj) {
        AbstractC0386Mw abstractC0386Mw = (AbstractC0386Mw) this.e.get(obj);
        if (abstractC0386Mw != null) {
            return abstractC0386Mw;
        }
        C2746zs c2746zs = AbstractC0386Mw.b;
        return WU.e;
    }

    @Override // a.InterfaceC1770nI
    public final boolean put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // a.AbstractC1976q0, a.InterfaceC1770nI
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // a.InterfaceC1770nI
    public final int size() {
        return this.f;
    }

    @Override // a.InterfaceC1770nI
    public final Collection values() {
        Collection collectionH = this.c;
        if (collectionH == null) {
            collectionH = h();
            this.c = collectionH;
        }
        return (AbstractC0231Gw) collectionH;
    }
}
