package a;

/* JADX INFO: renamed from: a.Pi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0450Pi extends AbstractC1897p implements InterfaceC1723mi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0424Oi f947a = new C0424Oi(H3.t, C2133s1.E);

    public AbstractC0450Pi() {
        super(H3.t);
    }

    public abstract void F(InterfaceC0372Mi interfaceC0372Mi, Runnable runnable);

    public void G(InterfaceC0372Mi interfaceC0372Mi, Runnable runnable) {
        F(interfaceC0372Mi, runnable);
    }

    public boolean H() {
        return !(this instanceof C1635lb0);
    }

    @Override // a.AbstractC1897p, a.InterfaceC0372Mi
    public final InterfaceC0321Ki get(InterfaceC0347Li interfaceC0347Li) {
        AbstractC0155Dy.u(interfaceC0347Li, "key");
        if (!(interfaceC0347Li instanceof C0424Oi)) {
            if (H3.t == interfaceC0347Li) {
                return this;
            }
            return null;
        }
        C0424Oi c0424Oi = (C0424Oi) interfaceC0347Li;
        InterfaceC0347Li key = getKey();
        AbstractC0155Dy.u(key, "key");
        if (key != c0424Oi && c0424Oi.b != key) {
            return null;
        }
        InterfaceC0321Ki interfaceC0321Ki = (InterfaceC0321Ki) c0424Oi.f889a.invoke(this);
        if (interfaceC0321Ki instanceof InterfaceC0321Ki) {
            return interfaceC0321Ki;
        }
        return null;
    }

    @Override // a.AbstractC1897p, a.InterfaceC0372Mi
    public final InterfaceC0372Mi minusKey(InterfaceC0347Li interfaceC0347Li) {
        AbstractC0155Dy.u(interfaceC0347Li, "key");
        boolean z = interfaceC0347Li instanceof C0424Oi;
        C0953cp c0953cp = C0953cp.f1684a;
        if (z) {
            C0424Oi c0424Oi = (C0424Oi) interfaceC0347Li;
            InterfaceC0347Li key = getKey();
            AbstractC0155Dy.u(key, "key");
            if ((key == c0424Oi || c0424Oi.b == key) && ((InterfaceC0321Ki) c0424Oi.f889a.invoke(this)) != null) {
                return c0953cp;
            }
        } else if (H3.t == interfaceC0347Li) {
            return c0953cp;
        }
        return this;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC2504wk.z(this);
    }
}
