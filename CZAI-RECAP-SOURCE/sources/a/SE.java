package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public class SE {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f1097a = AtomicReferenceFieldUpdater.newUpdater(SE.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new UE(8, false);

    public final boolean a(Object obj) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1097a;
            UE ue = (UE) atomicReferenceFieldUpdater.get(this);
            int iA = ue.a(obj);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                UE ueC = ue.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, ue, ueC) && atomicReferenceFieldUpdater.get(this) == ue) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1097a;
            UE ue = (UE) atomicReferenceFieldUpdater.get(this);
            if (ue.b()) {
                return;
            }
            UE ueC = ue.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, ue, ueC) && atomicReferenceFieldUpdater.get(this) == ue) {
            }
        }
    }

    public final int c() {
        UE ue = (UE) f1097a.get(this);
        ue.getClass();
        long j = UE.f.get(ue);
        return (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j))) & 1073741823;
    }

    public final Object d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1097a;
            UE ue = (UE) atomicReferenceFieldUpdater.get(this);
            Object objD = ue.d();
            if (objD != UE.g) {
                return objD;
            }
            UE ueC = ue.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, ue, ueC) && atomicReferenceFieldUpdater.get(this) == ue) {
            }
        }
    }
}
