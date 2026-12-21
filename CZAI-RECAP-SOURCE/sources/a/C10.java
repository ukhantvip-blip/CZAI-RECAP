package a;

/* JADX INFO: loaded from: classes.dex */
public final class C10 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f221a;
    public final boolean b;
    public final C1672m4 c;
    public InterfaceC1028dm d;

    public C10(boolean z, InterfaceC1028dm interfaceC1028dm, D10 d10, InterfaceC0721Zt interfaceC0721Zt, boolean z2) {
        this.f221a = z;
        this.b = z2;
        if (z && d10 == D10.c) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.".toString());
        }
        if (z2 && d10 == D10.f276a) {
            throw new IllegalArgumentException("The initial value must not be set to Hidden if skipHiddenState is set to true.".toString());
        }
        C1439j40 c1439j40 = S3.f1081a;
        this.c = new C1672m4(d10, new C1847oH(this, 1), new HO(this, 11), interfaceC0721Zt);
        this.d = interfaceC1028dm;
    }

    public static Object a(C10 c10, D10 d10, InterfaceC1567ki interfaceC1567ki) {
        Object objN = Cf0.n(c10.c, d10, c10.c.j.d(), interfaceC1567ki);
        return objN == EnumC0684Yi.f1459a ? objN : C2258tb0.f2566a;
    }

    public final Object b(InterfaceC1567ki interfaceC1567ki) {
        if (!(!this.b)) {
            throw new IllegalStateException("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.".toString());
        }
        Object objA = a(this, D10.f276a, interfaceC1567ki);
        return objA == EnumC0684Yi.f1459a ? objA : C2258tb0.f2566a;
    }

    public final boolean c() {
        return this.c.f.getValue() != D10.f276a;
    }

    public final Object d(InterfaceC1567ki interfaceC1567ki) {
        if (!(!this.f221a)) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.".toString());
        }
        Object objA = a(this, D10.c, interfaceC1567ki);
        return objA == EnumC0684Yi.f1459a ? objA : C2258tb0.f2566a;
    }
}
