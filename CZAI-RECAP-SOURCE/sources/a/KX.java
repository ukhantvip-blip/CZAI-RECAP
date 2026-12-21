package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class KX implements InterfaceC1567ki, InterfaceC0710Zi {
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(KX.class, Object.class, "result");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1567ki f665a;
    private volatile Object result;

    public KX(InterfaceC1567ki interfaceC1567ki, Object obj) {
        this.f665a = interfaceC1567ki;
        this.result = obj;
    }

    public final Object a() throws Throwable {
        Object obj = this.result;
        EnumC0684Yi enumC0684Yi = EnumC0684Yi.b;
        if (obj == enumC0684Yi) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            EnumC0684Yi enumC0684Yi2 = EnumC0684Yi.f1459a;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, enumC0684Yi, enumC0684Yi2)) {
                if (atomicReferenceFieldUpdater.get(this) != enumC0684Yi) {
                    obj = this.result;
                }
            }
            return EnumC0684Yi.f1459a;
        }
        if (obj == EnumC0684Yi.c) {
            return EnumC0684Yi.f1459a;
        }
        if (obj instanceof C2719zW) {
            throw ((C2719zW) obj).f2898a;
        }
        return obj;
    }

    @Override // a.InterfaceC0710Zi
    public final InterfaceC0710Zi getCallerFrame() {
        InterfaceC1567ki interfaceC1567ki = this.f665a;
        if (interfaceC1567ki instanceof InterfaceC0710Zi) {
            return (InterfaceC0710Zi) interfaceC1567ki;
        }
        return null;
    }

    @Override // a.InterfaceC1567ki
    public final InterfaceC0372Mi getContext() {
        return this.f665a.getContext();
    }

    @Override // a.InterfaceC1567ki
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            EnumC0684Yi enumC0684Yi = EnumC0684Yi.b;
            if (obj2 == enumC0684Yi) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, enumC0684Yi, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != enumC0684Yi) {
                    }
                }
                return;
            }
            EnumC0684Yi enumC0684Yi2 = EnumC0684Yi.f1459a;
            if (obj2 != enumC0684Yi2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = b;
            EnumC0684Yi enumC0684Yi3 = EnumC0684Yi.c;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, enumC0684Yi2, enumC0684Yi3)) {
                    this.f665a.resumeWith(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater2.get(this) == enumC0684Yi2);
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f665a;
    }
}
