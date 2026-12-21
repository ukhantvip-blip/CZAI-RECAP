package a;

/* JADX INFO: renamed from: a.zr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2745zr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2918a;
    public final float b;

    public C2745zr(float f, InterfaceC1028dm interfaceC1028dm) {
        this.f2918a = f;
        float fA = interfaceC1028dm.a();
        float f2 = AbstractC0070Ar.f158a;
        this.b = fA * 386.0878f * 160.0f * 0.84f;
    }

    public final C2667yr a(float f) {
        double dB = b(f);
        double d = AbstractC0070Ar.f158a;
        double d2 = d - 1.0d;
        return new C2667yr(f, (float) (Math.exp((d / d2) * dB) * ((double) (this.f2918a * this.b))), (long) (Math.exp(dB / d2) * 1000.0d));
    }

    public final double b(float f) {
        float[] fArr = O5.f852a;
        return Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (this.f2918a * this.b)));
    }
}
