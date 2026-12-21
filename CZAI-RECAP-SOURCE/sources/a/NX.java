package a;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class NX extends OX implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MX f823a;
    public boolean b = true;
    public final /* synthetic */ PX c;

    public NX(PX px) {
        this.c = px;
    }

    @Override // a.OX
    public final void a(MX mx) {
        MX mx2 = this.f823a;
        if (mx == mx2) {
            MX mx3 = mx2.d;
            this.f823a = mx3;
            this.b = mx3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.f933a != null;
        }
        MX mx = this.f823a;
        return (mx == null || mx.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            this.f823a = this.c.f933a;
        } else {
            MX mx = this.f823a;
            this.f823a = mx != null ? mx.c : null;
        }
        return this.f823a;
    }
}
