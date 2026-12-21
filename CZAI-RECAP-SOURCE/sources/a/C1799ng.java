package a;

/* JADX INFO: renamed from: a.ng, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1799ng implements InterfaceC1567ki {
    public static final C1799ng b = new C1799ng(0);
    public static final C1799ng c = new C1799ng(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2248a;

    public /* synthetic */ C1799ng(int i) {
        this.f2248a = i;
    }

    private final void a(Object obj) {
    }

    @Override // a.InterfaceC1567ki
    public final InterfaceC0372Mi getContext() {
        switch (this.f2248a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete".toString());
            default:
                return C0953cp.f1684a;
        }
    }

    @Override // a.InterfaceC1567ki
    public final void resumeWith(Object obj) {
        switch (this.f2248a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete".toString());
            default:
                return;
        }
    }

    public String toString() {
        switch (this.f2248a) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }
}
