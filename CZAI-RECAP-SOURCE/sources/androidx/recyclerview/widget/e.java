package androidx.recyclerview.widget;

import a.AbstractC1173fd0;
import a.AbstractC2716zT;
import a.C0239He;
import a.C0679Yd;
import a.C0888c1;
import a.C1516k4;
import a.C1704mU;
import a.C2029qd0;
import a.C2171sU;
import a.C2249tU;
import a.C2327uU;
import a.CU;
import a.G10;
import a.G8;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public G8 f3046a;
    public RecyclerView b;
    public final C1516k4 c;
    public final C1516k4 d;
    public boolean e;
    public boolean f;
    public final boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;

    public e() {
        C2171sU c2171sU = new C2171sU(this, 0);
        C2171sU c2171sU2 = new C2171sU(this, 1);
        this.c = new C1516k4(c2171sU);
        this.d = new C1516k4(c2171sU2);
        this.e = false;
        this.f = false;
        this.g = true;
        this.h = true;
    }

    public static int C(View view) {
        return ((C2327uU) view.getLayoutParams()).f2614a.getLayoutPosition();
    }

    public static C2249tU D(Context context, AttributeSet attributeSet, int i, int i2) {
        C2249tU c2249tU = new C2249tU();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2716zT.f2896a, i, i2);
        c2249tU.f2559a = typedArrayObtainStyledAttributes.getInt(0, 1);
        c2249tU.b = typedArrayObtainStyledAttributes.getInt(10, 1);
        c2249tU.c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        c2249tU.d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return c2249tU;
    }

    public static boolean H(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    public static void I(View view, int i, int i2, int i3, int i4) {
        C2327uU c2327uU = (C2327uU) view.getLayoutParams();
        Rect rect = c2327uU.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) c2327uU).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) c2327uU).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) c2327uU).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c2327uU).bottomMargin);
    }

    public static int f(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i2, i3) : size;
        }
        return Math.min(size, Math.max(i2, i3));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:5:0x0010  */
    public static int v(int i, int i2, int i3, int i4, boolean z) {
        int iMax = Math.max(0, i - i3);
        if (z) {
            if (i4 >= 0) {
                i2 = 1073741824;
            } else if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                i2 = 0;
                i4 = 0;
            } else {
                i4 = iMax;
            }
        } else if (i4 >= 0) {
            i2 = 1073741824;
        } else if (i4 == -1) {
            i4 = iMax;
        } else if (i4 != -2) {
            i2 = 0;
            i4 = 0;
        } else if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
            i4 = iMax;
            i2 = Integer.MIN_VALUE;
        } else {
            i4 = iMax;
            i2 = 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i4, i2);
    }

    public static void x(View view, Rect rect) {
        int[] iArr = RecyclerView.G0;
        C2327uU c2327uU = (C2327uU) view.getLayoutParams();
        Rect rect2 = c2327uU.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c2327uU).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c2327uU).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c2327uU).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c2327uU).bottomMargin);
    }

    public final int A() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int B() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int E(f fVar, CU cu) {
        return -1;
    }

    public final void F(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((C2327uU) view.getLayoutParams()).b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.b.m;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public abstract boolean G();

    public void J(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int iP = recyclerView.f.p();
            for (int i2 = 0; i2 < iP; i2++) {
                recyclerView.f.o(i2).offsetLeftAndRight(i);
            }
        }
    }

    public void K(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int iP = recyclerView.f.p();
            for (int i2 = 0; i2 < iP; i2++) {
                recyclerView.f.o(i2).offsetTopAndBottom(i);
            }
        }
    }

    public void L() {
    }

    public abstract void M(RecyclerView recyclerView);

    public abstract View N(View view, int i, f fVar, CU cu);

    public void O(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.b;
        f fVar = recyclerView.c;
        CU cu = recyclerView.n0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (!recyclerView.canScrollVertically(1) && !this.b.canScrollVertically(-1) && !this.b.canScrollHorizontally(-1) && !this.b.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        c cVar = this.b.n;
        if (cVar != null) {
            accessibilityEvent.setItemCount(cVar.getItemCount());
        }
    }

    public void P(f fVar, CU cu, C0888c1 c0888c1) {
        boolean zCanScrollVertically = this.b.canScrollVertically(-1);
        AccessibilityNodeInfo accessibilityNodeInfo = c0888c1.f1637a;
        if (zCanScrollVertically || this.b.canScrollHorizontally(-1)) {
            c0888c1.a(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
            c0888c1.a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(E(fVar, cu), w(fVar, cu), false, 0));
    }

    public final void Q(View view, C0888c1 c0888c1) {
        g gVarG = RecyclerView.G(view);
        if (gVarG == null || gVarG.isRemoved()) {
            return;
        }
        G8 g8 = this.f3046a;
        if (((ArrayList) g8.d).contains(gVarG.itemView)) {
            return;
        }
        RecyclerView recyclerView = this.b;
        R(recyclerView.c, recyclerView.n0, view, c0888c1);
    }

    public void R(f fVar, CU cu, View view, C0888c1 c0888c1) {
    }

    public void S(int i, int i2) {
    }

    public void T() {
    }

    public void U(int i, int i2) {
    }

    public void V(int i, int i2) {
    }

    public void W(int i, int i2) {
    }

    public abstract void X(f fVar, CU cu);

    public abstract void Y(CU cu);

    public abstract void Z(Parcelable parcelable);

    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    public final void a(View view, int i, boolean z) {
        int iB;
        g gVarG = RecyclerView.G(view);
        if (z || gVarG.isRemoved()) {
            G10 g10 = (G10) this.b.g.b;
            C2029qd0 c2029qd0A = (C2029qd0) g10.get(gVarG);
            if (c2029qd0A == null) {
                c2029qd0A = C2029qd0.a();
                g10.put(gVarG, c2029qd0A);
            }
            c2029qd0A.f2404a |= 1;
        } else {
            this.b.g.J(gVarG);
        }
        C2327uU c2327uU = (C2327uU) view.getLayoutParams();
        if (gVarG.wasReturnedFromScrap() || gVarG.isScrap()) {
            if (gVarG.isScrap()) {
                gVarG.unScrap();
            } else {
                gVarG.clearReturnedFromScrapFlag();
            }
            this.f3046a.b(view, i, view.getLayoutParams(), false);
        } else if (view.getParent() == this.b) {
            G8 g8 = this.f3046a;
            int iIndexOfChild = ((C1704mU) g8.b).f2183a.indexOfChild(view);
            if (iIndexOfChild == -1) {
                iB = -1;
            } else {
                C0679Yd c0679Yd = (C0679Yd) g8.c;
                if (c0679Yd.d(iIndexOfChild)) {
                    iB = -1;
                } else {
                    iB = iIndexOfChild - c0679Yd.b(iIndexOfChild);
                }
            }
            if (i == -1) {
                i = this.f3046a.p();
            }
            if (iB == -1) {
                throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.w());
            }
            if (iB != i) {
                e eVar = this.b.p;
                View viewT = eVar.t(iB);
                if (viewT == null) {
                    throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iB + eVar.b.toString());
                }
                eVar.t(iB);
                eVar.f3046a.j(iB);
                C2327uU c2327uU2 = (C2327uU) viewT.getLayoutParams();
                g gVarG2 = RecyclerView.G(viewT);
                if (gVarG2.isRemoved()) {
                    G10 g11 = (G10) eVar.b.g.b;
                    C2029qd0 c2029qd0A2 = (C2029qd0) g11.get(gVarG2);
                    if (c2029qd0A2 == null) {
                        c2029qd0A2 = C2029qd0.a();
                        g11.put(gVarG2, c2029qd0A2);
                    }
                    c2029qd0A2.f2404a = 1 | c2029qd0A2.f2404a;
                } else {
                    eVar.b.g.J(gVarG2);
                }
                eVar.f3046a.b(viewT, i, c2327uU2, gVarG2.isRemoved());
            }
        } else {
            this.f3046a.a(view, i, false);
            c2327uU.c = true;
        }
        if (c2327uU.d) {
            gVarG.itemView.invalidate();
            c2327uU.d = false;
        }
    }

    public abstract Parcelable a0();

    public abstract void b(String str);

    public void b0(int i) {
    }

    public abstract boolean c();

    public final void c0(f fVar) {
        for (int iU = u() - 1; iU >= 0; iU--) {
            if (!RecyclerView.G(t(iU)).shouldIgnore()) {
                View viewT = t(iU);
                f0(iU);
                fVar.h(viewT);
            }
        }
    }

    public abstract boolean d();

    public final void d0(f fVar) {
        ArrayList arrayList;
        int size = fVar.f3047a.size();
        int i = size - 1;
        while (true) {
            arrayList = fVar.f3047a;
            if (i < 0) {
                break;
            }
            View view = ((g) arrayList.get(i)).itemView;
            g gVarG = RecyclerView.G(view);
            if (!gVarG.shouldIgnore()) {
                gVarG.setIsRecyclable(false);
                if (gVarG.isTmpDetached()) {
                    this.b.removeDetachedView(view, false);
                }
                d dVar = this.b.T;
                if (dVar != null) {
                    dVar.d(gVarG);
                }
                gVarG.setIsRecyclable(true);
                g gVarG2 = RecyclerView.G(view);
                gVarG2.mScrapContainer = null;
                gVarG2.mInChangeScrap = false;
                gVarG2.clearReturnedFromScrapFlag();
                fVar.i(gVarG2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = fVar.b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public boolean e(C2327uU c2327uU) {
        return c2327uU != null;
    }

    public final void e0(View view, f fVar) {
        G8 g8 = this.f3046a;
        C1704mU c1704mU = (C1704mU) g8.b;
        int iIndexOfChild = c1704mU.f2183a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            if (((C0679Yd) g8.c).f(iIndexOfChild)) {
                g8.H(view);
            }
            c1704mU.c(iIndexOfChild);
        }
        fVar.h(view);
    }

    public final void f0(int i) {
        if (t(i) != null) {
            G8 g8 = this.f3046a;
            int iS = g8.s(i);
            C1704mU c1704mU = (C1704mU) g8.b;
            View childAt = c1704mU.f2183a.getChildAt(iS);
            if (childAt == null) {
                return;
            }
            if (((C0679Yd) g8.c).f(iS)) {
                g8.H(childAt);
            }
            c1704mU.c(iS);
        }
    }

    public abstract void g(int i, int i2, CU cu, C0239He c0239He);

    /* JADX WARN: Code duplicated, block: B:28:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:34:0x00be  */
    public final boolean g0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int iZ = z();
        int iB = B();
        int iA = this.m - A();
        int iY = this.n - y();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i = left - iZ;
        int iMin = Math.min(0, i);
        int i2 = top - iB;
        int iMin2 = Math.min(0, i2);
        int i3 = iWidth - iA;
        int iMax = Math.max(0, i3);
        int iMax2 = Math.max(0, iHeight - iY);
        RecyclerView recyclerView2 = this.b;
        Field field = AbstractC1173fd0.f1824a;
        if (recyclerView2.getLayoutDirection() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i3);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i2, iMax2);
        }
        int[] iArr = {iMax, iMin2};
        int i4 = iArr[0];
        int i5 = iArr[1];
        if (z2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int iZ2 = z();
                int iB2 = B();
                int iA2 = this.m - A();
                int iY2 = this.n - y();
                Rect rect2 = this.b.k;
                x(focusedChild, rect2);
                if (rect2.left - i4 < iA2 && rect2.right - i4 > iZ2 && rect2.top - i5 < iY2 && rect2.bottom - i5 > iB2) {
                    if (i4 == 0) {
                    }
                    if (z) {
                        recyclerView.scrollBy(i4, i5);
                    } else {
                        recyclerView.a0(i4, i5, false);
                    }
                    return true;
                }
            }
        } else if (i4 == 0 || i5 != 0) {
            if (z) {
                recyclerView.scrollBy(i4, i5);
            } else {
                recyclerView.a0(i4, i5, false);
            }
            return true;
        }
        return false;
    }

    public void h(int i, C0239He c0239He) {
    }

    public final void h0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int i(CU cu);

    public abstract int i0(int i, CU cu, f fVar);

    public abstract int j(CU cu);

    public abstract int j0(int i, CU cu, f fVar);

    public abstract int k(CU cu);

    public final void k0(RecyclerView recyclerView) {
        l0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public abstract int l(CU cu);

    public final void l0(int i, int i2) {
        this.m = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.k = mode;
        if (mode == 0 && !RecyclerView.I0) {
            this.m = 0;
        }
        this.n = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.l = mode2;
        if (mode2 != 0 || RecyclerView.I0) {
            return;
        }
        this.n = 0;
    }

    public abstract int m(CU cu);

    public void m0(Rect rect, int i, int i2) {
        int iA = A() + z() + rect.width();
        int iY = y() + B() + rect.height();
        RecyclerView recyclerView = this.b;
        Field field = AbstractC1173fd0.f1824a;
        this.b.setMeasuredDimension(f(i, iA, recyclerView.getMinimumWidth()), f(i2, iY, this.b.getMinimumHeight()));
    }

    public abstract int n(CU cu);

    public final void n0(int i, int i2) {
        int iU = u();
        if (iU == 0) {
            this.b.l(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < iU; i7++) {
            View viewT = t(i7);
            Rect rect = this.b.k;
            x(viewT, rect);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.b.k.set(i6, i4, i3, i5);
        m0(this.b.k, i, i2);
    }

    public final void o(f fVar) {
        for (int iU = u() - 1; iU >= 0; iU--) {
            View viewT = t(iU);
            g gVarG = RecyclerView.G(viewT);
            if (!gVarG.shouldIgnore()) {
                if (!gVarG.isInvalid() || gVarG.isRemoved() || this.b.n.hasStableIds()) {
                    t(iU);
                    this.f3046a.j(iU);
                    fVar.j(viewT);
                    this.b.g.J(gVarG);
                } else {
                    f0(iU);
                    fVar.i(gVarG);
                }
            }
        }
    }

    public final void o0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.b = null;
            this.f3046a = null;
            this.m = 0;
            this.n = 0;
        } else {
            this.b = recyclerView;
            this.f3046a = recyclerView.f;
            this.m = recyclerView.getWidth();
            this.n = recyclerView.getHeight();
        }
        this.k = 1073741824;
        this.l = 1073741824;
    }

    public View p(int i) {
        int iU = u();
        for (int i2 = 0; i2 < iU; i2++) {
            View viewT = t(i2);
            g gVarG = RecyclerView.G(viewT);
            if (gVarG != null && gVarG.getLayoutPosition() == i && !gVarG.shouldIgnore() && (this.b.n0.f || !gVarG.isRemoved())) {
                return viewT;
            }
        }
        return null;
    }

    public final boolean p0(View view, int i, int i2, C2327uU c2327uU) {
        return (!view.isLayoutRequested() && this.g && H(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) c2327uU).width) && H(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) c2327uU).height)) ? false : true;
    }

    public abstract C2327uU q();

    public boolean q0() {
        return false;
    }

    public C2327uU r(Context context, AttributeSet attributeSet) {
        return new C2327uU(context, attributeSet);
    }

    public final boolean r0(View view, int i, int i2, C2327uU c2327uU) {
        return (this.g && H(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) c2327uU).width) && H(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) c2327uU).height)) ? false : true;
    }

    public C2327uU s(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C2327uU) {
            return new C2327uU((C2327uU) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C2327uU((ViewGroup.MarginLayoutParams) layoutParams) : new C2327uU(layoutParams);
    }

    public abstract boolean s0();

    public final View t(int i) {
        G8 g8 = this.f3046a;
        if (g8 != null) {
            return g8.o(i);
        }
        return null;
    }

    public final int u() {
        G8 g8 = this.f3046a;
        if (g8 != null) {
            return g8.p();
        }
        return 0;
    }

    public int w(f fVar, CU cu) {
        return -1;
    }

    public final int y() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int z() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }
}
