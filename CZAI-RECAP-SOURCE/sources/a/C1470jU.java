package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.jU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1470jU {
    public static final C1470jU e = new C1470jU(CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2011a;
    public final float b;
    public final float c;
    public final float d;

    public C1470jU(float f, float f2, float f3, float f4) {
        this.f2011a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean a(long j) {
        return C0761aM.d(j) >= this.f2011a && C0761aM.d(j) < this.c && C0761aM.e(j) >= this.b && C0761aM.e(j) < this.d;
    }

    public final long b() {
        return AbstractC0569Tx.f((d() / 2.0f) + this.f2011a, (c() / 2.0f) + this.b);
    }

    public final float c() {
        return this.d - this.b;
    }

    public final float d() {
        return this.c - this.f2011a;
    }

    public final C1470jU e(C1470jU c1470jU) {
        return new C1470jU(Math.max(this.f2011a, c1470jU.f2011a), Math.max(this.b, c1470jU.b), Math.min(this.c, c1470jU.c), Math.min(this.d, c1470jU.d));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1470jU)) {
            return false;
        }
        C1470jU c1470jU = (C1470jU) obj;
        return Float.compare(this.f2011a, c1470jU.f2011a) == 0 && Float.compare(this.b, c1470jU.b) == 0 && Float.compare(this.c, c1470jU.c) == 0 && Float.compare(this.d, c1470jU.d) == 0;
    }

    public final C1470jU f(float f, float f2) {
        return new C1470jU(this.f2011a + f, this.b + f2, this.c + f, this.d + f2);
    }

    public final C1470jU g(long j) {
        return new C1470jU(C0761aM.d(j) + this.f2011a, C0761aM.e(j) + this.b, C0761aM.d(j) + this.c, C0761aM.e(j) + this.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC0329Kq.a(this.c, AbstractC0329Kq.a(this.b, Float.hashCode(this.f2011a) * 31, 31), 31);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + AbstractC1768nG.V(this.f2011a) + ", " + AbstractC1768nG.V(this.b) + ", " + AbstractC1768nG.V(this.c) + ", " + AbstractC1768nG.V(this.d) + ')';
    }
}
