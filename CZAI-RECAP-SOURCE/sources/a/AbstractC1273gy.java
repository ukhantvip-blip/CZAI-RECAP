package a;

/* JADX INFO: renamed from: a.gy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1273gy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f1882a;

    static {
        long[] jArr = AY.f140a;
        int iD = AY.d(0);
        int iMax = iD > 0 ? Math.max(7, AY.c(iD)) : 0;
        if (iMax != 0) {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC1060e9.F0(jArr);
        }
        int i = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i] = (jArr[i] & (~j)) | j;
        int[] iArr = new int[iMax];
        f1882a = new int[0];
    }
}
