package a;

/* JADX INFO: loaded from: classes.dex */
public final class VC implements UC {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1271a;
    public final long b;
    public InterfaceC2610y50 c;
    public boolean d;

    public VC(int i, long j) {
        this.f1271a = i;
        this.b = j;
    }

    @Override // a.UC
    public final void cancel() {
        if (this.d) {
            return;
        }
        this.d = true;
        InterfaceC2610y50 interfaceC2610y50 = this.c;
        if (interfaceC2610y50 != null) {
            interfaceC2610y50.dispose();
        }
        this.c = null;
    }
}
