package a;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import com.recapai.app.ui.theme.CrownDrawing;
import java.io.Serializable;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Signature;
import java.util.Arrays;
import java.util.UUID;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* JADX INFO: renamed from: a.rp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2119rp implements InterfaceC2197sp, InterfaceC0906cA, InterfaceC0997dM, InterfaceC2637yS {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2464a;

    public /* synthetic */ C2119rp(int i) {
        this.f2464a = i;
    }

    public static final float a(float f, float[] fArr, float[] fArr2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float fMax;
        float fAbs = Math.abs(f);
        float fSignum = Math.signum(f);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            fMax = fSignum * fArr2[iBinarySearch];
        } else {
            int i = -(iBinarySearch + 1);
            int i2 = i - 1;
            if (i2 >= fArr.length - 1) {
                float f6 = fArr[fArr.length - 1];
                return f6 == CrownDrawing.CENTER_Y_DP ? CrownDrawing.CENTER_Y_DP : (fArr2[fArr.length - 1] / f6) * f;
            }
            if (i2 == -1) {
                float f7 = fArr[0];
                f4 = fArr2[0];
                f5 = f7;
                f3 = 0.0f;
                f2 = 0.0f;
            } else {
                float f8 = fArr[i2];
                float f9 = fArr[i];
                f2 = fArr2[i2];
                f3 = f8;
                f4 = fArr2[i];
                f5 = f9;
            }
            fMax = fSignum * (((f4 - f2) * Math.max(CrownDrawing.CENTER_Y_DP, Math.min(1.0f, f3 == f5 ? 0.0f : (fAbs - f3) / (f5 - f3)))) + f2);
        }
        return fMax;
    }

    public static OJ c(Context context, AbstractC0995dK abstractC0995dK, Bundle bundle, RD rd, XJ xj) {
        String string = UUID.randomUUID().toString();
        AbstractC0155Dy.t(string, "randomUUID().toString()");
        AbstractC0155Dy.u(abstractC0995dK, "destination");
        AbstractC0155Dy.u(rd, "hostLifecycleState");
        return new OJ(context, abstractC0995dK, bundle, rd, xj, string, null);
    }

    public static Typeface f(String str, C0150Dt c0150Dt, int i) {
        if (C0098Bt.a(i, 0) && AbstractC0155Dy.n(c0150Dt, C0150Dt.d) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), c0150Dt.f320a, C0098Bt.a(i, 1));
    }

    public static Typeface g(String str, C0150Dt c0150Dt, int i) {
        if (C0098Bt.a(i, 0) && AbstractC0155Dy.n(c0150Dt, C0150Dt.d) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iW = AbstractC0925cT.w(c0150Dt, i);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iW) : Typeface.create(str, iW);
    }

    private final void o(int i, Serializable serializable) {
    }

    public void b(androidx.compose.ui.node.a aVar, long j, C1736mv c1736mv, boolean z, boolean z2) {
        switch (this.f2464a) {
            case 21:
                aVar.u(j, c1736mv, z, z2);
                break;
            default:
                VK vk = aVar.z;
                vk.c.Y0(ZK.K, vk.c.S0(j), c1736mv, true, z2);
                break;
        }
    }

    @Override // a.InterfaceC2637yS
    public void d(int i, Serializable serializable) {
        String str;
        switch (this.f2464a) {
            case 28:
                break;
            default:
                switch (i) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case 2:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case 3:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case 4:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case 5:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case 6:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case 7:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case 8:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case 10:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case 11:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i == 6 || i == 7 || i == 8) {
                    Log.e("ProfileInstaller", str, (Throwable) serializable);
                }
                break;
        }
    }

    @Override // a.InterfaceC2197sp
    public Object e(String str, Provider provider) {
        switch (this.f2464a) {
            case 0:
                return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
            case 1:
                return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
            case 2:
                return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
            case 3:
                return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
            case 4:
                return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
            default:
                return provider == null ? Signature.getInstance(str) : Signature.getInstance(str, provider);
        }
    }

    @Override // a.InterfaceC0997dM
    public int h(int i) {
        return i;
    }

    public Typeface i(C0150Dt c0150Dt, int i) {
        switch (this.f2464a) {
            case 25:
                return f(null, c0150Dt, i);
            default:
                return g(null, c0150Dt, i);
        }
    }

    @Override // a.InterfaceC0997dM
    public int j(int i) {
        return i;
    }

    public Typeface k(C0099Bu c0099Bu, C0150Dt c0150Dt, int i) {
        switch (this.f2464a) {
            case 25:
                return f(c0099Bu.e, c0150Dt, i);
            default:
                String strK = c0099Bu.e;
                int i2 = c0150Dt.f320a / 100;
                if (i2 >= 0 && i2 < 2) {
                    strK = AbstractC2146s70.k(strK, "-thin");
                } else if (2 <= i2 && i2 < 4) {
                    strK = AbstractC2146s70.k(strK, "-light");
                } else if (i2 != 4) {
                    if (i2 == 5) {
                        strK = AbstractC2146s70.k(strK, "-medium");
                    } else if ((6 > i2 || i2 >= 8) && 8 <= i2 && i2 < 11) {
                        strK = AbstractC2146s70.k(strK, "-black");
                    }
                }
                Typeface typeface = null;
                if (strK.length() != 0) {
                    Typeface typefaceG = g(strK, c0150Dt, i);
                    if (!AbstractC0155Dy.n(typefaceG, Typeface.create(Typeface.DEFAULT, AbstractC0925cT.w(c0150Dt, i))) && !AbstractC0155Dy.n(typefaceG, g(null, c0150Dt, i))) {
                        typeface = typefaceG;
                    }
                }
                return typeface == null ? g(c0099Bu.e, c0150Dt, i) : typeface;
        }
    }

    public int l() {
        switch (this.f2464a) {
            case 21:
                return 16;
            default:
                return 8;
        }
    }

    @Override // a.InterfaceC0906cA
    public int m(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
            long jE = AbstractC2438vw.e(keyEvent.getKeyCode());
            if (C0493Qz.a(jE, AbstractC1068eG.i)) {
                i = 41;
            } else if (C0493Qz.a(jE, AbstractC1068eG.j)) {
                i = 42;
            } else if (C0493Qz.a(jE, AbstractC1068eG.k)) {
                i = 33;
            } else if (C0493Qz.a(jE, AbstractC1068eG.l)) {
                i = 34;
            }
        } else if (keyEvent.isAltPressed()) {
            long jE2 = AbstractC2438vw.e(keyEvent.getKeyCode());
            if (C0493Qz.a(jE2, AbstractC1068eG.i)) {
                i = 9;
            } else if (C0493Qz.a(jE2, AbstractC1068eG.j)) {
                i = 10;
            } else if (C0493Qz.a(jE2, AbstractC1068eG.k)) {
                i = 15;
            } else if (C0493Qz.a(jE2, AbstractC1068eG.l)) {
                i = 16;
            }
        }
        return i == 0 ? AbstractC1062eA.f1753a.m(keyEvent) : i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [a.fJ] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [a.fJ] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r8v0, types: [a.FH] */
    /* JADX WARN: Type inference failed for: r8v1, types: [a.FH] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [a.FH] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public boolean n(FH fh) {
        switch (this.f2464a) {
            case 21:
                ?? c1149fJ = 0;
                while (true) {
                    int i = 0;
                    if (fh == 0) {
                        break;
                    }
                    if (fh instanceof InterfaceC1157fR) {
                        ((InterfaceC1157fR) fh).q0();
                    } else if ((fh.c & 16) != 0 && (fh instanceof AbstractC0583Ul)) {
                        FH fh2 = ((AbstractC0583Ul) fh).q;
                        c1149fJ = c1149fJ;
                        fh = fh;
                        while (fh2 != null) {
                            if ((fh2.c & 16) != 0) {
                                i++;
                                if (i == 1) {
                                    c1149fJ = c1149fJ;
                                    fh = fh2;
                                } else {
                                    if (c1149fJ == 0) {
                                        c1149fJ = new C1149fJ(new FH[16]);
                                    }
                                    if (fh != 0) {
                                        c1149fJ.c(fh);
                                        fh = 0;
                                    }
                                    c1149fJ.c(fh2);
                                }
                            }
                            fh2 = fh2.f;
                            c1149fJ = c1149fJ;
                            fh = fh;
                        }
                        if (i == 1) {
                        }
                    }
                    fh = Cf0.k(c1149fJ);
                }
                break;
        }
        return false;
    }

    public void p(View view, int i, int i2) {
    }

    public boolean q(androidx.compose.ui.node.a aVar) {
        switch (this.f2464a) {
            case 21:
                return true;
            default:
                SZ szN = aVar.n();
                boolean z = false;
                if (szN != null && szN.c) {
                    z = true;
                }
                return !z;
        }
    }

    public C2119rp(int i, int i2) {
        this.f2464a = 12;
    }
}
