package a;

/* JADX INFO: renamed from: a.Hc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0237Hc extends C0341Lc {
    public final int e;
    public final int f;

    public C0237Hc(byte[] bArr, int i, int i2) {
        super(bArr);
        C0341Lc.f(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // a.C0341Lc
    public final byte e(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(LM.h(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(LM.g(i, i2, "Index > length: ", ", "));
    }

    @Override // a.C0341Lc
    public final void h(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // a.C0341Lc
    public final int i() {
        return this.e;
    }

    @Override // a.C0341Lc
    public final byte j(int i) {
        return this.b[this.e + i];
    }

    @Override // a.C0341Lc
    public final int size() {
        return this.f;
    }
}
