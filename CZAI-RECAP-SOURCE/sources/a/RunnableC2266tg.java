package a;

import com.recapai.app.MainActivity;

/* JADX INFO: renamed from: a.tg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2266tg implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2574a;
    public final /* synthetic */ AbstractActivityC0267Ig b;

    public /* synthetic */ RunnableC2266tg(MainActivity mainActivity, int i) {
        this.f2574a = i;
        this.b = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2574a) {
            case 0:
                AbstractActivityC0267Ig abstractActivityC0267Ig = this.b;
                AbstractC0155Dy.u(abstractActivityC0267Ig, "this$0");
                abstractActivityC0267Ig.invalidateMenu();
                return;
            default:
                AbstractActivityC0267Ig abstractActivityC0267Ig2 = this.b;
                AbstractC0155Dy.u(abstractActivityC0267Ig2, "this$0");
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e) {
                    if (!AbstractC0155Dy.n(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e;
                    }
                    return;
                } catch (NullPointerException e2) {
                    if (!AbstractC0155Dy.n(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e2;
                    }
                    return;
                }
        }
    }
}
