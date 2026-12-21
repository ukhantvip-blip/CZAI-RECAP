package a;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import com.recapai.app.ui.theme.CrownDrawing;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: a.wl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2505wl extends androidx.recyclerview.widget.d {
    public static TimeInterpolator s;
    public boolean g;
    public ArrayList h;
    public ArrayList i;
    public ArrayList j;
    public ArrayList k;
    public ArrayList l;
    public ArrayList m;
    public ArrayList n;
    public ArrayList o;
    public ArrayList p;
    public ArrayList q;
    public ArrayList r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((androidx.recyclerview.widget.g) arrayList.get(size)).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.d
    public final boolean a(androidx.recyclerview.widget.g gVar, androidx.recyclerview.widget.g gVar2, C0355Lq c0355Lq, C0355Lq c0355Lq2) {
        int i;
        int i2;
        int i3 = c0355Lq.f734a;
        int i4 = c0355Lq.b;
        if (gVar2.shouldIgnore()) {
            int i5 = c0355Lq.f734a;
            i2 = c0355Lq.b;
            i = i5;
        } else {
            i = c0355Lq2.f734a;
            i2 = c0355Lq2.b;
        }
        if (gVar == gVar2) {
            return g(gVar, i3, i4, i, i2);
        }
        float translationX = gVar.itemView.getTranslationX();
        float translationY = gVar.itemView.getTranslationY();
        float alpha = gVar.itemView.getAlpha();
        l(gVar);
        gVar.itemView.setTranslationX(translationX);
        gVar.itemView.setTranslationY(translationY);
        gVar.itemView.setAlpha(alpha);
        l(gVar2);
        gVar2.itemView.setTranslationX(-((int) ((i - i3) - translationX)));
        gVar2.itemView.setTranslationY(-((int) ((i2 - i4) - translationY)));
        gVar2.itemView.setAlpha(CrownDrawing.CENTER_Y_DP);
        ArrayList arrayList = this.k;
        C2349ul c2349ul = new C2349ul();
        c2349ul.f2628a = gVar;
        c2349ul.b = gVar2;
        c2349ul.c = i3;
        c2349ul.d = i4;
        c2349ul.e = i;
        c2349ul.f = i2;
        arrayList.add(c2349ul);
        return true;
    }

    @Override // androidx.recyclerview.widget.d
    public final void d(androidx.recyclerview.widget.g gVar) {
        View view = gVar.itemView;
        view.animate().cancel();
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((C2427vl) arrayList.get(size)).f2690a == gVar) {
                view.setTranslationY(CrownDrawing.CENTER_Y_DP);
                view.setTranslationX(CrownDrawing.CENTER_Y_DP);
                c(gVar);
                arrayList.remove(size);
            }
        }
        j(this.k, gVar);
        if (this.h.remove(gVar)) {
            view.setAlpha(1.0f);
            c(gVar);
        }
        if (this.i.remove(gVar)) {
            view.setAlpha(1.0f);
            c(gVar);
        }
        ArrayList arrayList2 = this.n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            j(arrayList3, gVar);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            for (int size4 = arrayList5.size() - 1; size4 >= 0; size4--) {
                if (((C2427vl) arrayList5.get(size4)).f2690a == gVar) {
                    view.setTranslationY(CrownDrawing.CENTER_Y_DP);
                    view.setTranslationX(CrownDrawing.CENTER_Y_DP);
                    c(gVar);
                    arrayList5.remove(size4);
                    if (!arrayList5.isEmpty()) {
                        break;
                    }
                    arrayList4.remove(size3);
                    break;
                }
            }
        }
        ArrayList arrayList6 = this.l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(gVar)) {
                view.setAlpha(1.0f);
                c(gVar);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.q.remove(gVar);
        this.o.remove(gVar);
        this.r.remove(gVar);
        this.p.remove(gVar);
        i();
    }

    @Override // androidx.recyclerview.widget.d
    public final void e() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C2427vl c2427vl = (C2427vl) arrayList.get(size);
            View view = c2427vl.f2690a.itemView;
            view.setTranslationY(CrownDrawing.CENTER_Y_DP);
            view.setTranslationX(CrownDrawing.CENTER_Y_DP);
            c(c2427vl.f2690a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c((androidx.recyclerview.widget.g) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            androidx.recyclerview.widget.g gVar = (androidx.recyclerview.widget.g) arrayList3.get(size3);
            gVar.itemView.setAlpha(1.0f);
            c(gVar);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            C2349ul c2349ul = (C2349ul) arrayList4.get(size4);
            androidx.recyclerview.widget.g gVar2 = c2349ul.f2628a;
            if (gVar2 != null) {
                k(c2349ul, gVar2);
            }
            androidx.recyclerview.widget.g gVar3 = c2349ul.b;
            if (gVar3 != null) {
                k(c2349ul, gVar3);
            }
        }
        arrayList4.clear();
        if (f()) {
            ArrayList arrayList5 = this.m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    C2427vl c2427vl2 = (C2427vl) arrayList6.get(size6);
                    View view2 = c2427vl2.f2690a.itemView;
                    view2.setTranslationY(CrownDrawing.CENTER_Y_DP);
                    view2.setTranslationX(CrownDrawing.CENTER_Y_DP);
                    c(c2427vl2.f2690a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    androidx.recyclerview.widget.g gVar4 = (androidx.recyclerview.widget.g) arrayList8.get(size8);
                    gVar4.itemView.setAlpha(1.0f);
                    c(gVar4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    C2349ul c2349ul2 = (C2349ul) arrayList10.get(size10);
                    androidx.recyclerview.widget.g gVar5 = c2349ul2.f2628a;
                    if (gVar5 != null) {
                        k(c2349ul2, gVar5);
                    }
                    androidx.recyclerview.widget.g gVar6 = c2349ul2.b;
                    if (gVar6 != null) {
                        k(c2349ul2, gVar6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            h(this.q);
            h(this.p);
            h(this.o);
            h(this.r);
            ArrayList arrayList11 = this.b;
            if (arrayList11.size() > 0) {
                J7.y(arrayList11.get(0));
                throw null;
            }
            arrayList11.clear();
        }
    }

    @Override // androidx.recyclerview.widget.d
    public final boolean f() {
        return (this.i.isEmpty() && this.k.isEmpty() && this.j.isEmpty() && this.h.isEmpty() && this.p.isEmpty() && this.q.isEmpty() && this.o.isEmpty() && this.r.isEmpty() && this.m.isEmpty() && this.l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    public final boolean g(androidx.recyclerview.widget.g gVar, int i, int i2, int i3, int i4) {
        View view = gVar.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) gVar.itemView.getTranslationY());
        l(gVar);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            c(gVar);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        ArrayList arrayList = this.j;
        C2427vl c2427vl = new C2427vl();
        c2427vl.f2690a = gVar;
        c2427vl.b = translationX;
        c2427vl.c = translationY;
        c2427vl.d = i3;
        c2427vl.e = i4;
        arrayList.add(c2427vl);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            J7.y(arrayList.get(0));
            throw null;
        }
    }

    public final void j(List list, androidx.recyclerview.widget.g gVar) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C2349ul c2349ul = (C2349ul) list.get(size);
            if (k(c2349ul, gVar) && c2349ul.f2628a == null && c2349ul.b == null) {
                list.remove(c2349ul);
            }
        }
    }

    public final boolean k(C2349ul c2349ul, androidx.recyclerview.widget.g gVar) {
        if (c2349ul.b == gVar) {
            c2349ul.b = null;
        } else {
            if (c2349ul.f2628a != gVar) {
                return false;
            }
            c2349ul.f2628a = null;
        }
        gVar.itemView.setAlpha(1.0f);
        gVar.itemView.setTranslationX(CrownDrawing.CENTER_Y_DP);
        gVar.itemView.setTranslationY(CrownDrawing.CENTER_Y_DP);
        c(gVar);
        return true;
    }

    public final void l(androidx.recyclerview.widget.g gVar) {
        if (s == null) {
            s = new ValueAnimator().getInterpolator();
        }
        gVar.itemView.animate().setInterpolator(s);
        d(gVar);
    }
}
