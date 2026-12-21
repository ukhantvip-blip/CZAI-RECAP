package a;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import com.recapai.app.R;

/* JADX INFO: renamed from: a.Xn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0663Xn extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1408a;

    public C0663Xn(Context context) {
        super(context);
        setClipChildren(false);
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final void a(InterfaceC1250gd interfaceC1250gd, View view, long j) {
        super.drawChild(A4.a(interfaceC1250gd), view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int childCount = super.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            AbstractC0155Dy.s(childAt, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            if (((C2418vd0) childAt).h) {
                this.f1408a = true;
                try {
                    super.dispatchDraw(canvas);
                    return;
                } finally {
                    this.f1408a = false;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        if (this.f1408a) {
            return super.getChildCount();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }
}
