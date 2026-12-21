package a;

import androidx.media3.common.util.Log;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* JADX INFO: renamed from: a.Ge, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0213Ge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f470a;
    public int b;
    public int c;
    public Object d;

    public /* synthetic */ AbstractC0213Ge(boolean z) {
        this.b = 100;
        this.c = Log.LOG_LEVEL_OFF;
    }

    public static int d(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long e(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static C0109Ce k(byte[] bArr, int i, int i2, boolean z) {
        C0109Ce c0109Ce = new C0109Ce(bArr, i, i2, z);
        try {
            c0109Ce.m(i2);
            return c0109Ce;
        } catch (C0414Ny e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract long A();

    public abstract String B();

    public abstract String C();

    public abstract int D();

    public abstract int E();

    public abstract long F();

    public abstract boolean G(int i);

    public int a(int i) {
        if (i < this.c) {
            return ((ByteBuffer) this.d).getShort(this.b + i);
        }
        return 0;
    }

    public void b() {
        if (((SF) this.d).h != this.c) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract void c(int i);

    public abstract int g();

    public boolean hasNext() {
        return this.f470a < ((SF) this.d).f;
    }

    public void i() {
        while (true) {
            int i = this.f470a;
            SF sf = (SF) this.d;
            if (i >= sf.f || sf.c[i] >= 0) {
                return;
            } else {
                this.f470a = i + 1;
            }
        }
    }

    public abstract boolean j();

    public abstract void l(int i);

    public abstract int m(int i);

    public abstract boolean n();

    public abstract C0315Kc o();

    public abstract C0341Lc p();

    public abstract double q();

    public abstract int r();

    public void remove() {
        b();
        if (this.b == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
        }
        SF sf = (SF) this.d;
        sf.c();
        sf.n(this.b);
        this.b = -1;
        this.c = sf.h;
    }

    public abstract int s();

    public abstract long t();

    public abstract float u();

    public abstract int v();

    public abstract long w();

    public abstract int x();

    public abstract long y();

    public abstract int z();

    public AbstractC0213Ge() {
        if (DS.b == null) {
            DS.b = new DS(19);
        }
    }
}
