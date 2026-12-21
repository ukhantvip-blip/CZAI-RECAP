package a;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: renamed from: a.g6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1210g6 implements InterfaceC2400vP {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f1850a;
    public RectF b;
    public float[] c;
    public Matrix d;

    public C1210g6(Path path) {
        this.f1850a = path;
    }

    public final void a(C1470jU c1470jU) {
        float f = c1470jU.f2011a;
        if (!(!Float.isNaN(f))) {
            throw new IllegalStateException("Rect.left is NaN".toString());
        }
        float f2 = c1470jU.b;
        if (!(!Float.isNaN(f2))) {
            throw new IllegalStateException("Rect.top is NaN".toString());
        }
        float f3 = c1470jU.c;
        if (!(!Float.isNaN(f3))) {
            throw new IllegalStateException("Rect.right is NaN".toString());
        }
        float f4 = c1470jU.d;
        if (!(!Float.isNaN(f4))) {
            throw new IllegalStateException("Rect.bottom is NaN".toString());
        }
        if (this.b == null) {
            this.b = new RectF();
        }
        RectF rectF = this.b;
        AbstractC0155Dy.r(rectF);
        rectF.set(f, f2, f3, f4);
        RectF rectF2 = this.b;
        AbstractC0155Dy.r(rectF2);
        this.f1850a.addRect(rectF2, Path.Direction.CCW);
    }

    public final void b(C2408vX c2408vX) {
        if (this.b == null) {
            this.b = new RectF();
        }
        RectF rectF = this.b;
        AbstractC0155Dy.r(rectF);
        rectF.set(c2408vX.f2675a, c2408vX.b, c2408vX.c, c2408vX.d);
        if (this.c == null) {
            this.c = new float[8];
        }
        float[] fArr = this.c;
        AbstractC0155Dy.r(fArr);
        long j = c2408vX.e;
        fArr[0] = AbstractC0269Ii.b(j);
        fArr[1] = AbstractC0269Ii.c(j);
        long j2 = c2408vX.f;
        fArr[2] = AbstractC0269Ii.b(j2);
        fArr[3] = AbstractC0269Ii.c(j2);
        long j3 = c2408vX.g;
        fArr[4] = AbstractC0269Ii.b(j3);
        fArr[5] = AbstractC0269Ii.c(j3);
        long j4 = c2408vX.h;
        fArr[6] = AbstractC0269Ii.b(j4);
        fArr[7] = AbstractC0269Ii.c(j4);
        RectF rectF2 = this.b;
        AbstractC0155Dy.r(rectF2);
        float[] fArr2 = this.c;
        AbstractC0155Dy.r(fArr2);
        this.f1850a.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }

    public final void c() {
        this.f1850a.close();
    }

    public final void d(float f, float f2, float f3, float f4, float f5, float f6) {
        this.f1850a.cubicTo(f, f2, f3, f4, f5, f6);
    }

    public final void e(float f, float f2) {
        this.f1850a.lineTo(f, f2);
    }

    public final void f(float f, float f2) {
        this.f1850a.moveTo(f, f2);
    }

    public final boolean g(InterfaceC2400vP interfaceC2400vP, InterfaceC2400vP interfaceC2400vP2, int i) {
        Path.Op op;
        if (i == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i == 1) {
            op = Path.Op.INTERSECT;
        } else if (i == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(interfaceC2400vP instanceof C1210g6)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        C1210g6 c1210g6 = (C1210g6) interfaceC2400vP;
        if (interfaceC2400vP2 instanceof C1210g6) {
            return this.f1850a.op(c1210g6.f1850a, ((C1210g6) interfaceC2400vP2).f1850a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void h(float f, float f2, float f3, float f4) {
        this.f1850a.quadTo(f, f2, f3, f4);
    }

    public final void i() {
        this.f1850a.reset();
    }

    public final void j(int i) {
        this.f1850a.setFillType(i == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }
}
