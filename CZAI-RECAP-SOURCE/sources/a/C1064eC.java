package a;

import java.util.List;

/* JADX INFO: renamed from: a.eC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1064eC {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1754a;
    public final C0987dC[] b;
    public final C1298hC c;
    public final List d;
    public final boolean e;
    public final int f;
    public final int g;
    public final int h;

    public C1064eC(int i, C0987dC[] c0987dCArr, C1298hC c1298hC, List list, boolean z, int i2) {
        this.f1754a = i;
        this.b = c0987dCArr;
        this.c = c1298hC;
        this.d = list;
        this.e = z;
        this.f = i2;
        int iMax = 0;
        for (C0987dC c0987dC : c0987dCArr) {
            iMax = Math.max(iMax, c0987dC.m);
        }
        this.g = iMax;
        int i3 = iMax + this.f;
        this.h = i3 >= 0 ? i3 : 0;
    }

    public final C0987dC[] a(int i, int i2, int i3) {
        C0987dC[] c0987dCArr = this.b;
        int length = c0987dCArr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < length) {
            C0987dC c0987dC = c0987dCArr[i4];
            int i7 = i5 + 1;
            int i8 = (int) ((C0410Nu) this.d.get(i5)).f843a;
            int i9 = this.c.b[i6];
            int i10 = this.f1754a;
            boolean z = this.e;
            c0987dC.b(i, i9, i2, i3, z ? i10 : i6, z ? i6 : i10);
            i6 += i8;
            i4++;
            i5 = i7;
        }
        return c0987dCArr;
    }
}
