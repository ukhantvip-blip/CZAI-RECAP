package a;

/* JADX INFO: renamed from: a.kO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1542kO implements InterfaceC1464jO {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2068a;
    public final float b;
    public final float c;
    public final float d;

    public C1542kO(float f, float f2, float f3, float f4) {
        this.f2068a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    @Override // a.InterfaceC1464jO
    public final float a() {
        return this.d;
    }

    @Override // a.InterfaceC1464jO
    public final float b() {
        return this.b;
    }

    @Override // a.InterfaceC1464jO
    public final float c(YA ya) {
        return ya == YA.f1432a ? this.f2068a : this.c;
    }

    @Override // a.InterfaceC1464jO
    public final float d(YA ya) {
        return ya == YA.f1432a ? this.c : this.f2068a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1542kO)) {
            return false;
        }
        C1542kO c1542kO = (C1542kO) obj;
        return C1417in.b(this.f2068a, c1542kO.f2068a) && C1417in.b(this.b, c1542kO.b) && C1417in.b(this.c, c1542kO.c) && C1417in.b(this.d, c1542kO.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC0329Kq.a(this.c, AbstractC0329Kq.a(this.b, Float.hashCode(this.f2068a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) C1417in.c(this.f2068a)) + ", top=" + ((Object) C1417in.c(this.b)) + ", end=" + ((Object) C1417in.c(this.c)) + ", bottom=" + ((Object) C1417in.c(this.d)) + ')';
    }
}
