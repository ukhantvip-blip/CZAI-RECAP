package a;

import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class L6 implements InterfaceC1717md0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewConfiguration f693a;

    public L6(ViewConfiguration viewConfiguration) {
        this.f693a = viewConfiguration;
    }

    @Override // a.InterfaceC1717md0
    public final float a() {
        return this.f693a.getScaledMaximumFlingVelocity();
    }

    @Override // a.InterfaceC1717md0
    public final long b() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // a.InterfaceC1717md0
    public final long c() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // a.InterfaceC1717md0
    public final float d() {
        return this.f693a.getScaledTouchSlop();
    }
}
