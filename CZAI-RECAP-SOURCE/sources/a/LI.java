package a;

/* JADX INFO: loaded from: classes.dex */
public interface LI extends ZI, InterfaceC2608y40 {
    @Override // a.InterfaceC2608y40
    default Object getValue() {
        return Long.valueOf(((C1155fP) this).d());
    }

    @Override // a.ZI
    default void setValue(Object obj) {
        ((C1155fP) this).f(((Number) obj).longValue());
    }
}
