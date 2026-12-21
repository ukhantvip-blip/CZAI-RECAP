package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: a.Hh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0242Hh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f522a = AtomicReferenceFieldUpdater.newUpdater(AbstractC0242Hh.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(AbstractC0242Hh.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC0242Hh(AbstractC0242Hh abstractC0242Hh) {
        this._prev$volatile = abstractC0242Hh;
    }

    public final void b() {
        b.set(this, null);
    }

    public final AbstractC0242Hh c() {
        Object obj = f522a.get(this);
        if (obj == AbstractC1768nG.b) {
            return null;
        }
        return (AbstractC0242Hh) obj;
    }

    public abstract boolean d();

    public final void e() {
        AbstractC0242Hh abstractC0242HhC;
        if (c() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            AbstractC0242Hh abstractC0242Hh = (AbstractC0242Hh) atomicReferenceFieldUpdater.get(this);
            while (abstractC0242Hh != null && abstractC0242Hh.d()) {
                abstractC0242Hh = (AbstractC0242Hh) atomicReferenceFieldUpdater.get(abstractC0242Hh);
            }
            AbstractC0242Hh abstractC0242HhC2 = c();
            AbstractC0155Dy.r(abstractC0242HhC2);
            while (abstractC0242HhC2.d() && (abstractC0242HhC = abstractC0242HhC2.c()) != null) {
                abstractC0242HhC2 = abstractC0242HhC;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(abstractC0242HhC2);
                AbstractC0242Hh abstractC0242Hh2 = ((AbstractC0242Hh) obj) == null ? null : abstractC0242Hh;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC0242HhC2, obj, abstractC0242Hh2)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(abstractC0242HhC2) != obj) {
                    }
                }
            }
            if (abstractC0242Hh != null) {
                f522a.set(abstractC0242Hh, abstractC0242HhC2);
            }
            if (!abstractC0242HhC2.d() || abstractC0242HhC2.c() == null) {
                if (abstractC0242Hh == null || !abstractC0242Hh.d()) {
                    return;
                }
            }
        }
    }
}
