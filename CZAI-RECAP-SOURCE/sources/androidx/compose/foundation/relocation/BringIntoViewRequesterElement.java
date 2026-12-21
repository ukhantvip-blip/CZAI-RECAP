package androidx.compose.foundation.relocation;

import a.AbstractC0155Dy;
import a.C0443Pb;
import a.C0469Qb;
import a.FH;
import a.NH;

/* JADX INFO: loaded from: classes.dex */
final class BringIntoViewRequesterElement extends NH {
    public final C0443Pb b;

    public BringIntoViewRequesterElement(C0443Pb c0443Pb) {
        this.b = c0443Pb;
    }

    @Override // a.NH
    public final FH c() {
        return new C0469Qb(this.b);
    }

    @Override // a.NH
    public final void e(FH fh) {
        C0469Qb c0469Qb = (C0469Qb) fh;
        C0443Pb c0443Pb = c0469Qb.r;
        if (c0443Pb instanceof C0443Pb) {
            AbstractC0155Dy.s(c0443Pb, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            c0443Pb.f938a.m(c0469Qb);
        }
        C0443Pb c0443Pb2 = this.b;
        if (c0443Pb2 instanceof C0443Pb) {
            c0443Pb2.f938a.c(c0469Qb);
        }
        c0469Qb.r = c0443Pb2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BringIntoViewRequesterElement) {
                if (AbstractC0155Dy.n(this.b, ((BringIntoViewRequesterElement) obj).b)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // a.NH
    public final int hashCode() {
        return this.b.hashCode();
    }
}
