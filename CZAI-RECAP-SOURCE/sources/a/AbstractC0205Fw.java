package a;

import androidx.media3.common.util.Log;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: a.Fw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0205Fw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f430a;
    public int b;
    public boolean c;

    public AbstractC0205Fw(int i) {
        BG.v(i, "initialCapacity");
        this.f430a = new Object[i];
        this.b = 0;
    }

    public static int f(int i, int i2) {
        if (i2 < 0) {
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }
        int iHighestOneBit = i + (i >> 1) + 1;
        if (iHighestOneBit < i2) {
            iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
        }
        return iHighestOneBit < 0 ? Log.LOG_LEVEL_OFF : iHighestOneBit;
    }

    public final void a(Object obj) {
        obj.getClass();
        g(this.b + 1);
        Object[] objArr = this.f430a;
        int i = this.b;
        this.b = i + 1;
        objArr[i] = obj;
    }

    public abstract AbstractC0205Fw b(Object obj);

    public void c(Object obj) {
        a(obj);
    }

    public final void d(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            g(collection.size() + this.b);
            if (collection instanceof AbstractC0231Gw) {
                this.b = ((AbstractC0231Gw) collection).f(this.f430a, this.b);
                return;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public void e(Iterable iterable) {
        d(iterable);
    }

    public final void g(int i) {
        Object[] objArr = this.f430a;
        if (objArr.length < i) {
            this.f430a = Arrays.copyOf(objArr, f(objArr.length, i));
            this.c = false;
        } else if (this.c) {
            this.f430a = (Object[]) objArr.clone();
            this.c = false;
        }
    }
}
