package a;

import java.util.Iterator;

/* JADX INFO: renamed from: a.Kc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0315Kc extends AbstractC0366Mc {
    public final byte[] d;

    public C0315Kc(byte[] bArr) {
        this.f773a = 0;
        bArr.getClass();
        this.d = bArr;
    }

    @Override // a.AbstractC0366Mc
    public byte e(int i) {
        return this.d[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0366Mc) || size() != ((AbstractC0366Mc) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C0315Kc)) {
            return obj.equals(this);
        }
        C0315Kc c0315Kc = (C0315Kc) obj;
        int i = this.f773a;
        int i2 = c0315Kc.f773a;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > c0315Kc.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c0315Kc.size()) {
            StringBuilder sbM = AbstractC0329Kq.m(size, "Ran off end of other: 0, ", ", ");
            sbM.append(c0315Kc.size());
            throw new IllegalArgumentException(sbM.toString());
        }
        int iL = l() + size;
        int iL2 = l();
        int iL3 = c0315Kc.l();
        while (iL2 < iL) {
            if (this.d[iL2] != c0315Kc.d[iL3]) {
                return false;
            }
            iL2++;
            iL3++;
        }
        return true;
    }

    @Override // a.AbstractC0366Mc
    public void h(int i, byte[] bArr) {
        System.arraycopy(this.d, 0, bArr, 0, i);
    }

    @Override // a.AbstractC0366Mc
    public byte i(int i) {
        return this.d[i];
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0185Fc(this);
    }

    public int l() {
        return 0;
    }

    @Override // a.AbstractC0366Mc
    public int size() {
        return this.d.length;
    }
}
