package a;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Z5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1478a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;

    public Z5(MB mb) {
        this.b = mb;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C2119rp(0, 0));
        this.c = arrayList;
        this.d = new ArrayList();
        this.e = C1186fp.f1835a;
    }

    public C2110rg a(int i) {
        List list;
        ((MB) this.b).getClass();
        int i2 = this.f1478a;
        int i3 = i * i2;
        int iE = e() - i3;
        if (i2 > iE) {
            i2 = iE;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (i2 == ((List) this.e).size()) {
            list = (List) this.e;
        } else {
            ArrayList arrayList = new ArrayList(i2);
            for (int i4 = 0; i4 < i2; i4++) {
                arrayList.add(new C0410Nu(1));
            }
            this.e = arrayList;
            list = arrayList;
        }
        return new C2110rg(i3, list);
    }

    public int b(int i) {
        if (e() <= 0) {
            return 0;
        }
        if (i >= e()) {
            throw new IllegalArgumentException("ItemIndex > total count".toString());
        }
        ((MB) this.b).getClass();
        return i / this.f1478a;
    }

    public int c() {
        Paint.Cap strokeCap = ((Paint) this.b).getStrokeCap();
        int i = strokeCap == null ? -1 : AbstractC0741a6.f1534a[strokeCap.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    public int d() {
        Paint.Join strokeJoin = ((Paint) this.b).getStrokeJoin();
        int i = strokeJoin == null ? -1 : AbstractC0741a6.b[strokeJoin.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 2;
    }

    public int e() {
        return ((MB) this.b).i.f2512a;
    }

    public void f(float f) {
        ((Paint) this.b).setAlpha((int) Math.rint(f * 255.0f));
    }

    public void g(int i) {
        if (AbstractC0129Cy.v(this.f1478a, i)) {
            return;
        }
        this.f1478a = i;
        int i2 = Build.VERSION.SDK_INT;
        Paint paint = (Paint) this.b;
        if (i2 >= 29) {
            rf0.f2458a.a(paint, i);
        } else {
            paint.setXfermode(new PorterDuffXfermode(AbstractC0129Cy.V(i)));
        }
    }

    public void h(long j) {
        ((Paint) this.b).setColor(AbstractC2504wk.M(j));
    }

    public void i(AbstractC0628We abstractC0628We) {
        this.d = abstractC0628We;
        ((Paint) this.b).setColorFilter(abstractC0628We != null ? abstractC0628We.f1347a : null);
    }

    public void j(int i) {
        ((Paint) this.b).setFilterBitmap(!AbstractC0155Dy.F(i, 0));
    }

    public void k(C1288h6 c1288h6) {
        ((Paint) this.b).setPathEffect(c1288h6 != null ? c1288h6.f1889a : null);
        this.e = c1288h6;
    }

    public void l(Shader shader) {
        this.c = shader;
        ((Paint) this.b).setShader(shader);
    }

    public void m(int i) {
        Paint.Cap cap;
        if (AbstractC2127rx.B(i, 2)) {
            cap = Paint.Cap.SQUARE;
        } else if (AbstractC2127rx.B(i, 1)) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = AbstractC2127rx.B(i, 0) ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        ((Paint) this.b).setStrokeCap(cap);
    }

    public void n(int i) {
        Paint.Join join;
        if (AbstractC2205sx.J(i, 0)) {
            join = Paint.Join.MITER;
        } else if (AbstractC2205sx.J(i, 2)) {
            join = Paint.Join.BEVEL;
        } else {
            join = AbstractC2205sx.J(i, 1) ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        ((Paint) this.b).setStrokeJoin(join);
    }

    public void o(float f) {
        ((Paint) this.b).setStrokeWidth(f);
    }

    public void p(int i) {
        ((Paint) this.b).setStyle(i == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public int q(int i) {
        C1376iC c1376iC = C1376iC.f1950a;
        C2674yy c2674yyH = ((MB) this.b).i.h(i);
        return (int) ((C0410Nu) ((LB) c2674yyH.c).b.invoke(c1376iC, Integer.valueOf(i - c2674yyH.f2867a))).f843a;
    }

    public Z5(Paint paint) {
        this.b = paint;
        this.f1478a = 3;
    }
}
