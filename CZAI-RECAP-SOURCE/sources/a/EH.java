package a;

/* JADX INFO: loaded from: classes.dex */
public interface EH extends GH {
    @Override // a.GH
    default boolean all(InterfaceC0721Zt interfaceC0721Zt) {
        return ((Boolean) interfaceC0721Zt.invoke(this)).booleanValue();
    }

    @Override // a.GH
    default Object foldIn(Object obj, InterfaceC1035du interfaceC1035du) {
        return interfaceC1035du.invoke(obj, this);
    }
}
