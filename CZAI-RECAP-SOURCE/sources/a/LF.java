package a;

import com.recapai.app.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LF implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f704a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ LF(MainActivity mainActivity, int i) {
        this.f704a = i;
        this.b = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f704a) {
            case 0:
                MainActivity.onResume$lambda$9$lambda$8(this.b);
                break;
            case 1:
                MainActivity.onResume$lambda$7(this.b);
                break;
            default:
                MainActivity.onResume$lambda$9(this.b);
                break;
        }
    }
}
