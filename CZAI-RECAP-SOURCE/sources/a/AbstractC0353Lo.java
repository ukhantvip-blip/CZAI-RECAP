package a;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: renamed from: a.Lo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0353Lo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f732a;
    public final Object b;
    public final Object c;

    public AbstractC0353Lo(androidx.recyclerview.widget.e eVar) {
        this.f732a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = eVar;
    }

    public static AbstractC0353Lo a(androidx.recyclerview.widget.e eVar, int i) {
        if (i == 0) {
            return new C2320uN(eVar, 0);
        }
        if (i == 1) {
            return new C2320uN(eVar, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public int m() {
        if (Integer.MIN_VALUE == this.f732a) {
            return 0;
        }
        return l() - this.f732a;
    }

    public abstract int n(View view);

    public abstract int o(View view);

    public abstract void p(int i);

    public AbstractC0353Lo(InterfaceC0404No interfaceC0404No) {
        this.f732a = 0;
        this.c = new C1726ml();
        this.b = interfaceC0404No;
    }
}
