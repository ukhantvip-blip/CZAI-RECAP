package a;

import android.graphics.Insets;

/* JADX INFO: renamed from: a.Ix, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0284Ix {
    public static final C0284Ix e = new C0284Ix(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f583a;
    public final int b;
    public final int c;
    public final int d;

    public C0284Ix(int i, int i2, int i3, int i4) {
        this.f583a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static C0284Ix a(C0284Ix c0284Ix, C0284Ix c0284Ix2) {
        return b(Math.max(c0284Ix.f583a, c0284Ix2.f583a), Math.max(c0284Ix.b, c0284Ix2.b), Math.max(c0284Ix.c, c0284Ix2.c), Math.max(c0284Ix.d, c0284Ix2.d));
    }

    public static C0284Ix b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new C0284Ix(i, i2, i3, i4);
    }

    public static C0284Ix c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return AbstractC0258Hx.a(this.f583a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0284Ix.class != obj.getClass()) {
            return false;
        }
        C0284Ix c0284Ix = (C0284Ix) obj;
        return this.d == c0284Ix.d && this.f583a == c0284Ix.f583a && this.c == c0284Ix.c && this.b == c0284Ix.b;
    }

    public final int hashCode() {
        return (((((this.f583a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.f583a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return J7.m(sb, this.d, '}');
    }
}
