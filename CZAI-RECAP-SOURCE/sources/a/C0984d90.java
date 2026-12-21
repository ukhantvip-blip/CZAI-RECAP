package a;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: a.d90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0984d90 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(C0984d90.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractRunnableC0876bq[] f1706a;

    public final void a(AbstractRunnableC0876bq abstractRunnableC0876bq) {
        abstractRunnableC0876bq.d((C0954cq) this);
        AbstractRunnableC0876bq[] abstractRunnableC0876bqArr = this.f1706a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        if (abstractRunnableC0876bqArr == null) {
            abstractRunnableC0876bqArr = new AbstractRunnableC0876bq[4];
            this.f1706a = abstractRunnableC0876bqArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= abstractRunnableC0876bqArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(abstractRunnableC0876bqArr, atomicIntegerFieldUpdater.get(this) * 2);
            AbstractC0155Dy.t(objArrCopyOf, "copyOf(...)");
            abstractRunnableC0876bqArr = (AbstractRunnableC0876bq[]) objArrCopyOf;
            this.f1706a = abstractRunnableC0876bqArr;
        }
        int i = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i + 1);
        abstractRunnableC0876bqArr[i] = abstractRunnableC0876bq;
        abstractRunnableC0876bq.b = i;
        c(i);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final AbstractRunnableC0876bq b(int i) {
        int i2;
        int i3;
        Object[] objArr;
        int i4;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.f1706a;
        AbstractC0155Dy.r(objArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i < atomicIntegerFieldUpdater.get(this)) {
            d(i, atomicIntegerFieldUpdater.get(this));
            int i5 = (i - 1) / 2;
            if (i > 0) {
                AbstractRunnableC0876bq abstractRunnableC0876bq = objArr2[i];
                AbstractC0155Dy.r(abstractRunnableC0876bq);
                Object obj2 = objArr2[i5];
                AbstractC0155Dy.r(obj2);
                if (abstractRunnableC0876bq.compareTo(obj2) < 0) {
                    d(i, i5);
                    c(i5);
                } else {
                    while (true) {
                        i2 = i * 2;
                        i3 = i2 + 1;
                        if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.f1706a;
                        AbstractC0155Dy.r(objArr);
                        i4 = i2 + 2;
                        if (i4 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i4];
                            AbstractC0155Dy.r(comparable3);
                            obj = objArr[i3];
                            AbstractC0155Dy.r(obj);
                            if (comparable3.compareTo(obj) >= 0) {
                                i4 = i3;
                            }
                        } else {
                            i4 = i3;
                        }
                        comparable = objArr[i];
                        AbstractC0155Dy.r(comparable);
                        comparable2 = objArr[i4];
                        AbstractC0155Dy.r(comparable2);
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        d(i, i4);
                        i = i4;
                    }
                }
            } else {
                while (true) {
                    i2 = i * 2;
                    i3 = i2 + 1;
                    if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.f1706a;
                    AbstractC0155Dy.r(objArr);
                    i4 = i2 + 2;
                    if (i4 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i4];
                        AbstractC0155Dy.r(comparable3);
                        obj = objArr[i3];
                        AbstractC0155Dy.r(obj);
                        if (comparable3.compareTo(obj) >= 0) {
                            i4 = i3;
                        }
                    } else {
                        i4 = i3;
                    }
                    comparable = objArr[i];
                    AbstractC0155Dy.r(comparable);
                    comparable2 = objArr[i4];
                    AbstractC0155Dy.r(comparable2);
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    d(i, i4);
                    i = i4;
                }
            }
        }
        AbstractRunnableC0876bq abstractRunnableC0876bq2 = objArr2[atomicIntegerFieldUpdater.get(this)];
        AbstractC0155Dy.r(abstractRunnableC0876bq2);
        abstractRunnableC0876bq2.d(null);
        abstractRunnableC0876bq2.b = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return abstractRunnableC0876bq2;
    }

    public final void c(int i) {
        while (i > 0) {
            AbstractRunnableC0876bq[] abstractRunnableC0876bqArr = this.f1706a;
            AbstractC0155Dy.r(abstractRunnableC0876bqArr);
            int i2 = (i - 1) / 2;
            AbstractRunnableC0876bq abstractRunnableC0876bq = abstractRunnableC0876bqArr[i2];
            AbstractC0155Dy.r(abstractRunnableC0876bq);
            AbstractRunnableC0876bq abstractRunnableC0876bq2 = abstractRunnableC0876bqArr[i];
            AbstractC0155Dy.r(abstractRunnableC0876bq2);
            if (abstractRunnableC0876bq.compareTo(abstractRunnableC0876bq2) <= 0) {
                return;
            }
            d(i, i2);
            i = i2;
        }
    }

    public final void d(int i, int i2) {
        AbstractRunnableC0876bq[] abstractRunnableC0876bqArr = this.f1706a;
        AbstractC0155Dy.r(abstractRunnableC0876bqArr);
        AbstractRunnableC0876bq abstractRunnableC0876bq = abstractRunnableC0876bqArr[i2];
        AbstractC0155Dy.r(abstractRunnableC0876bq);
        AbstractRunnableC0876bq abstractRunnableC0876bq2 = abstractRunnableC0876bqArr[i];
        AbstractC0155Dy.r(abstractRunnableC0876bq2);
        abstractRunnableC0876bqArr[i] = abstractRunnableC0876bq;
        abstractRunnableC0876bqArr[i2] = abstractRunnableC0876bq2;
        abstractRunnableC0876bq.b = i;
        abstractRunnableC0876bq2.b = i2;
    }
}
