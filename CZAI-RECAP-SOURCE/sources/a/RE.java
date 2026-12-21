package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public class RE {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f1037a = AtomicReferenceFieldUpdater.newUpdater(RE.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(RE.class, Object.class, "_prev$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(RE.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    public final RE d() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = b;
            RE re = (RE) atomicReferenceFieldUpdater2.get(this);
            RE re2 = re;
            while (true) {
                RE re3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = f1037a;
                    obj = atomicReferenceFieldUpdater.get(re2);
                    if (obj == this) {
                        if (re == re2) {
                            return re2;
                        }
                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, re, re2)) {
                            if (atomicReferenceFieldUpdater2.get(this) != re) {
                                break;
                            }
                        }
                        return re2;
                    }
                    if (h()) {
                        return null;
                    }
                    if (obj == null) {
                        return re2;
                    }
                    if (obj instanceof MM) {
                        ((MM) obj).a(re2);
                        break;
                    }
                    if (!(obj instanceof C1317hV)) {
                        AbstractC0155Dy.s(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        re3 = re2;
                        re2 = (RE) obj;
                    } else {
                        if (re3 != null) {
                            break;
                        }
                        re2 = (RE) atomicReferenceFieldUpdater2.get(re2);
                    }
                }
                RE re4 = ((C1317hV) obj).f1910a;
                while (!atomicReferenceFieldUpdater.compareAndSet(re3, re2, re4)) {
                    if (atomicReferenceFieldUpdater.get(re3) != re2) {
                        break;
                    }
                }
                re2 = re3;
            }
        }
    }

    public final void e(RE re) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            RE re2 = (RE) atomicReferenceFieldUpdater.get(re);
            if (f() != re) {
                return;
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(re, re2, this)) {
                    if (h()) {
                        re.d();
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(re) == re2);
        }
    }

    public final Object f() {
        while (true) {
            Object obj = f1037a.get(this);
            if (!(obj instanceof MM)) {
                return obj;
            }
            ((MM) obj).a(this);
        }
    }

    public final RE g() {
        RE re;
        Object objF = f();
        C1317hV c1317hV = objF instanceof C1317hV ? (C1317hV) objF : null;
        if (c1317hV != null && (re = c1317hV.f1910a) != null) {
            return re;
        }
        AbstractC0155Dy.s(objF, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (RE) objF;
    }

    public boolean h() {
        return f() instanceof C1317hV;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i = 3;
        sb.append(new SB(1, i, AbstractC2504wk.class, this, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;"));
        sb.append('@');
        sb.append(AbstractC2504wk.z(this));
        return sb.toString();
    }
}
