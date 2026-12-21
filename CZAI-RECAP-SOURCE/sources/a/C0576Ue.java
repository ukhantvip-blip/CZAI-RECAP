package a;

import com.recapai.app.ui.theme.CrownDrawing;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: renamed from: a.Ue, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0576Ue {
    public static final long b = AbstractC2504wk.f(4278190080L);
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final /* synthetic */ int h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1240a;

    static {
        AbstractC2504wk.f(4282664004L);
        AbstractC2504wk.f(4287137928L);
        AbstractC2504wk.f(4291611852L);
        c = AbstractC2504wk.f(4294967295L);
        d = AbstractC2504wk.f(4294901760L);
        AbstractC2504wk.f(4278255360L);
        e = AbstractC2504wk.f(4278190335L);
        AbstractC2504wk.f(4294967040L);
        AbstractC2504wk.f(4278255615L);
        AbstractC2504wk.f(4294902015L);
        f = AbstractC2504wk.e(0);
        g = AbstractC2504wk.d(CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, C1332hf.s);
    }

    public /* synthetic */ C0576Ue(long j) {
        this.f1240a = j;
    }

    public static final /* synthetic */ C0576Ue a(long j) {
        return new C0576Ue(j);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0024 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0026  */
    /* JADX WARN: Code duplicated, block: B:18:0x002f  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    public static final long b(long j, AbstractC1021df abstractC1021df) {
        C0346Lh c0294Jh;
        long j2;
        long j3;
        C0346Lh c0346Lh;
        AbstractC1021df abstractC1021dfG = g(j);
        if (AbstractC0155Dy.n(abstractC1021df, abstractC1021dfG)) {
            return j;
        }
        PW pw = C1332hf.c;
        if (abstractC1021dfG == pw) {
            if (abstractC1021df == pw) {
                c0294Jh = C0346Lh.e;
            } else if (abstractC1021df == C1332hf.t) {
                c0294Jh = C0346Lh.f;
            } else if (abstractC1021dfG == abstractC1021df) {
                C0294Jh c0294Jh2 = C0346Lh.e;
                c0294Jh = new C0294Jh(abstractC1021dfG, abstractC1021dfG, 1);
            } else {
                j2 = abstractC1021dfG.b;
                j3 = AbstractC0785af.f1565a;
                if (AbstractC0785af.a(j2, j3) || !AbstractC0785af.a(abstractC1021df.b, j3)) {
                    c0346Lh = new C0346Lh(abstractC1021dfG, abstractC1021df, 0);
                } else {
                    c0346Lh = new C0320Kh((PW) abstractC1021dfG, (PW) abstractC1021df, 0);
                }
                c0294Jh = c0346Lh;
            }
        } else if (abstractC1021dfG == C1332hf.t && abstractC1021df == pw) {
            c0294Jh = C0346Lh.g;
        } else if (abstractC1021dfG == abstractC1021df) {
            C0294Jh c0294Jh3 = C0346Lh.e;
            c0294Jh = new C0294Jh(abstractC1021dfG, abstractC1021dfG, 1);
        } else {
            j2 = abstractC1021dfG.b;
            j3 = AbstractC0785af.f1565a;
            if (AbstractC0785af.a(j2, j3)) {
                c0346Lh = new C0346Lh(abstractC1021dfG, abstractC1021df, 0);
            } else {
                c0346Lh = new C0346Lh(abstractC1021dfG, abstractC1021df, 0);
            }
            c0294Jh = c0346Lh;
        }
        return c0294Jh.a(i(j), h(j), f(j), e(j));
    }

    public static long c(float f2, long j) {
        return AbstractC2504wk.d(i(j), h(j), f(j), f2, g(j));
    }

    public static final boolean d(long j, long j2) {
        return j == j2;
    }

    public static final float e(long j) {
        float fN;
        float f2;
        if ((63 & j) == 0) {
            fN = (float) AbstractC2439vx.N((j >>> 56) & 255);
            f2 = 255.0f;
        } else {
            fN = (float) AbstractC2439vx.N((j >>> 6) & 1023);
            f2 = 1023.0f;
        }
        return fN / f2;
    }

    public static final float f(long j) {
        return (63 & j) == 0 ? ((float) AbstractC2439vx.N((j >>> 32) & 255)) / 255.0f : AbstractC0096Br.b((short) ((j >>> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    public static final AbstractC1021df g(long j) {
        float[] fArr = C1332hf.f1922a;
        return C1332hf.u[(int) (j & 63)];
    }

    public static final float h(long j) {
        return (63 & j) == 0 ? ((float) AbstractC2439vx.N((j >>> 40) & 255)) / 255.0f : AbstractC0096Br.b((short) ((j >>> 32) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    public static final float i(long j) {
        return (63 & j) == 0 ? ((float) AbstractC2439vx.N((j >>> 48) & 255)) / 255.0f : AbstractC0096Br.b((short) ((j >>> 48) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    public static String j(long j) {
        return "Color(" + i(j) + ", " + h(j) + ", " + f(j) + ", " + e(j) + ", " + g(j).f1728a + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0576Ue) {
            return this.f1240a == ((C0576Ue) obj).f1240a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1240a);
    }

    public final String toString() {
        return j(this.f1240a);
    }
}
