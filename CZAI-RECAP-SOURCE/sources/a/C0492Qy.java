package a;

import java.util.ArrayList;

/* JADX INFO: renamed from: a.Qy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0492Qy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1016a;
    public final Object b;
    public Object c;
    public Object d;

    public C0492Qy() {
        this.b = new Object();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.f1016a = true;
    }

    public int[] a() {
        synchronized (this) {
            try {
                if (!this.f1016a) {
                    return null;
                }
                long[] jArr = (long[]) this.b;
                int length = jArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    int i3 = i2 + 1;
                    int i4 = 1;
                    boolean z = jArr[i] > 0;
                    boolean[] zArr = (boolean[]) this.c;
                    if (z != zArr[i2]) {
                        int[] iArr = (int[]) this.d;
                        if (!z) {
                            i4 = 2;
                        }
                        iArr[i2] = i4;
                    } else {
                        ((int[]) this.d)[i2] = 0;
                    }
                    zArr[i2] = z;
                    i++;
                    i2 = i3;
                }
                this.f1016a = false;
                return (int[]) ((int[]) this.d).clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C0492Qy(int i) {
        this.b = new long[i];
        this.c = new boolean[i];
        this.d = new int[i];
    }
}
