package a;

import android.util.SparseArray;

/* JADX INFO: renamed from: a.cH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0913cH {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f1655a;
    public C0778ab0 b;

    public C0913cH(int i) {
        this.f1655a = new SparseArray(i);
    }

    public final void a(C0778ab0 c0778ab0, int i, int i2) {
        int iA = c0778ab0.a(i);
        SparseArray sparseArray = this.f1655a;
        C0913cH c0913cH = sparseArray == null ? null : (C0913cH) sparseArray.get(iA);
        if (c0913cH == null) {
            c0913cH = new C0913cH(1);
            sparseArray.put(c0778ab0.a(i), c0913cH);
        }
        if (i2 > i) {
            c0913cH.a(c0778ab0, i + 1, i2);
        } else {
            c0913cH.b = c0778ab0;
        }
    }
}
