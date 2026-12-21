package a;

import java.util.Arrays;

/* JADX INFO: renamed from: a.Nc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0392Nc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f828a;

    public C0392Nc(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        this.f828a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i);
    }

    public static C0392Nc a(byte[] bArr) {
        if (bArr != null) {
            return new C0392Nc(bArr, bArr.length);
        }
        throw new NullPointerException("data must be non-null");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0392Nc) {
            return Arrays.equals(((C0392Nc) obj).f828a, this.f828a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f828a);
    }

    public final String toString() {
        return "Bytes(" + AbstractC0129Cy.t(this.f828a) + ")";
    }
}
