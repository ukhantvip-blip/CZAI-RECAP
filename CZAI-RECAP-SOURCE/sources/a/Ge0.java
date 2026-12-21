package a;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ge0 extends Le0 {
    public static boolean h = false;
    public static Method i;
    public static Class j;
    public static Field k;
    public static Field l;
    public final WindowInsets c;
    public C0284Ix[] d;
    public C0284Ix e;
    public Ne0 f;
    public C0284Ix g;

    public Ge0(Ne0 ne0, WindowInsets windowInsets) {
        super(ne0);
        this.e = null;
        this.c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    private C0284Ix s(int i2, boolean z) {
        C0284Ix c0284IxA = C0284Ix.e;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                c0284IxA = C0284Ix.a(c0284IxA, t(i3, z));
            }
        }
        return c0284IxA;
    }

    private C0284Ix u() {
        Ne0 ne0 = this.f;
        return ne0 != null ? ne0.f830a.i() : C0284Ix.e;
    }

    private C0284Ix v(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!h) {
            x();
        }
        Method method = i;
        if (method != null && j != null && k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) k.get(l.get(objInvoke));
                if (rect != null) {
                    return C0284Ix.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void x() {
        try {
            i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            j = cls;
            k = cls.getDeclaredField("mVisibleInsets");
            l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            k.setAccessible(true);
            l.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        h = true;
    }

    @Override // a.Le0
    public void d(View view) {
        C0284Ix c0284IxV = v(view);
        if (c0284IxV == null) {
            c0284IxV = C0284Ix.e;
        }
        y(c0284IxV);
    }

    @Override // a.Le0
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.g, ((Ge0) obj).g);
        }
        return false;
    }

    @Override // a.Le0
    public C0284Ix f(int i2) {
        return s(i2, false);
    }

    @Override // a.Le0
    public C0284Ix g(int i2) {
        return s(i2, true);
    }

    @Override // a.Le0
    public final C0284Ix k() {
        if (this.e == null) {
            WindowInsets windowInsets = this.c;
            this.e = C0284Ix.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // a.Le0
    public boolean n() {
        return this.c.isRound();
    }

    @Override // a.Le0
    @SuppressLint({"WrongConstant"})
    public boolean o(int i2) {
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0 && !w(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // a.Le0
    public void p(C0284Ix[] c0284IxArr) {
        this.d = c0284IxArr;
    }

    @Override // a.Le0
    public void q(Ne0 ne0) {
        this.f = ne0;
    }

    public C0284Ix t(int i2, boolean z) {
        C0284Ix c0284IxI;
        int i3;
        if (i2 == 1) {
            return z ? C0284Ix.b(0, Math.max(u().b, k().b), 0, 0) : C0284Ix.b(0, k().b, 0, 0);
        }
        if (i2 == 2) {
            if (z) {
                C0284Ix c0284IxU = u();
                C0284Ix c0284IxI2 = i();
                return C0284Ix.b(Math.max(c0284IxU.f583a, c0284IxI2.f583a), 0, Math.max(c0284IxU.c, c0284IxI2.c), Math.max(c0284IxU.d, c0284IxI2.d));
            }
            C0284Ix c0284IxK = k();
            Ne0 ne0 = this.f;
            c0284IxI = ne0 != null ? ne0.f830a.i() : null;
            int iMin = c0284IxK.d;
            if (c0284IxI != null) {
                iMin = Math.min(iMin, c0284IxI.d);
            }
            return C0284Ix.b(c0284IxK.f583a, 0, c0284IxK.c, iMin);
        }
        C0284Ix c0284Ix = C0284Ix.e;
        if (i2 == 8) {
            C0284Ix[] c0284IxArr = this.d;
            c0284IxI = c0284IxArr != null ? c0284IxArr[3] : null;
            if (c0284IxI != null) {
                return c0284IxI;
            }
            C0284Ix c0284IxK2 = k();
            C0284Ix c0284IxU2 = u();
            int i4 = c0284IxK2.d;
            if (i4 > c0284IxU2.d) {
                return C0284Ix.b(0, 0, 0, i4);
            }
            C0284Ix c0284Ix2 = this.g;
            return (c0284Ix2 == null || c0284Ix2.equals(c0284Ix) || (i3 = this.g.d) <= c0284IxU2.d) ? c0284Ix : C0284Ix.b(0, 0, 0, i3);
        }
        if (i2 == 16) {
            return j();
        }
        if (i2 == 32) {
            return h();
        }
        if (i2 == 64) {
            return l();
        }
        if (i2 != 128) {
            return c0284Ix;
        }
        Ne0 ne1 = this.f;
        C0428Om c0428OmE = ne1 != null ? ne1.f830a.e() : e();
        if (c0428OmE == null) {
            return c0284Ix;
        }
        int i5 = Build.VERSION.SDK_INT;
        return C0284Ix.b(i5 >= 28 ? AbstractC0376Mm.d(c0428OmE.f893a) : 0, i5 >= 28 ? AbstractC0376Mm.f(c0428OmE.f893a) : 0, i5 >= 28 ? AbstractC0376Mm.e(c0428OmE.f893a) : 0, i5 >= 28 ? AbstractC0376Mm.c(c0428OmE.f893a) : 0);
    }

    public boolean w(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !t(i2, false).equals(C0284Ix.e);
    }

    public void y(C0284Ix c0284Ix) {
        this.g = c0284Ix;
    }
}
