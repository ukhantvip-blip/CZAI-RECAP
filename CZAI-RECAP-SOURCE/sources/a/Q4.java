package a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f966a;
    public final /* synthetic */ InterfaceC0695Yt b;

    public /* synthetic */ Q4(InterfaceC0695Yt interfaceC0695Yt, int i) {
        this.f966a = i;
        this.b = interfaceC0695Yt;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f966a) {
            case 0:
                this.b.invoke();
                break;
            case 1:
                this.b.invoke();
                break;
            case 2:
                this.b.invoke();
                break;
            default:
                this.b.invoke();
                break;
        }
    }
}
