package a;

/* JADX INFO: loaded from: classes.dex */
public final class N8 implements P8, R8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f804a;
    public final float b;

    public N8(int i) {
        this.f804a = i;
        switch (i) {
            case 1:
                this.b = 0;
                break;
            case 2:
                this.b = 0;
                break;
            case 3:
                this.b = 0;
                break;
            default:
                this.b = 0;
                break;
        }
    }

    @Override // a.P8, a.R8
    public final float a() {
        switch (this.f804a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.b;
    }

    @Override // a.P8
    public final void b(InterfaceC1028dm interfaceC1028dm, int i, int[] iArr, YA ya, int[] iArr2) {
        switch (this.f804a) {
            case 0:
                if (ya != YA.f1432a) {
                    S8.a(i, iArr, iArr2, true);
                } else {
                    S8.a(i, iArr, iArr2, false);
                }
                break;
            case 1:
                if (ya != YA.f1432a) {
                    S8.d(i, iArr, iArr2, true);
                } else {
                    S8.d(i, iArr, iArr2, false);
                }
                break;
            case 2:
                if (ya != YA.f1432a) {
                    S8.e(i, iArr, iArr2, true);
                } else {
                    S8.e(i, iArr, iArr2, false);
                }
                break;
            default:
                if (ya != YA.f1432a) {
                    S8.f(i, iArr, iArr2, true);
                } else {
                    S8.f(i, iArr, iArr2, false);
                }
                break;
        }
    }

    @Override // a.R8
    public final void g(InterfaceC1028dm interfaceC1028dm, int i, int[] iArr, int[] iArr2) {
        switch (this.f804a) {
            case 0:
                S8.a(i, iArr, iArr2, false);
                break;
            case 1:
                S8.d(i, iArr, iArr2, false);
                break;
            case 2:
                S8.e(i, iArr, iArr2, false);
                break;
            default:
                S8.f(i, iArr, iArr2, false);
                break;
        }
    }

    public final String toString() {
        switch (this.f804a) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            default:
                return "Arrangement#SpaceEvenly";
        }
    }
}
