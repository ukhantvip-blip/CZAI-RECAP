package a;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: a.sU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2171sU {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2500a;
    public final /* synthetic */ androidx.recyclerview.widget.e b;

    public /* synthetic */ C2171sU(androidx.recyclerview.widget.e eVar, int i) {
        this.f2500a = i;
        this.b = eVar;
    }

    public final View a(int i) {
        switch (this.f2500a) {
            case 0:
                break;
        }
        return this.b.t(i);
    }

    public final int b(View view) {
        switch (this.f2500a) {
            case 0:
                C2327uU c2327uU = (C2327uU) view.getLayoutParams();
                this.b.getClass();
                return view.getRight() + ((C2327uU) view.getLayoutParams()).b.right + ((ViewGroup.MarginLayoutParams) c2327uU).rightMargin;
            default:
                C2327uU c2327uU2 = (C2327uU) view.getLayoutParams();
                this.b.getClass();
                return view.getBottom() + ((C2327uU) view.getLayoutParams()).b.bottom + ((ViewGroup.MarginLayoutParams) c2327uU2).bottomMargin;
        }
    }

    public final int c(View view) {
        switch (this.f2500a) {
            case 0:
                C2327uU c2327uU = (C2327uU) view.getLayoutParams();
                this.b.getClass();
                return (view.getLeft() - ((C2327uU) view.getLayoutParams()).b.left) - ((ViewGroup.MarginLayoutParams) c2327uU).leftMargin;
            default:
                C2327uU c2327uU2 = (C2327uU) view.getLayoutParams();
                this.b.getClass();
                return (view.getTop() - ((C2327uU) view.getLayoutParams()).b.top) - ((ViewGroup.MarginLayoutParams) c2327uU2).topMargin;
        }
    }

    public final int d() {
        switch (this.f2500a) {
            case 0:
                androidx.recyclerview.widget.e eVar = this.b;
                return eVar.m - eVar.A();
            default:
                androidx.recyclerview.widget.e eVar2 = this.b;
                return eVar2.n - eVar2.y();
        }
    }

    public final int e() {
        switch (this.f2500a) {
            case 0:
                return this.b.z();
            default:
                return this.b.B();
        }
    }
}
