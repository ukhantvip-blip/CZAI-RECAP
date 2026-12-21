package a;

/* JADX INFO: loaded from: classes2.dex */
public final class E50 extends C2134s10 implements InterfaceC2686z40 {
    @Override // a.InterfaceC2686z40
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.h;
            AbstractC0155Dy.r(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.j + ((long) ((int) ((o() + ((long) this.l)) - this.j)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void v(int i) {
        synchronized (this) {
            Object[] objArr = this.h;
            AbstractC0155Dy.r(objArr);
            d(Integer.valueOf(((Number) objArr[((int) ((this.j + ((long) ((int) ((o() + ((long) this.l)) - this.j)))) - 1)) & (objArr.length - 1)]).intValue() + i));
        }
    }
}
