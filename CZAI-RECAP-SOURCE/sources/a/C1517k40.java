package a;

/* JADX INFO: renamed from: a.k40, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1517k40 implements InterfaceC1567ki, InterfaceC0710Zi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1567ki f2047a;
    public final InterfaceC0372Mi b;

    public C1517k40(InterfaceC1567ki interfaceC1567ki, InterfaceC0372Mi interfaceC0372Mi) {
        this.f2047a = interfaceC1567ki;
        this.b = interfaceC0372Mi;
    }

    @Override // a.InterfaceC0710Zi
    public final InterfaceC0710Zi getCallerFrame() {
        InterfaceC1567ki interfaceC1567ki = this.f2047a;
        if (interfaceC1567ki instanceof InterfaceC0710Zi) {
            return (InterfaceC0710Zi) interfaceC1567ki;
        }
        return null;
    }

    @Override // a.InterfaceC1567ki
    public final InterfaceC0372Mi getContext() {
        return this.b;
    }

    @Override // a.InterfaceC1567ki
    public final void resumeWith(Object obj) {
        this.f2047a.resumeWith(obj);
    }
}
