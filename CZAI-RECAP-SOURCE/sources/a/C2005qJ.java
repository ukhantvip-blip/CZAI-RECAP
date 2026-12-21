package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: a.qJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2005qJ extends PA implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2387a;
    public final /* synthetic */ C2160sJ b;
    public final /* synthetic */ C2082rJ c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2005qJ(C2160sJ c2160sJ, C2082rJ c2082rJ, int i) {
        super(1);
        this.f2387a = i;
        this.b = c2160sJ;
        this.c = c2082rJ;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f2387a) {
            case 0:
                this.b.f(this.c.b);
                break;
            default:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C2160sJ.h;
                C2082rJ c2082rJ = this.c;
                Object obj2 = c2082rJ.b;
                C2160sJ c2160sJ = this.b;
                atomicReferenceFieldUpdater.set(c2160sJ, obj2);
                c2160sJ.f(c2082rJ.b);
                break;
        }
        return C2258tb0.f2566a;
    }
}
