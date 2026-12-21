package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.Er, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0174Er implements InterfaceC0122Cr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f366a;
    public final C1363i40 b;

    public C0174Er(float f, float f2, float f3) {
        this.f366a = f3;
        C1363i40 c1363i40 = new C1363i40();
        c1363i40.f1940a = 1.0f;
        double dSqrt = Math.sqrt(50.0d);
        c1363i40.b = dSqrt;
        c1363i40.g = 1.0f;
        if (f < CrownDrawing.CENTER_Y_DP) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        c1363i40.g = f;
        c1363i40.c = false;
        if (((float) (dSqrt * dSqrt)) <= CrownDrawing.CENTER_Y_DP) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        c1363i40.b = Math.sqrt(f2);
        c1363i40.c = false;
        this.b = c1363i40;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0144  */
    @Override // a.InterfaceC0122Cr
    public final long b(float f, float f2, float f3) {
        double d;
        boolean z;
        boolean z2;
        double d2;
        double dLog;
        long j;
        double d3;
        C1363i40 c1363i40 = this.b;
        double d4 = c1363i40.b;
        float f4 = c1363i40.g;
        float f5 = this.f366a;
        double d5 = (float) (d4 * d4);
        double d6 = f4;
        double d7 = f3 / f5;
        double d8 = (f - f2) / f5;
        double d9 = 1.0f;
        double dSqrt = d6 * 2.0d * Math.sqrt(d5);
        double d10 = (dSqrt * dSqrt) - (d5 * 4.0d);
        double d11 = -dSqrt;
        C2188sg c2188sg = d10 < 0.0d ? new C2188sg(0.0d, Math.sqrt(Math.abs(d10))) : new C2188sg(Math.sqrt(d10), 0.0d);
        c2188sg.f2516a = (c2188sg.f2516a + d11) * 0.5d;
        c2188sg.b *= 0.5d;
        C2188sg c2188sg2 = d10 < 0.0d ? new C2188sg(0.0d, Math.sqrt(Math.abs(d10))) : new C2188sg(Math.sqrt(d10), 0.0d);
        double d12 = -1;
        double d13 = c2188sg2.f2516a * d12;
        double d14 = c2188sg2.b * d12;
        c2188sg2.f2516a = (d13 + d11) * 0.5d;
        c2188sg2.b = d14 * 0.5d;
        if (d8 == 0.0d && d7 == 0.0d) {
            j = 0;
        } else {
            if (d8 < 0.0d) {
                d7 = -d7;
            }
            double dAbs = Math.abs(d8);
            int i = 0;
            if (d6 > 1.0d) {
                double d15 = c2188sg.f2516a;
                double d16 = c2188sg2.f2516a;
                double d17 = (d15 * dAbs) - d7;
                double d18 = d15 - d16;
                double d19 = d17 / d18;
                double d20 = dAbs - d19;
                dLog = Math.log(Math.abs(d9 / d20)) / d15;
                double dLog2 = Math.log(Math.abs(d9 / d19)) / d16;
                if (!((Double.isInfinite(dLog) || Double.isNaN(dLog)) ? false : true)) {
                    dLog = dLog2;
                } else if (!(!((Double.isInfinite(dLog2) || Double.isNaN(dLog2)) ? false : true))) {
                    dLog = Math.max(dLog, dLog2);
                }
                double d21 = d20 * d15;
                double dLog3 = Math.log(d21 / ((-d19) * d16)) / (d16 - d15);
                if (Double.isNaN(dLog3) || dLog3 <= 0.0d) {
                    d3 = -d9;
                } else if (dLog3 <= 0.0d) {
                    d3 = d9;
                    dLog = Math.log((-((d19 * d16) * d16)) / (d21 * d15)) / d18;
                } else if ((-((Math.exp(dLog3 * d16) * d19) + (Math.exp(d15 * dLog3) * d20))) < d9) {
                    d3 = -d9;
                    dLog = (d19 <= 0.0d || d20 >= 0.0d) ? dLog : 0.0d;
                } else {
                    d3 = d9;
                    dLog = Math.log((-((d19 * d16) * d16)) / (d21 * d15)) / d18;
                }
                double d22 = d19 * d16;
                if (Math.abs((Math.exp(d16 * dLog) * d22) + (Math.exp(d15 * dLog) * d21)) >= 1.0E-4d) {
                    double dAbs2 = Double.MAX_VALUE;
                    for (double d23 = 0.001d; dAbs2 > d23 && i < 100; d23 = 0.001d) {
                        i++;
                        double d24 = d15 * dLog;
                        double d25 = d16 * dLog;
                        double dExp = dLog - ((((Math.exp(d25) * d19) + (Math.exp(d24) * d20)) + d3) / ((Math.exp(d25) * d22) + (Math.exp(d24) * d21)));
                        dAbs2 = Math.abs(dLog - dExp);
                        dLog = dExp;
                    }
                }
            } else {
                C2188sg c2188sg3 = c2188sg;
                if (d6 < 1.0d) {
                    d = d9;
                    double d26 = c2188sg3.f2516a;
                    double d27 = (d7 - (d26 * dAbs)) / c2188sg3.b;
                    dLog = Math.log(d / Math.sqrt((d27 * d27) + (dAbs * dAbs))) / d26;
                } else {
                    d = d9;
                    double d28 = c2188sg3.f2516a;
                    double d29 = d28 * dAbs;
                    double d30 = d7 - d29;
                    double dLog4 = Math.log(Math.abs(d / dAbs)) / d28;
                    double dLog5 = Math.log(Math.abs(d / d30));
                    double dLog6 = dLog5;
                    for (int i2 = 0; i2 < 6; i2++) {
                        dLog6 = dLog5 - Math.log(Math.abs(dLog6 / d28));
                    }
                    double d31 = dLog6 / d28;
                    if (Double.isInfinite(dLog4) || Double.isNaN(dLog4)) {
                        z = false;
                        z2 = true;
                    } else {
                        z2 = true;
                        z = true;
                    }
                    if (!z) {
                        dLog4 = d31;
                    } else if (!(!((Double.isInfinite(d31) || Double.isNaN(d31)) ? false : z2))) {
                        dLog4 = Math.max(dLog4, d31);
                    }
                    double d32 = (-(d29 + d30)) / (d28 * d30);
                    double d33 = d28 * d32;
                    double d34 = dLog4;
                    double dExp2 = (Math.exp(d33) * d30 * d32) + (Math.exp(d33) * dAbs);
                    if (Double.isNaN(d32) || d32 <= 0.0d) {
                        d = -d;
                        d2 = d34;
                    } else if (d32 <= 0.0d || (-dExp2) >= d) {
                        d2 = (-(2.0d / d28)) - (dAbs / d30);
                    } else {
                        d2 = (d30 >= 0.0d || dAbs <= 0.0d) ? d34 : 0.0d;
                        d = -d;
                    }
                    double dAbs3 = Double.MAX_VALUE;
                    for (double d35 = 0.001d; dAbs3 > d35 && i < 100; d35 = 0.001d) {
                        i++;
                        double d36 = d28 * d2;
                        double dExp3 = d2 - (((Math.exp(d36) * ((d30 * d2) + dAbs)) + d) / (Math.exp(d36) * (((d36 + ((double) 1)) * d30) + d29)));
                        dAbs3 = Math.abs(d2 - dExp3);
                        d2 = dExp3;
                    }
                    dLog = d2;
                }
            }
            j = (long) (dLog * 1000.0d);
        }
        return j * 1000000;
    }

    @Override // a.InterfaceC0122Cr
    public final float c(float f, float f2, float f3, long j) {
        C1363i40 c1363i40 = this.b;
        c1363i40.f1940a = f2;
        return Float.intBitsToFloat((int) (c1363i40.a(f, f3, j / 1000000) >> 32));
    }

    @Override // a.InterfaceC0122Cr
    public final float d(float f, float f2, float f3, long j) {
        C1363i40 c1363i40 = this.b;
        c1363i40.f1940a = f2;
        return Float.intBitsToFloat((int) (c1363i40.a(f, f3, j / 1000000) & 4294967295L));
    }

    @Override // a.InterfaceC0122Cr
    public final float e(float f, float f2, float f3) {
        return CrownDrawing.CENTER_Y_DP;
    }
}
