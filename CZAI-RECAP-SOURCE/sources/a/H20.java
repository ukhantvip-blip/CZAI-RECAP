package a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class H20 implements Iterable, InterfaceC0156Dz {
    public int b;
    public int d;
    public int e;
    public boolean f;
    public int g;
    public HashMap j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f487a = new int[0];
    public Object[] c = new Object[0];
    public ArrayList h = new ArrayList();

    public final int e(O3 o3) {
        if (!(!this.f)) {
            AbstractC0155Dy.y("Use active SlotWriter to determine anchor location instead".toString());
            throw null;
        }
        if (o3.a()) {
            return o3.f850a;
        }
        throw new IllegalArgumentException("Anchor refers to a group that was removed".toString());
    }

    public final G20 g() {
        if (this.f) {
            throw new IllegalStateException("Cannot read while a writer is pending".toString());
        }
        this.e++;
        return new G20(this);
    }

    public final K20 i() {
        if (!(!this.f)) {
            AbstractC0155Dy.y("Cannot start a writer when another writer is pending".toString());
            throw null;
        }
        if (this.e > 0) {
            AbstractC0155Dy.y("Cannot start a writer when a reader is pending".toString());
            throw null;
        }
        this.f = true;
        this.g++;
        return new K20(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0540Su(this, 0, this.b);
    }

    public final boolean j(O3 o3) {
        int iK0;
        return o3.a() && (iK0 = AbstractC2438vw.k0(this.h, o3.f850a, this.b)) >= 0 && AbstractC0155Dy.n(this.h.get(iK0), o3);
    }
}
