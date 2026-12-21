package a;

/* JADX INFO: loaded from: classes.dex */
public interface HI extends ZI, InterfaceC2608y40 {
    @Override // a.InterfaceC2608y40
    default Object getValue() {
        return Integer.valueOf(((C1077eP) this).d());
    }

    @Override // a.ZI
    default void setValue(Object obj) {
        ((C1077eP) this).f(((Number) obj).intValue());
    }
}
