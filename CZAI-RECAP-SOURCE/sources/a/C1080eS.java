package a;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;

/* JADX INFO: renamed from: a.eS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1080eS implements BF {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0846bS f1765a;
    public final int b;

    public C1080eS(InterfaceC0846bS interfaceC0846bS, int i) throws InvalidAlgorithmParameterException {
        this.f1765a = interfaceC0846bS;
        this.b = i;
        if (i < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        interfaceC0846bS.d(i, new byte[0]);
    }

    @Override // a.BF
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!MessageDigest.isEqual(b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // a.BF
    public final byte[] b(byte[] bArr) {
        return this.f1765a.d(this.b, bArr);
    }
}
