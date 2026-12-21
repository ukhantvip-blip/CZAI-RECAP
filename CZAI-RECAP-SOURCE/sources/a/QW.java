package a;

/* JADX INFO: loaded from: classes2.dex */
public final class QW extends P {
    public int c;
    public int d;
    public final /* synthetic */ RW e;

    public QW(RW rw) {
        this.e = rw;
        this.c = rw.size();
        this.d = rw.c;
    }

    @Override // a.P
    public final void a() {
        int i = this.c;
        if (i == 0) {
            this.f902a = 2;
            return;
        }
        RW rw = this.e;
        Object[] objArr = rw.f1051a;
        int i2 = this.d;
        this.b = objArr[i2];
        this.f902a = 1;
        this.d = (i2 + 1) % rw.b;
        this.c = i - 1;
    }
}
