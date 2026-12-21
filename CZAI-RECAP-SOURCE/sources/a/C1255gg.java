package a;

import java.util.Comparator;

/* JADX INFO: renamed from: a.gg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1255gg extends AbstractC1410ig {
    public static AbstractC1410ig g(int i) {
        if (i < 0) {
            return AbstractC1410ig.b;
        }
        return i > 0 ? AbstractC1410ig.c : AbstractC1410ig.f1973a;
    }

    @Override // a.AbstractC1410ig
    public final AbstractC1410ig a(int i, int i2) {
        int i3;
        if (i < i2) {
            i3 = -1;
        } else {
            i3 = i > i2 ? 1 : 0;
        }
        return g(i3);
    }

    @Override // a.AbstractC1410ig
    public final AbstractC1410ig b(long j, long j2) {
        int i;
        if (j < j2) {
            i = -1;
        } else {
            i = j > j2 ? 1 : 0;
        }
        return g(i);
    }

    @Override // a.AbstractC1410ig
    public final AbstractC1410ig c(Object obj, Object obj2, Comparator comparator) {
        return g(comparator.compare(obj, obj2));
    }

    @Override // a.AbstractC1410ig
    public final AbstractC1410ig d(boolean z, boolean z2) {
        int i;
        if (z == z2) {
            i = 0;
        } else {
            i = z ? 1 : -1;
        }
        return g(i);
    }

    @Override // a.AbstractC1410ig
    public final AbstractC1410ig e(boolean z, boolean z2) {
        int i;
        if (z2 == z) {
            i = 0;
        } else {
            i = z2 ? 1 : -1;
        }
        return g(i);
    }

    @Override // a.AbstractC1410ig
    public final int f() {
        return 0;
    }
}
