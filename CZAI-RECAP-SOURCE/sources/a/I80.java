package a;

import android.graphics.RectF;
import android.text.Layout;
import com.recapai.app.ui.theme.CrownDrawing;
import java.text.BreakIterator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class I80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G80 f545a;
    public final C1536kI b;
    public final long c;
    public final float d;
    public final float e;
    public final ArrayList f;

    public I80(G80 g80, C1536kI c1536kI, long j) {
        this.f545a = g80;
        this.b = c1536kI;
        this.c = j;
        ArrayList arrayList = c1536kI.h;
        boolean zIsEmpty = arrayList.isEmpty();
        float fC = CrownDrawing.CENTER_Y_DP;
        this.d = zIsEmpty ? 0.0f : ((VO) arrayList.get(0)).f1280a.d.c(0);
        ArrayList arrayList2 = c1536kI.h;
        if (!arrayList2.isEmpty()) {
            VO vo = (VO) AbstractC0368Me.Q0(arrayList2);
            F80 f80 = vo.f1280a.d;
            fC = f80.c(f80.e - 1) + vo.f;
        }
        this.e = fC;
        this.f = c1536kI.g;
    }

    public final EnumC2407vW a(int i) {
        C1536kI c1536kI = this.b;
        c1536kI.d(i);
        int length = ((Y7) c1536kI.f2064a.b).f1428a.length();
        ArrayList arrayList = c1536kI.h;
        VO vo = (VO) arrayList.get(i == length ? AbstractC0394Ne.k0(arrayList) : AbstractC1194fx.q(i, arrayList));
        return vo.f1280a.d.d.isRtlCharAt(vo.a(i)) ? EnumC2407vW.b : EnumC2407vW.f2674a;
    }

    public final C1470jU b(int i) {
        float fH;
        float fH2;
        float fG;
        float fG2;
        C1536kI c1536kI = this.b;
        c1536kI.c(i);
        ArrayList arrayList = c1536kI.h;
        VO vo = (VO) arrayList.get(AbstractC1194fx.q(i, arrayList));
        C0820b6 c0820b6 = vo.f1280a;
        int iA = vo.a(i);
        CharSequence charSequence = c0820b6.e;
        if (iA < 0 || iA >= charSequence.length()) {
            StringBuilder sbM = AbstractC0329Kq.m(iA, "offset(", ") is out of bounds [0,");
            sbM.append(charSequence.length());
            sbM.append(')');
            throw new IllegalArgumentException(sbM.toString().toString());
        }
        F80 f80 = c0820b6.d;
        Layout layout = f80.d;
        int lineForOffset = layout.getLineForOffset(iA);
        float f = f80.f(lineForOffset);
        float fD = f80.d(lineForOffset);
        boolean z = layout.getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iA);
        if (!z || zIsRtlCharAt) {
            if (z && zIsRtlCharAt) {
                fG = f80.h(iA, false);
                fG2 = f80.h(iA + 1, true);
            } else if (zIsRtlCharAt) {
                fG = f80.g(iA, false);
                fG2 = f80.g(iA + 1, true);
            } else {
                fH = f80.h(iA, false);
                fH2 = f80.h(iA + 1, true);
            }
            float f2 = fG;
            fH = fG2;
            fH2 = f2;
        } else {
            fH = f80.g(iA, false);
            fH2 = f80.g(iA + 1, true);
        }
        RectF rectF = new RectF(fH, f, fH2, fD);
        float f3 = rectF.left;
        float f4 = rectF.top;
        float f5 = rectF.right;
        float f6 = rectF.bottom;
        long jF = AbstractC0569Tx.f(CrownDrawing.CENTER_Y_DP, vo.f);
        return new C1470jU(C0761aM.d(jF) + f3, C0761aM.e(jF) + f4, C0761aM.d(jF) + f5, C0761aM.e(jF) + f6);
    }

    public final C1470jU c(int i) {
        C1536kI c1536kI = this.b;
        c1536kI.d(i);
        int length = ((Y7) c1536kI.f2064a.b).f1428a.length();
        ArrayList arrayList = c1536kI.h;
        VO vo = (VO) arrayList.get(i == length ? AbstractC0394Ne.k0(arrayList) : AbstractC1194fx.q(i, arrayList));
        C0820b6 c0820b6 = vo.f1280a;
        int iA = vo.a(i);
        CharSequence charSequence = c0820b6.e;
        if (iA < 0 || iA > charSequence.length()) {
            StringBuilder sbM = AbstractC0329Kq.m(iA, "offset(", ") is out of bounds [0,");
            sbM.append(charSequence.length());
            sbM.append(']');
            throw new IllegalArgumentException(sbM.toString().toString());
        }
        F80 f80 = c0820b6.d;
        float fG = f80.g(iA, false);
        int lineForOffset = f80.d.getLineForOffset(iA);
        float f = f80.f(lineForOffset);
        float fD = f80.d(lineForOffset);
        long jF = AbstractC0569Tx.f(CrownDrawing.CENTER_Y_DP, vo.f);
        return new C1470jU(C0761aM.d(jF) + fG, C0761aM.e(jF) + f, C0761aM.d(jF) + fG, C0761aM.e(jF) + fD);
    }

    public final float d(int i) {
        C1536kI c1536kI = this.b;
        c1536kI.e(i);
        ArrayList arrayList = c1536kI.h;
        VO vo = (VO) arrayList.get(AbstractC1194fx.r(arrayList, i));
        C0820b6 c0820b6 = vo.f1280a;
        return c0820b6.d.d(i - vo.d) + vo.f;
    }

    public final int e(int i, boolean z) {
        int iE;
        C1536kI c1536kI = this.b;
        c1536kI.e(i);
        ArrayList arrayList = c1536kI.h;
        VO vo = (VO) arrayList.get(AbstractC1194fx.r(arrayList, i));
        C0820b6 c0820b6 = vo.f1280a;
        int i2 = i - vo.d;
        F80 f80 = c0820b6.d;
        if (z) {
            Layout layout = f80.d;
            if (layout.getEllipsisStart(i2) == 0) {
                C0750aB c0750aB = (C0750aB) f80.o.getValue();
                Layout layout2 = c0750aB.f1542a;
                iE = c0750aB.c(layout2.getLineEnd(i2), layout2.getLineStart(i2));
            } else {
                iE = layout.getEllipsisStart(i2) + layout.getLineStart(i2);
            }
        } else {
            iE = f80.e(i2);
        }
        return iE + vo.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I80)) {
            return false;
        }
        I80 i80 = (I80) obj;
        return AbstractC0155Dy.n(this.f545a, i80.f545a) && AbstractC0155Dy.n(this.b, i80.b) && C1351hy.a(this.c, i80.c) && this.d == i80.d && this.e == i80.e && AbstractC0155Dy.n(this.f, i80.f);
    }

    public final int f(int i) {
        int iQ;
        C1536kI c1536kI = this.b;
        int length = ((Y7) c1536kI.f2064a.b).f1428a.length();
        ArrayList arrayList = c1536kI.h;
        if (i >= length) {
            iQ = AbstractC0394Ne.k0(arrayList);
        } else {
            iQ = i < 0 ? 0 : AbstractC1194fx.q(i, arrayList);
        }
        VO vo = (VO) arrayList.get(iQ);
        return vo.f1280a.d.d.getLineForOffset(vo.a(i)) + vo.d;
    }

    public final int g(float f) {
        int iK0;
        C1536kI c1536kI = this.b;
        ArrayList arrayList = c1536kI.h;
        if (f <= CrownDrawing.CENTER_Y_DP) {
            iK0 = 0;
        } else {
            iK0 = f >= c1536kI.e ? AbstractC0394Ne.k0(arrayList) : AbstractC1194fx.s(arrayList, f);
        }
        VO vo = (VO) arrayList.get(iK0);
        int i = vo.c - vo.b;
        int i2 = vo.d;
        if (i == 0) {
            return i2;
        }
        float f2 = f - vo.f;
        F80 f80 = vo.f1280a.d;
        return i2 + f80.d.getLineForVertical(((int) f2) - f80.f);
    }

    public final float h(int i) {
        C1536kI c1536kI = this.b;
        c1536kI.e(i);
        ArrayList arrayList = c1536kI.h;
        VO vo = (VO) arrayList.get(AbstractC1194fx.r(arrayList, i));
        C0820b6 c0820b6 = vo.f1280a;
        int i2 = i - vo.d;
        F80 f80 = c0820b6.d;
        return f80.d.getLineLeft(i2) + (i2 == f80.e + (-1) ? f80.h : CrownDrawing.CENTER_Y_DP);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC0329Kq.a(this.e, AbstractC0329Kq.a(this.d, LM.b((this.b.hashCode() + (this.f545a.hashCode() * 31)) * 31, 31, this.c), 31), 31);
    }

    public final float i(int i) {
        C1536kI c1536kI = this.b;
        c1536kI.e(i);
        ArrayList arrayList = c1536kI.h;
        VO vo = (VO) arrayList.get(AbstractC1194fx.r(arrayList, i));
        C0820b6 c0820b6 = vo.f1280a;
        int i2 = i - vo.d;
        F80 f80 = c0820b6.d;
        return f80.d.getLineRight(i2) + (i2 == f80.e + (-1) ? f80.i : CrownDrawing.CENTER_Y_DP);
    }

    public final int j(int i) {
        C1536kI c1536kI = this.b;
        c1536kI.e(i);
        ArrayList arrayList = c1536kI.h;
        VO vo = (VO) arrayList.get(AbstractC1194fx.r(arrayList, i));
        C0820b6 c0820b6 = vo.f1280a;
        return c0820b6.d.d.getLineStart(i - vo.d) + vo.b;
    }

    public final float k(int i) {
        C1536kI c1536kI = this.b;
        c1536kI.e(i);
        ArrayList arrayList = c1536kI.h;
        VO vo = (VO) arrayList.get(AbstractC1194fx.r(arrayList, i));
        C0820b6 c0820b6 = vo.f1280a;
        return c0820b6.d.f(i - vo.d) + vo.f;
    }

    public final int l(long j) {
        int iK0;
        C1536kI c1536kI = this.b;
        c1536kI.getClass();
        float fE = C0761aM.e(j);
        ArrayList arrayList = c1536kI.h;
        if (fE <= CrownDrawing.CENTER_Y_DP) {
            iK0 = 0;
        } else {
            iK0 = C0761aM.e(j) >= c1536kI.e ? AbstractC0394Ne.k0(arrayList) : AbstractC1194fx.s(arrayList, C0761aM.e(j));
        }
        VO vo = (VO) arrayList.get(iK0);
        int i = vo.c;
        int i2 = vo.b;
        if (i - i2 == 0) {
            return i2;
        }
        long jF = AbstractC0569Tx.f(C0761aM.d(j), C0761aM.e(j) - vo.f);
        C0820b6 c0820b6 = vo.f1280a;
        c0820b6.getClass();
        int iE = (int) C0761aM.e(jF);
        F80 f80 = c0820b6.d;
        int i3 = iE - f80.f;
        Layout layout = f80.d;
        int lineForVertical = layout.getLineForVertical(i3);
        return i2 + layout.getOffsetForHorizontal(lineForVertical, (f80.b(lineForVertical) * (-1)) + C0761aM.d(jF));
    }

    public final EnumC2407vW m(int i) {
        C1536kI c1536kI = this.b;
        c1536kI.d(i);
        int length = ((Y7) c1536kI.f2064a.b).f1428a.length();
        ArrayList arrayList = c1536kI.h;
        VO vo = (VO) arrayList.get(i == length ? AbstractC0394Ne.k0(arrayList) : AbstractC1194fx.q(i, arrayList));
        C0820b6 c0820b6 = vo.f1280a;
        int iA = vo.a(i);
        F80 f80 = c0820b6.d;
        return f80.d.getParagraphDirection(f80.d.getLineForOffset(iA)) == 1 ? EnumC2407vW.f2674a : EnumC2407vW.b;
    }

    public final long n(int i) {
        int iPreceding;
        int iPreceding2;
        int iFollowing;
        int iFollowing2;
        C1536kI c1536kI = this.b;
        c1536kI.d(i);
        int length = ((Y7) c1536kI.f2064a.b).f1428a.length();
        ArrayList arrayList = c1536kI.h;
        VO vo = (VO) arrayList.get(i == length ? AbstractC0394Ne.k0(arrayList) : AbstractC1194fx.q(i, arrayList));
        C0820b6 c0820b6 = vo.f1280a;
        int iA = vo.a(i);
        C2244tP c2244tP = ((jf0) c0820b6.g.getValue()).f2025a;
        c2244tP.a(iA);
        BreakIterator breakIterator = (BreakIterator) c2244tP.e;
        if (c2244tP.f(breakIterator.preceding(iA))) {
            c2244tP.a(iA);
            iPreceding = iA;
            while (iPreceding != -1 && (!c2244tP.f(iPreceding) || c2244tP.d(iPreceding))) {
                c2244tP.a(iPreceding);
                iPreceding = breakIterator.preceding(iPreceding);
            }
        } else {
            c2244tP.a(iA);
            if (c2244tP.e(iA)) {
                iPreceding2 = (!breakIterator.isBoundary(iA) || c2244tP.c(iA)) ? breakIterator.preceding(iA) : iA;
            } else if (c2244tP.c(iA)) {
                iPreceding2 = breakIterator.preceding(iA);
            } else {
                iPreceding = -1;
            }
            iPreceding = iPreceding2;
        }
        if (iPreceding == -1) {
            iPreceding = iA;
        }
        C2244tP c2244tP2 = ((jf0) c0820b6.g.getValue()).f2025a;
        c2244tP2.a(iA);
        BreakIterator breakIterator2 = (BreakIterator) c2244tP2.e;
        if (c2244tP2.d(breakIterator2.following(iA))) {
            c2244tP2.a(iA);
            iFollowing = iA;
            while (iFollowing != -1 && (c2244tP2.f(iFollowing) || !c2244tP2.d(iFollowing))) {
                c2244tP2.a(iFollowing);
                iFollowing = breakIterator2.following(iFollowing);
            }
        } else {
            c2244tP2.a(iA);
            if (c2244tP2.c(iA)) {
                iFollowing2 = (!breakIterator2.isBoundary(iA) || c2244tP2.e(iA)) ? breakIterator2.following(iA) : iA;
            } else if (c2244tP2.e(iA)) {
                iFollowing2 = breakIterator2.following(iA);
            } else {
                iFollowing = -1;
            }
            iFollowing = iFollowing2;
        }
        if (iFollowing != -1) {
            iA = iFollowing;
        }
        long j = AbstractC0569Tx.j(iPreceding, iA);
        int i2 = N80.c;
        int i3 = vo.b;
        return AbstractC0569Tx.j(((int) (j >> 32)) + i3, ((int) (j & 4294967295L)) + i3);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f545a + ", multiParagraph=" + this.b + ", size=" + ((Object) C1351hy.b(this.c)) + ", firstBaseline=" + this.d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f + ')';
    }
}
