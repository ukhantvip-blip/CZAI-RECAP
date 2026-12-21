package a;

/* JADX INFO: renamed from: a.Cr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0122Cr extends N7 {
    @Override // a.N7
    default InterfaceC2572xc0 a(Ta0 ta0) {
        return new U2(this);
    }

    long b(float f, float f2, float f3);

    float c(float f, float f2, float f3, long j);

    float d(float f, float f2, float f3, long j);

    default float e(float f, float f2, float f3) {
        return d(f, f2, f3, b(f, f2, f3));
    }
}
