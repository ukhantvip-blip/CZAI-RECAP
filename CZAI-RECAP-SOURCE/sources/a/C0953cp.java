package a;

import java.io.Serializable;

/* JADX INFO: renamed from: a.cp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0953cp implements InterfaceC0372Mi, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0953cp f1684a = new C0953cp();

    @Override // a.InterfaceC0372Mi
    public final Object fold(Object obj, InterfaceC1035du interfaceC1035du) {
        return obj;
    }

    @Override // a.InterfaceC0372Mi
    public final InterfaceC0321Ki get(InterfaceC0347Li interfaceC0347Li) {
        AbstractC0155Dy.u(interfaceC0347Li, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // a.InterfaceC0372Mi
    public final InterfaceC0372Mi minusKey(InterfaceC0347Li interfaceC0347Li) {
        AbstractC0155Dy.u(interfaceC0347Li, "key");
        return this;
    }

    @Override // a.InterfaceC0372Mi
    public final InterfaceC0372Mi plus(InterfaceC0372Mi interfaceC0372Mi) {
        AbstractC0155Dy.u(interfaceC0372Mi, "context");
        return interfaceC0372Mi;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }
}
