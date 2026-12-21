package a;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class Ne0 {
    public static final Ne0 b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Le0 f830a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            b = Ke0.q;
        } else {
            b = Le0.b;
        }
    }

    public Ne0(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.f830a = new Ke0(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.f830a = new Je0(this, windowInsets);
        } else if (i >= 28) {
            this.f830a = new Ie0(this, windowInsets);
        } else {
            this.f830a = new He0(this, windowInsets);
        }
    }

    public static Ne0 b(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        Ne0 ne0 = new Ne0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            Field field = AbstractC1173fd0.f1824a;
            Ne0 ne0A = Xc0.a(view);
            Le0 le0 = ne0.f830a;
            le0.q(ne0A);
            le0.d(view.getRootView());
        }
        return ne0;
    }

    public final WindowInsets a() {
        Le0 le0 = this.f830a;
        if (le0 instanceof Ge0) {
            return ((Ge0) le0).c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ne0)) {
            return false;
        }
        return Objects.equals(this.f830a, ((Ne0) obj).f830a);
    }

    public final int hashCode() {
        Le0 le0 = this.f830a;
        if (le0 == null) {
            return 0;
        }
        return le0.hashCode();
    }

    public Ne0() {
        this.f830a = new Le0(this);
    }
}
