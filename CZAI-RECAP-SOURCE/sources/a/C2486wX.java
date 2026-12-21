package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.wX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2486wX implements InterfaceC1511k10 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0295Ji f2733a;
    public final InterfaceC0295Ji b;
    public final InterfaceC0295Ji c;
    public final InterfaceC0295Ji d;

    public C2486wX(InterfaceC0295Ji interfaceC0295Ji, InterfaceC0295Ji interfaceC0295Ji2, InterfaceC0295Ji interfaceC0295Ji3, InterfaceC0295Ji interfaceC0295Ji4) {
        this.f2733a = interfaceC0295Ji;
        this.b = interfaceC0295Ji2;
        this.c = interfaceC0295Ji3;
        this.d = interfaceC0295Ji4;
    }

    public static C2486wX a(C2486wX c2486wX, C1494jn c1494jn, C1494jn c1494jn2, C1494jn c1494jn3, int i) {
        InterfaceC0295Ji interfaceC0295Ji = c1494jn;
        if ((i & 1) != 0) {
            interfaceC0295Ji = c2486wX.f2733a;
        }
        InterfaceC0295Ji interfaceC0295Ji2 = c2486wX.b;
        InterfaceC0295Ji interfaceC0295Ji3 = c1494jn2;
        if ((i & 4) != 0) {
            interfaceC0295Ji3 = c2486wX.c;
        }
        c2486wX.getClass();
        return new C2486wX(interfaceC0295Ji, interfaceC0295Ji2, interfaceC0295Ji3, c1494jn3);
    }

    @Override // a.InterfaceC1511k10
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public final AN mo1createOutlinePq9zytI(long j, YA ya, InterfaceC1028dm interfaceC1028dm) {
        float fA = this.f2733a.a(j, interfaceC1028dm);
        float fA2 = this.b.a(j, interfaceC1028dm);
        float fA3 = this.c.a(j, interfaceC1028dm);
        float fA4 = this.d.a(j, interfaceC1028dm);
        float fC = C1047e20.c(j);
        float f = fA + fA4;
        if (f > fC) {
            float f2 = fC / f;
            fA *= f2;
            fA4 *= f2;
        }
        float f3 = fA2 + fA3;
        if (f3 > fC) {
            float f4 = fC / f3;
            fA2 *= f4;
            fA3 *= f4;
        }
        if (fA < CrownDrawing.CENTER_Y_DP || fA2 < CrownDrawing.CENTER_Y_DP || fA3 < CrownDrawing.CENTER_Y_DP || fA4 < CrownDrawing.CENTER_Y_DP) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!").toString());
        }
        if (fA + fA2 + fA3 + fA4 == CrownDrawing.CENTER_Y_DP) {
            return new C2632yN(AbstractC0569Tx.g(C0761aM.b, j));
        }
        C1470jU c1470jUG = AbstractC0569Tx.g(C0761aM.b, j);
        YA ya2 = YA.f1432a;
        float f5 = ya == ya2 ? fA : fA2;
        long jI = AbstractC2504wk.i(f5, f5);
        if (ya == ya2) {
            fA = fA2;
        }
        long jI2 = AbstractC2504wk.i(fA, fA);
        float f6 = ya == ya2 ? fA3 : fA4;
        long jI3 = AbstractC2504wk.i(f6, f6);
        if (ya != ya2) {
            fA4 = fA3;
        }
        return new C2710zN(new C2408vX(c1470jUG.f2011a, c1470jUG.b, c1470jUG.c, c1470jUG.d, jI, jI2, jI3, AbstractC2504wk.i(fA4, fA4)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2486wX)) {
            return false;
        }
        C2486wX c2486wX = (C2486wX) obj;
        if (!AbstractC0155Dy.n(this.f2733a, c2486wX.f2733a)) {
            return false;
        }
        if (!AbstractC0155Dy.n(this.b, c2486wX.b)) {
            return false;
        }
        if (AbstractC0155Dy.n(this.c, c2486wX.c)) {
            return AbstractC0155Dy.n(this.d, c2486wX.d);
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.f2733a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f2733a + ", topEnd = " + this.b + ", bottomEnd = " + this.c + ", bottomStart = " + this.d + ')';
    }
}
