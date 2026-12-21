package a;

import android.view.View;
import com.recapai.app.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class Yb0 {
    public static final ZD c(View view) {
        AbstractC0155Dy.u(view, "<this>");
        return (ZD) AbstractC2366v00.d0(AbstractC2366v00.g0(AbstractC2366v00.e0(view, C1949pc0.k), C1949pc0.l));
    }

    public static final void e(View view, ZD zd) {
        AbstractC0155Dy.u(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, zd);
    }

    public abstract String a(int i, int i2, byte[] bArr);

    public abstract int b(CharSequence charSequence, byte[] bArr, int i, int i2);

    public abstract int d(int i, int i2, byte[] bArr);

    public abstract void f(boolean z);

    public abstract void g(boolean z);
}
