package a;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;

/* JADX INFO: renamed from: a.q40, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1985q40 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2372a = new ArrayList();
    public int b = Integer.MIN_VALUE;
    public int c = Integer.MIN_VALUE;
    public int d = 0;
    public final int e;
    public final /* synthetic */ StaggeredGridLayoutManager f;

    public C1985q40(StaggeredGridLayoutManager staggeredGridLayoutManager, int i) {
        this.f = staggeredGridLayoutManager;
        this.e = i;
    }

    public final void a() {
        ArrayList arrayList = this.f2372a;
        View view = (View) arrayList.get(arrayList.size() - 1);
        C1751n40 c1751n40 = (C1751n40) view.getLayoutParams();
        this.c = this.f.q.b(view);
        c1751n40.getClass();
    }

    public final void b() {
        this.f2372a.clear();
        this.b = Integer.MIN_VALUE;
        this.c = Integer.MIN_VALUE;
        this.d = 0;
    }

    public final int c() {
        boolean z = this.f.v;
        ArrayList arrayList = this.f2372a;
        return z ? e(arrayList.size() - 1, -1) : e(0, arrayList.size());
    }

    public final int d() {
        boolean z = this.f.v;
        ArrayList arrayList = this.f2372a;
        return z ? e(0, arrayList.size()) : e(arrayList.size() - 1, -1);
    }

    public final int e(int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f;
        int iK = staggeredGridLayoutManager.q.k();
        int iG = staggeredGridLayoutManager.q.g();
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View view = (View) this.f2372a.get(i);
            int iE = staggeredGridLayoutManager.q.e(view);
            int iB = staggeredGridLayoutManager.q.b(view);
            boolean z = iE <= iG;
            boolean z2 = iB >= iK;
            if (z && z2 && (iE < iK || iB > iG)) {
                return androidx.recyclerview.widget.e.C(view);
            }
            i += i3;
        }
        return -1;
    }

    public final int f(int i) {
        int i2 = this.c;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (this.f2372a.size() == 0) {
            return i;
        }
        a();
        return this.c;
    }

    public final View g(int i, int i2) {
        ArrayList arrayList = this.f2372a;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f;
        View view = null;
        if (i2 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.v && androidx.recyclerview.widget.e.C(view2) >= i) || ((!staggeredGridLayoutManager.v && androidx.recyclerview.widget.e.C(view2) <= i) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
        } else {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                View view3 = (View) arrayList.get(i3);
                if ((staggeredGridLayoutManager.v && androidx.recyclerview.widget.e.C(view3) <= i) || ((!staggeredGridLayoutManager.v && androidx.recyclerview.widget.e.C(view3) >= i) || !view3.hasFocusable())) {
                    break;
                }
                i3++;
                view = view3;
            }
        }
        return view;
    }

    public final int h(int i) {
        int i2 = this.b;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (this.f2372a.size() == 0) {
            return i;
        }
        View view = (View) this.f2372a.get(0);
        C1751n40 c1751n40 = (C1751n40) view.getLayoutParams();
        this.b = this.f.q.e(view);
        c1751n40.getClass();
        return this.b;
    }
}
