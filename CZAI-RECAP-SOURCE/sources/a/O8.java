package a;

/* JADX INFO: loaded from: classes.dex */
public final class O8 implements P8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f858a;

    @Override // a.P8
    public final void b(InterfaceC1028dm interfaceC1028dm, int i, int[] iArr, YA ya, int[] iArr2) {
        switch (this.f858a) {
            case 0:
                if (ya != YA.f1432a) {
                    S8.b(iArr, iArr2, true);
                } else {
                    S8.c(i, iArr, iArr2, false);
                }
                break;
            default:
                if (ya != YA.f1432a) {
                    S8.c(i, iArr, iArr2, true);
                } else {
                    S8.b(iArr, iArr2, false);
                }
                break;
        }
    }

    public final String toString() {
        switch (this.f858a) {
            case 0:
                return "Arrangement#End";
            default:
                return "Arrangement#Start";
        }
    }
}
