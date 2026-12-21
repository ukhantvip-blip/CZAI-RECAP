package a;

import androidx.media3.common.util.Log;
import com.recapai.app.nara.NaraRam;

/* JADX INFO: renamed from: a.dm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1028dm {
    default float K(long j) {
        if (!X80.a(W80.b(j), NaraRam.DISABLED_BELOW_TOTAL_BYTES)) {
            throw new IllegalStateException("Only Sp can convert to Px".toString());
        }
        float[] fArr = AbstractC2669yt.f2863a;
        if (i() < 1.03f || ((Boolean) AbstractC0072At.f160a.getValue()).booleanValue()) {
            return i() * W80.c(j);
        }
        InterfaceC2591xt interfaceC2591xtA = AbstractC2669yt.a(i());
        float fC = W80.c(j);
        return interfaceC2591xtA == null ? i() * fC : interfaceC2591xtA.b(fC);
    }

    default int Q(float f) {
        float fZ = z(f);
        return Float.isInfinite(fZ) ? Log.LOG_LEVEL_OFF : AbstractC1768nG.S(fZ);
    }

    float a();

    default long a0(long j) {
        return j != C1650ln.c ? AbstractC0673Xx.b(z(C1650ln.b(j)), z(C1650ln.a(j))) : C1047e20.c;
    }

    default float c0(long j) {
        if (X80.a(W80.b(j), NaraRam.DISABLED_BELOW_TOTAL_BYTES)) {
            return z(K(j));
        }
        throw new IllegalStateException("Only Sp can convert to Px".toString());
    }

    float i();

    default long l0(float f) {
        return v(w0(f));
    }

    default float s0(int i) {
        return i / a();
    }

    default long v(float f) {
        float[] fArr = AbstractC2669yt.f2863a;
        if (!(i() >= 1.03f) || ((Boolean) AbstractC0072At.f160a.getValue()).booleanValue()) {
            return AbstractC1194fx.Q(f / i(), NaraRam.DISABLED_BELOW_TOTAL_BYTES);
        }
        InterfaceC2591xt interfaceC2591xtA = AbstractC2669yt.a(i());
        return AbstractC1194fx.Q(interfaceC2591xtA != null ? interfaceC2591xtA.a(f) : f / i(), NaraRam.DISABLED_BELOW_TOTAL_BYTES);
    }

    default long w(long j) {
        int i = C1047e20.d;
        if (j != C1047e20.c) {
            return Cf0.d(w0(C1047e20.d(j)), w0(C1047e20.b(j)));
        }
        int i2 = C1650ln.d;
        return C1650ln.c;
    }

    default float w0(float f) {
        return f / a();
    }

    default float z(float f) {
        return a() * f;
    }
}
