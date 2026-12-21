package a;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: a.dS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1003dS implements InterfaceC0846bS, InterfaceC2650yc0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1716a;
    public final Object b;
    public Object c;
    public Object d;

    public C1003dS(String str, SecretKeySpec secretKeySpec) throws GeneralSecurityException {
        C0924cS c0924cS = new C0924cS(this);
        this.b = c0924cS;
        if (!AbstractC2146s70.b(2)) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.c = str;
        this.d = secretKeySpec;
        if (secretKeySpec.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        switch (str) {
            case "HMACSHA1":
                this.f1716a = 20;
                break;
            case "HMACSHA224":
                this.f1716a = 28;
                break;
            case "HMACSHA256":
                this.f1716a = 32;
                break;
            case "HMACSHA384":
                this.f1716a = 48;
                break;
            case "HMACSHA512":
                this.f1716a = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
        }
        c0924cS.get();
    }

    @Override // a.InterfaceC2572xc0
    public T7 c(long j, T7 t7, T7 t8, T7 t9) {
        int iB = (int) AbstractC2205sx.B((j / 1000000) - ((long) 0), 0L, i());
        Integer numValueOf = Integer.valueOf(iB);
        Map map = (Map) this.b;
        if (map.containsKey(numValueOf)) {
            return (T7) ((TO) AbstractC1224gG.i0(Integer.valueOf(iB), map)).f1166a;
        }
        int i = this.f1716a;
        if (iB >= i) {
            return t8;
        }
        if (iB <= 0) {
            return t7;
        }
        InterfaceC2196so interfaceC2196so = AbstractC2430vo.d;
        T7 t10 = t7;
        int i2 = 0;
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            TO to = (TO) entry.getValue();
            if (iB > iIntValue && iIntValue >= i2) {
                t10 = (T7) to.f1166a;
                interfaceC2196so = (InterfaceC2196so) to.b;
                i2 = iIntValue;
            } else if (iB < iIntValue && iIntValue <= i) {
                t8 = (T7) to.f1166a;
                i = iIntValue;
            }
        }
        float fA = interfaceC2196so.a((iB - i2) / (i - i2));
        if (((T7) this.c) == null) {
            this.c = t7.c();
            this.d = t7.c();
        }
        int iB2 = t10.b();
        for (int i3 = 0; i3 < iB2; i3++) {
            T7 t11 = (T7) this.c;
            if (t11 == null) {
                AbstractC0155Dy.f0("valueVector");
                throw null;
            }
            float fA2 = t10.a(i3);
            float fA3 = t8.a(i3);
            Ta0 ta0 = AbstractC2027qc0.f2403a;
            t11.e((fA3 * fA) + ((1 - fA) * fA2), i3);
        }
        T7 t12 = (T7) this.c;
        if (t12 != null) {
            return t12;
        }
        AbstractC0155Dy.f0("valueVector");
        throw null;
    }

    @Override // a.InterfaceC0846bS
    public byte[] d(int i, byte[] bArr) throws InvalidAlgorithmParameterException {
        if (i > this.f1716a) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        C0924cS c0924cS = (C0924cS) this.b;
        ((Mac) c0924cS.get()).update(bArr);
        return Arrays.copyOf(((Mac) c0924cS.get()).doFinal(), i);
    }

    @Override // a.InterfaceC2572xc0
    public T7 e(long j, T7 t7, T7 t8, T7 t9) {
        long jB = AbstractC2205sx.B((j / 1000000) - ((long) 0), 0L, i());
        if (jB <= 0) {
            return t9;
        }
        T7 t7C = c((jB - 1) * 1000000, t7, t8, t9);
        T7 t7C2 = c(jB * 1000000, t7, t8, t9);
        if (((T7) this.c) == null) {
            this.c = t7.c();
            this.d = t7.c();
        }
        int iB = t7C.b();
        for (int i = 0; i < iB; i++) {
            T7 t10 = (T7) this.d;
            if (t10 == null) {
                AbstractC0155Dy.f0("velocityVector");
                throw null;
            }
            t10.e((t7C.a(i) - t7C2.a(i)) * 1000.0f, i);
        }
        T7 t11 = (T7) this.d;
        if (t11 != null) {
            return t11;
        }
        AbstractC0155Dy.f0("velocityVector");
        throw null;
    }

    @Override // a.InterfaceC2650yc0
    public int g() {
        return 0;
    }

    @Override // a.InterfaceC2650yc0
    public int i() {
        return this.f1716a;
    }

    public C1003dS(int i, EnumC1326hc enumC1326hc, InterfaceC0372Mi interfaceC0372Mi, InterfaceC0278Ir interfaceC0278Ir) {
        this.b = interfaceC0278Ir;
        this.f1716a = i;
        this.c = enumC1326hc;
        this.d = interfaceC0372Mi;
    }

    public C1003dS(LinkedHashMap linkedHashMap, int i) {
        this.b = linkedHashMap;
        this.f1716a = i;
    }
}
