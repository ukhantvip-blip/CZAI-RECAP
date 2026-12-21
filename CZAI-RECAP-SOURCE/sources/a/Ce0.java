package a;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class Ce0 extends Fe0 {
    public static Field e = null;
    public static boolean f = false;
    public static Constructor g = null;
    public static boolean h = false;
    public WindowInsets c;
    public C0284Ix d;

    public Ce0() {
        this.c = i();
    }

    private static WindowInsets i() {
        if (!f) {
            try {
                e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException unused) {
            }
            f = true;
        }
        Field field = e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException unused2) {
            }
        }
        if (!h) {
            try {
                g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException unused3) {
            }
            h = true;
        }
        Constructor constructor = g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException unused4) {
            }
        }
        return null;
    }

    @Override // a.Fe0
    public Ne0 b() {
        a();
        Ne0 ne0B = Ne0.b(null, this.c);
        C0284Ix[] c0284IxArr = this.b;
        Le0 le0 = ne0B.f830a;
        le0.p(c0284IxArr);
        le0.r(this.d);
        return ne0B;
    }

    @Override // a.Fe0
    public void e(C0284Ix c0284Ix) {
        this.d = c0284Ix;
    }

    @Override // a.Fe0
    public void g(C0284Ix c0284Ix) {
        WindowInsets windowInsets = this.c;
        if (windowInsets != null) {
            this.c = windowInsets.replaceSystemWindowInsets(c0284Ix.f583a, c0284Ix.b, c0284Ix.c, c0284Ix.d);
        }
    }

    public Ce0(Ne0 ne0) {
        super(ne0);
        this.c = ne0.a();
    }
}
