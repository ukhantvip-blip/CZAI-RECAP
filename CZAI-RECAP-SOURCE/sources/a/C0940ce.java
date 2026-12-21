package a;

/* JADX INFO: renamed from: a.ce, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0940ce {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f1674a;
    public int b;
    public int c;
    public int d;

    public C0940ce() {
        int iHighestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.d = iHighestOneBit - 1;
        this.f1674a = new int[iHighestOneBit];
    }

    public final void a(int i) {
        int[] iArr = this.f1674a;
        int i2 = this.c;
        iArr[i2] = i;
        int i3 = this.d & (i2 + 1);
        this.c = i3;
        int i4 = this.b;
        if (i3 == i4) {
            int length = iArr.length;
            int i5 = length - i4;
            int i6 = length << 1;
            if (i6 < 0) {
                throw new RuntimeException("Max array capacity exceeded");
            }
            int[] iArr2 = new int[i6];
            AbstractC1060e9.q0(0, i4, length, iArr, iArr2);
            AbstractC1060e9.q0(i5, 0, this.b, this.f1674a, iArr2);
            this.f1674a = iArr2;
            this.b = 0;
            this.c = length;
            this.d = i6 - 1;
        }
    }
}
