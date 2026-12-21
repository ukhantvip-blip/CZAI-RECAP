package a;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: a.uN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2320uN extends AbstractC0353Lo {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2320uN(androidx.recyclerview.widget.e eVar, int i) {
        super(eVar);
        this.d = i;
    }

    @Override // a.AbstractC0353Lo
    public final int b(View view) {
        switch (this.d) {
            case 0:
                C2327uU c2327uU = (C2327uU) view.getLayoutParams();
                ((androidx.recyclerview.widget.e) this.b).getClass();
                return view.getRight() + ((C2327uU) view.getLayoutParams()).b.right + ((ViewGroup.MarginLayoutParams) c2327uU).rightMargin;
            default:
                C2327uU c2327uU2 = (C2327uU) view.getLayoutParams();
                ((androidx.recyclerview.widget.e) this.b).getClass();
                return view.getBottom() + ((C2327uU) view.getLayoutParams()).b.bottom + ((ViewGroup.MarginLayoutParams) c2327uU2).bottomMargin;
        }
    }

    @Override // a.AbstractC0353Lo
    public final int c(View view) {
        switch (this.d) {
            case 0:
                C2327uU c2327uU = (C2327uU) view.getLayoutParams();
                ((androidx.recyclerview.widget.e) this.b).getClass();
                Rect rect = ((C2327uU) view.getLayoutParams()).b;
                return view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c2327uU).leftMargin + ((ViewGroup.MarginLayoutParams) c2327uU).rightMargin;
            default:
                C2327uU c2327uU2 = (C2327uU) view.getLayoutParams();
                ((androidx.recyclerview.widget.e) this.b).getClass();
                Rect rect2 = ((C2327uU) view.getLayoutParams()).b;
                return view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) c2327uU2).topMargin + ((ViewGroup.MarginLayoutParams) c2327uU2).bottomMargin;
        }
    }

    @Override // a.AbstractC0353Lo
    public final int d(View view) {
        switch (this.d) {
            case 0:
                C2327uU c2327uU = (C2327uU) view.getLayoutParams();
                ((androidx.recyclerview.widget.e) this.b).getClass();
                Rect rect = ((C2327uU) view.getLayoutParams()).b;
                return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c2327uU).topMargin + ((ViewGroup.MarginLayoutParams) c2327uU).bottomMargin;
            default:
                C2327uU c2327uU2 = (C2327uU) view.getLayoutParams();
                ((androidx.recyclerview.widget.e) this.b).getClass();
                Rect rect2 = ((C2327uU) view.getLayoutParams()).b;
                return view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) c2327uU2).leftMargin + ((ViewGroup.MarginLayoutParams) c2327uU2).rightMargin;
        }
    }

    @Override // a.AbstractC0353Lo
    public final int e(View view) {
        switch (this.d) {
            case 0:
                C2327uU c2327uU = (C2327uU) view.getLayoutParams();
                ((androidx.recyclerview.widget.e) this.b).getClass();
                return (view.getLeft() - ((C2327uU) view.getLayoutParams()).b.left) - ((ViewGroup.MarginLayoutParams) c2327uU).leftMargin;
            default:
                C2327uU c2327uU2 = (C2327uU) view.getLayoutParams();
                ((androidx.recyclerview.widget.e) this.b).getClass();
                return (view.getTop() - ((C2327uU) view.getLayoutParams()).b.top) - ((ViewGroup.MarginLayoutParams) c2327uU2).topMargin;
        }
    }

    @Override // a.AbstractC0353Lo
    public final int f() {
        switch (this.d) {
            case 0:
                return ((androidx.recyclerview.widget.e) this.b).m;
            default:
                return ((androidx.recyclerview.widget.e) this.b).n;
        }
    }

    @Override // a.AbstractC0353Lo
    public final int g() {
        switch (this.d) {
            case 0:
                androidx.recyclerview.widget.e eVar = (androidx.recyclerview.widget.e) this.b;
                return eVar.m - eVar.A();
            default:
                androidx.recyclerview.widget.e eVar2 = (androidx.recyclerview.widget.e) this.b;
                return eVar2.n - eVar2.y();
        }
    }

    @Override // a.AbstractC0353Lo
    public final int h() {
        switch (this.d) {
            case 0:
                return ((androidx.recyclerview.widget.e) this.b).A();
            default:
                return ((androidx.recyclerview.widget.e) this.b).y();
        }
    }

    @Override // a.AbstractC0353Lo
    public final int i() {
        switch (this.d) {
            case 0:
                return ((androidx.recyclerview.widget.e) this.b).k;
            default:
                return ((androidx.recyclerview.widget.e) this.b).l;
        }
    }

    @Override // a.AbstractC0353Lo
    public final int j() {
        switch (this.d) {
            case 0:
                return ((androidx.recyclerview.widget.e) this.b).l;
            default:
                return ((androidx.recyclerview.widget.e) this.b).k;
        }
    }

    @Override // a.AbstractC0353Lo
    public final int k() {
        switch (this.d) {
            case 0:
                return ((androidx.recyclerview.widget.e) this.b).z();
            default:
                return ((androidx.recyclerview.widget.e) this.b).B();
        }
    }

    @Override // a.AbstractC0353Lo
    public final int l() {
        switch (this.d) {
            case 0:
                androidx.recyclerview.widget.e eVar = (androidx.recyclerview.widget.e) this.b;
                return (eVar.m - eVar.z()) - eVar.A();
            default:
                androidx.recyclerview.widget.e eVar2 = (androidx.recyclerview.widget.e) this.b;
                return (eVar2.n - eVar2.B()) - eVar2.y();
        }
    }

    @Override // a.AbstractC0353Lo
    public final int n(View view) {
        switch (this.d) {
            case 0:
                androidx.recyclerview.widget.e eVar = (androidx.recyclerview.widget.e) this.b;
                Rect rect = (Rect) this.c;
                eVar.F(view, rect);
                return rect.right;
            default:
                androidx.recyclerview.widget.e eVar2 = (androidx.recyclerview.widget.e) this.b;
                Rect rect2 = (Rect) this.c;
                eVar2.F(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // a.AbstractC0353Lo
    public final int o(View view) {
        switch (this.d) {
            case 0:
                androidx.recyclerview.widget.e eVar = (androidx.recyclerview.widget.e) this.b;
                Rect rect = (Rect) this.c;
                eVar.F(view, rect);
                return rect.left;
            default:
                androidx.recyclerview.widget.e eVar2 = (androidx.recyclerview.widget.e) this.b;
                Rect rect2 = (Rect) this.c;
                eVar2.F(view, rect2);
                return rect2.top;
        }
    }

    @Override // a.AbstractC0353Lo
    public final void p(int i) {
        switch (this.d) {
            case 0:
                ((androidx.recyclerview.widget.e) this.b).J(i);
                break;
            default:
                ((androidx.recyclerview.widget.e) this.b).K(i);
                break;
        }
    }
}
