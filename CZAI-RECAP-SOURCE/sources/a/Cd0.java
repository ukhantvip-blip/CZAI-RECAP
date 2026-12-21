package a;

/* JADX INFO: loaded from: classes.dex */
public interface Cd0 {
    default AbstractC2730zd0 create(Class cls) {
        AbstractC0155Dy.u(cls, "modelClass");
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default AbstractC2730zd0 create(Class cls, AbstractC1646lj abstractC1646lj) {
        AbstractC0155Dy.u(cls, "modelClass");
        AbstractC0155Dy.u(abstractC1646lj, "extras");
        return create(cls);
    }

    default AbstractC2730zd0 create(InterfaceC0078Az interfaceC0078Az, AbstractC1646lj abstractC1646lj) {
        AbstractC0155Dy.u(interfaceC0078Az, "modelClass");
        AbstractC0155Dy.u(abstractC1646lj, "extras");
        return create(AbstractC2127rx.L(interfaceC0078Az), abstractC1646lj);
    }
}
