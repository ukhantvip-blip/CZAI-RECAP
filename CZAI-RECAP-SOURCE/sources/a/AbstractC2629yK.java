package a;

import android.os.Bundle;

/* JADX INFO: renamed from: a.yK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2629yK {
    public static final C2161sK b;
    public static final C2161sK c;
    public static final C2161sK d;
    public static final C2161sK e;
    public static final C2161sK f;
    public static final C2161sK g;
    public static final C2161sK h;
    public static final C2161sK i;
    public static final C2161sK j;
    public static final C2161sK k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2835a;

    static {
        boolean z = false;
        b = new C2161sK(z, 5);
        boolean z2 = true;
        c = new C2161sK(z2, 4);
        d = new C2161sK(z, 7);
        e = new C2161sK(z2, 6);
        f = new C2161sK(z, 3);
        g = new C2161sK(z2, 2);
        h = new C2161sK(z, 1);
        i = new C2161sK(z2, 0);
        j = new C2161sK(z2, 9);
        k = new C2161sK(z2, 8);
    }

    public AbstractC2629yK(boolean z) {
        this.f2835a = z;
    }

    public abstract Object a(String str, Bundle bundle);

    public abstract String b();

    public abstract Object c(String str);

    public Object d(String str, Object obj) {
        return c(str);
    }

    public abstract void e(Bundle bundle, String str, Object obj);

    public final String toString() {
        return b();
    }
}
