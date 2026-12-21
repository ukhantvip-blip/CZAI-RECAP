package a;

import java.util.List;

/* JADX INFO: renamed from: a.vG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2391vG {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2662a;
    public final int b;
    public final List c;
    public final long d;
    public final Object e;
    public final I3 f;
    public final C0105Ca g;
    public final YA h;
    public final boolean i;
    public final boolean j;
    public final int k;
    public final int[] l;
    public int m;
    public int n;

    public C2391vG(int i, int i2, List list, long j, Object obj, C0105Ca c0105Ca, YA ya, boolean z) {
        C0079Ba c0079Ba = H3.q;
        this.f2662a = i;
        this.b = i2;
        this.c = list;
        this.d = j;
        this.e = obj;
        this.f = c0079Ba;
        this.g = c0105Ca;
        this.h = ya;
        this.i = z;
        this.j = false;
        int size = list.size();
        int iMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC2401vQ abstractC2401vQ = (AbstractC2401vQ) list.get(i3);
            iMax = Math.max(iMax, !this.j ? abstractC2401vQ.b : abstractC2401vQ.f2670a);
        }
        this.k = iMax;
        this.l = new int[this.c.size() * 2];
        this.n = Integer.MIN_VALUE;
    }

    public final void a(int i, int i2, int i3) {
        int i4;
        this.m = i;
        boolean z = this.j;
        this.n = z ? i3 : i2;
        List list = this.c;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            AbstractC2401vQ abstractC2401vQ = (AbstractC2401vQ) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.l;
            if (z) {
                I3 i7 = this.f;
                if (i7 == null) {
                    throw new IllegalArgumentException("null horizontalAlignment".toString());
                }
                iArr[i6] = i7.a(abstractC2401vQ.f2670a, i2, this.h);
                iArr[i6 + 1] = i;
                i4 = abstractC2401vQ.b;
            } else {
                iArr[i6] = i;
                int i8 = i6 + 1;
                C0105Ca c0105Ca = this.g;
                if (c0105Ca == null) {
                    throw new IllegalArgumentException("null verticalAlignment".toString());
                }
                iArr[i8] = c0105Ca.a(abstractC2401vQ.b, i3);
                i4 = abstractC2401vQ.f2670a;
            }
            i += i4;
        }
    }
}
