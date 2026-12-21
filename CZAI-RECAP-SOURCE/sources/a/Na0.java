package a;

/* JADX INFO: loaded from: classes.dex */
public final class Na0 extends La0 {
    public final C1078eQ d;

    public Na0(C1078eQ c1078eQ) {
        this.d = c1078eQ;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.c;
        this.c = i + 2;
        Object[] objArr = this.f718a;
        return new MI(this.d, objArr[i], objArr[i + 1]);
    }
}
