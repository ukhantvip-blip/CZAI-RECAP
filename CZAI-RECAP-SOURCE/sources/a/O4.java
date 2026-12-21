package a;

import android.os.SystemClock;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public final class O4 extends PA implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f851a;
    public final /* synthetic */ R4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O4(R4 r4, int i) {
        super(0);
        this.f851a = i;
        this.b = r4;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        int actionMasked;
        switch (this.f851a) {
            case 0:
                R4 r4 = this.b;
                MotionEvent motionEvent = r4.s0;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    r4.t0 = SystemClock.uptimeMillis();
                    r4.post(r4.w0);
                }
                return C2258tb0.f2566a;
            default:
                return this.b.get_viewTreeOwners();
        }
    }
}
