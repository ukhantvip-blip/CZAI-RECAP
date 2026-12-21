package a;

/* JADX INFO: loaded from: classes.dex */
public interface EI extends ZI, InterfaceC2608y40 {
    @Override // a.InterfaceC2608y40
    default Object getValue() {
        return Float.valueOf(((C1000dP) this).d());
    }

    @Override // a.ZI
    default void setValue(Object obj) {
        ((C1000dP) this).f(((Number) obj).floatValue());
    }
}
