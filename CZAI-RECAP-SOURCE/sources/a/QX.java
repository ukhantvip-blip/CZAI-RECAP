package a;

/* JADX INFO: loaded from: classes.dex */
public final class QX implements InterfaceC1006dV {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC1552kY f993a;
    public VX b;
    public String c;
    public Object d;
    public Object[] e;
    public UX f;
    public final HO g = new HO(this, 4);

    public QX(InterfaceC1552kY interfaceC1552kY, VX vx, String str, Object obj, Object[] objArr) {
        this.f993a = interfaceC1552kY;
        this.b = vx;
        this.c = str;
        this.d = obj;
        this.e = objArr;
    }

    @Override // a.InterfaceC1006dV
    public final void a() {
        d();
    }

    @Override // a.InterfaceC1006dV
    public final void b() {
        UX ux = this.f;
        if (ux != null) {
            ((G8) ux).I();
        }
    }

    @Override // a.InterfaceC1006dV
    public final void c() {
        UX ux = this.f;
        if (ux != null) {
            ((G8) ux).I();
        }
    }

    public final void d() {
        String str;
        VX vx = this.b;
        if (this.f != null) {
            throw new IllegalArgumentException(("entry(" + this.f + ") is not null").toString());
        }
        if (vx != null) {
            HO ho = this.g;
            Object objInvoke = ho.invoke();
            if (objInvoke == null || vx.b(objInvoke)) {
                this.f = vx.a(this.c, ho);
                return;
            }
            if (objInvoke instanceof InterfaceC2528x30) {
                InterfaceC2528x30 interfaceC2528x30 = (InterfaceC2528x30) objInvoke;
                if (interfaceC2528x30.a() == H3.E || interfaceC2528x30.a() == H3.W || interfaceC2528x30.a() == H3.L) {
                    str = "MutableState containing " + interfaceC2528x30.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    str = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                str = objInvoke + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
            }
            throw new IllegalArgumentException(str);
        }
    }
}
