package a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class U30 implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f1204a;
    public /* synthetic */ int[] b;
    public /* synthetic */ Object[] c;
    public /* synthetic */ int d;

    public U30(int i) {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.b = new int[i5];
        this.c = new Object[i5];
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final U30 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        AbstractC0155Dy.s(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        U30 u30 = (U30) objClone;
        u30.b = (int[]) this.b.clone();
        u30.c = (Object[]) this.c.clone();
        return u30;
    }

    public final Object b(int i) {
        Object obj;
        int iD = AbstractC0925cT.d(this.d, i, this.b);
        if (iD < 0 || (obj = this.c[iD]) == Cf0.k) {
            return null;
        }
        return obj;
    }

    public final int c(int i) {
        if (this.f1204a) {
            Cf0.j(this);
        }
        return this.b[i];
    }

    public final void d(int i, Object obj) {
        int iD = AbstractC0925cT.d(this.d, i, this.b);
        if (iD >= 0) {
            this.c[iD] = obj;
            return;
        }
        int i2 = ~iD;
        int i3 = this.d;
        if (i2 < i3) {
            Object[] objArr = this.c;
            if (objArr[i2] == Cf0.k) {
                this.b[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.f1204a && i3 >= this.b.length) {
            Cf0.j(this);
            i2 = ~AbstractC0925cT.d(this.d, i, this.b);
        }
        int i4 = this.d;
        if (i4 >= this.b.length) {
            int i5 = (i4 + 1) * 4;
            for (int i6 = 4; i6 < 32; i6++) {
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
            }
            int i8 = i5 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.b, i8);
            AbstractC0155Dy.t(iArrCopyOf, "copyOf(this, newSize)");
            this.b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.c, i8);
            AbstractC0155Dy.t(objArrCopyOf, "copyOf(this, newSize)");
            this.c = objArrCopyOf;
        }
        int i9 = this.d;
        if (i9 - i2 != 0) {
            int[] iArr = this.b;
            int i10 = i2 + 1;
            AbstractC1060e9.q0(i10, i2, i9, iArr, iArr);
            Object[] objArr2 = this.c;
            AbstractC1060e9.r0(i10, i2, this.d, objArr2, objArr2);
        }
        this.b[i2] = i;
        this.c[i2] = obj;
        this.d++;
    }

    public final int e() {
        if (this.f1204a) {
            Cf0.j(this);
        }
        return this.d;
    }

    public final Object f(int i) {
        if (this.f1204a) {
            Cf0.j(this);
        }
        return this.c[i];
    }

    public final String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(c(i2));
            sb.append('=');
            Object objF = f(i2);
            if (objF != this) {
                sb.append(objF);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        AbstractC0155Dy.t(string, "buffer.toString()");
        return string;
    }
}
