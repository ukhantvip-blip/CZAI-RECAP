package a;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: renamed from: a.uU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2327uU extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.recyclerview.widget.g f2614a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public C2327uU(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public C2327uU(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public C2327uU(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public C2327uU(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public C2327uU(C2327uU c2327uU) {
        super((ViewGroup.LayoutParams) c2327uU);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
