package a;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class X9 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(X9.class, "notCompletedCount$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0479Ql[] f1378a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public X9(InterfaceC0479Ql[] interfaceC0479QlArr) {
        this.f1378a = interfaceC0479QlArr;
        this.notCompletedCount$volatile = interfaceC0479QlArr.length;
    }
}
