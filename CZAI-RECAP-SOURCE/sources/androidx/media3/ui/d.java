package androidx.media3.ui;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3035a;
    public final /* synthetic */ PlayerControlViewLayoutManager b;

    public /* synthetic */ d(PlayerControlViewLayoutManager playerControlViewLayoutManager, int i) {
        this.f3035a = i;
        this.b = playerControlViewLayoutManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3035a) {
            case 0:
                this.b.updateLayoutForSizeChange();
                break;
            case 1:
                this.b.onLayoutWidthChanged();
                break;
            case 2:
                this.b.showAllBars();
                break;
            case 3:
                this.b.hideAllBars();
                break;
            case 4:
                this.b.hideProgressBar();
                break;
            case 5:
                this.b.hideMainBar();
                break;
            default:
                this.b.hideController();
                break;
        }
    }
}
