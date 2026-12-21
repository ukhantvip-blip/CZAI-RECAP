package a;

import android.util.Log;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: renamed from: a.d3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0971d3 implements U1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1694a;
    public final Object b;

    public C0971d3(byte[] bArr, int i) throws GeneralSecurityException {
        this.f1694a = i;
        switch (i) {
            case 2:
                this.b = new C0232Gx(bArr, 0);
                return;
            case 3:
                this.b = new C0232Gx(bArr, 1);
                return;
            default:
                if (!AbstractC2146s70.b(2)) {
                    throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
                }
                this.b = new C0180Ex(bArr);
                return;
        }
    }

    @Override // a.U1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Object obj = this.b;
        switch (this.f1694a) {
            case 0:
                byte[] bArrA = IT.a(12);
                C0180Ex c0180Ex = (C0180Ex) obj;
                c0180Ex.getClass();
                if (bArrA.length != 12) {
                    throw new GeneralSecurityException("iv is wrong size");
                }
                if (bArr.length > 2147483619) {
                    throw new GeneralSecurityException("plaintext too long");
                }
                boolean z = c0180Ex.b;
                byte[] bArr3 = new byte[z ? bArr.length + 28 : bArr.length + 16];
                if (z) {
                    System.arraycopy(bArrA, 0, bArr3, 0, 12);
                }
                AlgorithmParameterSpec algorithmParameterSpecA = C0180Ex.a(bArrA);
                C2 c2 = C0180Ex.c;
                ((Cipher) c2.get()).init(1, c0180Ex.f371a, algorithmParameterSpecA);
                if (bArr2 != null && bArr2.length != 0) {
                    ((Cipher) c2.get()).updateAAD(bArr2);
                }
                int iDoFinal = ((Cipher) c2.get()).doFinal(bArr, 0, bArr.length, bArr3, z ? 12 : 0);
                if (iDoFinal == bArr.length + 16) {
                    return bArr3;
                }
                throw new GeneralSecurityException(AbstractC2146s70.h(iDoFinal - bArr.length, "encryption failed; GCM tag must be 16 bytes, but got only ", " bytes"));
            case 1:
                try {
                    return d(bArr, bArr2);
                } catch (GeneralSecurityException | ProviderException e) {
                    Log.w("d3", "encountered a potentially transient KeyStore error, will wait and retry", e);
                    try {
                        Thread.sleep((int) (Math.random() * 100.0d));
                        break;
                    } catch (InterruptedException unused) {
                    }
                    return d(bArr, bArr2);
                }
            case 2:
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 28);
                byte[] bArrA2 = IT.a(12);
                byteBufferAllocate.put(bArrA2);
                ((C0232Gx) obj).b(byteBufferAllocate, bArrA2, bArr, bArr2);
                return byteBufferAllocate.array();
            default:
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArr.length + 40);
                byte[] bArrA3 = IT.a(24);
                byteBufferAllocate2.put(bArrA3);
                ((C0232Gx) obj).b(byteBufferAllocate2, bArrA3, bArr, bArr2);
                return byteBufferAllocate2.array();
        }
    }

    @Override // a.U1
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Object obj = this.b;
        switch (this.f1694a) {
            case 0:
                byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
                C0180Ex c0180Ex = (C0180Ex) obj;
                c0180Ex.getClass();
                if (bArrCopyOf.length != 12) {
                    throw new GeneralSecurityException("iv is wrong size");
                }
                boolean z = c0180Ex.b;
                if (bArr.length < (z ? 28 : 16)) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                if (z && !ByteBuffer.wrap(bArrCopyOf).equals(ByteBuffer.wrap(bArr, 0, 12))) {
                    throw new GeneralSecurityException("iv does not match prepended iv");
                }
                AlgorithmParameterSpec algorithmParameterSpecA = C0180Ex.a(bArrCopyOf);
                C2 c2 = C0180Ex.c;
                ((Cipher) c2.get()).init(2, c0180Ex.f371a, algorithmParameterSpecA);
                if (bArr2 != null && bArr2.length != 0) {
                    ((Cipher) c2.get()).updateAAD(bArr2);
                }
                int i = z ? 12 : 0;
                int length = bArr.length;
                if (z) {
                    length -= 12;
                }
                return ((Cipher) c2.get()).doFinal(bArr, i, length);
            case 1:
                if (bArr.length < 28) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                try {
                    return c(bArr, bArr2);
                } catch (ProviderException e) {
                    e = e;
                    Log.w("d3", "encountered a potentially transient KeyStore error, will wait and retry", e);
                    try {
                        Thread.sleep((int) (Math.random() * 100.0d));
                        break;
                    } catch (InterruptedException unused) {
                    }
                    return c(bArr, bArr2);
                } catch (AEADBadTagException e2) {
                    throw e2;
                } catch (GeneralSecurityException e3) {
                    e = e3;
                    Log.w("d3", "encountered a potentially transient KeyStore error, will wait and retry", e);
                    Thread.sleep((int) (Math.random() * 100.0d));
                    return c(bArr, bArr2);
                }
            case 2:
                if (bArr.length >= 28) {
                    return ((C0232Gx) obj).a(ByteBuffer.wrap(bArr, 12, bArr.length - 12), Arrays.copyOf(bArr, 12), bArr2);
                }
                throw new GeneralSecurityException("ciphertext too short");
            default:
                if (bArr.length >= 40) {
                    return ((C0232Gx) obj).a(ByteBuffer.wrap(bArr, 24, bArr.length - 24), Arrays.copyOf(bArr, 24), bArr2);
                }
                throw new GeneralSecurityException("ciphertext too short");
        }
    }

    public byte[] c(byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, 0, 12);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, (SecretKey) this.b, gCMParameterSpec);
        cipher.updateAAD(bArr2);
        return cipher.doFinal(bArr, 12, bArr.length - 12);
    }

    public byte[] d(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, (SecretKey) this.b);
        cipher.updateAAD(bArr2);
        cipher.doFinal(bArr, 0, bArr.length, bArr3, 12);
        System.arraycopy(cipher.getIV(), 0, bArr3, 0, 12);
        return bArr3;
    }

    public C0971d3(String str, KeyStore keyStore) throws InvalidKeyException {
        this.f1694a = 1;
        SecretKey secretKey = (SecretKey) keyStore.getKey(str, null);
        this.b = secretKey;
        if (secretKey == null) {
            throw new InvalidKeyException(LM.n("Keystore cannot load the key with ID: ", str));
        }
    }
}
