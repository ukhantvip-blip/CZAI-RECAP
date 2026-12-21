package a;

/* JADX INFO: renamed from: a.Gc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0211Gc extends C0315Kc {
    public final int e;
    public final int f;

    public C0211Gc(byte[] bArr, int i, int i2) {
        super(bArr);
        AbstractC0366Mc.f(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // a.C0315Kc, a.AbstractC0366Mc
    public final byte e(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.d[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(LM.h(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(LM.g(i, i2, "Index > length: ", ", "));
    }

    @Override // a.C0315Kc, a.AbstractC0366Mc
    public final void h(int i, byte[] bArr) {
        System.arraycopy(this.d, this.e, bArr, 0, i);
    }

    @Override // a.C0315Kc, a.AbstractC0366Mc
    public final byte i(int i) {
        return this.d[this.e + i];
    }

    @Override // a.C0315Kc
    public final int l() {
        return this.e;
    }

    @Override // a.C0315Kc, a.AbstractC0366Mc
    public final int size() {
        return this.f;
    }
}
