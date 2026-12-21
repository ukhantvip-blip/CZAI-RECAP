package a;

import android.os.Build;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Objects;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: a.Ex, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0180Ex {
    public static final C2 c = new C2(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f371a;
    public final boolean b;

    public C0180Ex(byte[] bArr) throws GeneralSecurityException {
        if (!AbstractC2146s70.b(2)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        AbstractC1637lc0.a(bArr.length);
        this.f371a = new SecretKeySpec(bArr, "AES");
        this.b = true;
    }

    public static AlgorithmParameterSpec a(byte[] bArr) {
        int length = bArr.length;
        if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            int i = AbstractC1249gc0.f1871a;
            Integer numValueOf = !Objects.equals(System.getProperty("java.vendor"), "The Android Project") ? null : Integer.valueOf(Build.VERSION.SDK_INT);
            if ((numValueOf != null ? numValueOf.intValue() : -1) <= 19) {
                return new IvParameterSpec(bArr, 0, length);
            }
        }
        return new GCMParameterSpec(128, bArr, 0, length);
    }
}
