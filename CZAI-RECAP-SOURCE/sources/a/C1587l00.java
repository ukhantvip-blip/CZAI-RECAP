package a;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: a.l00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1587l00 extends AbstractC2332uZ {
    public final /* synthetic */ AtomicReferenceArray e;

    public C1587l00(long j, C1587l00 c1587l00, int i) {
        super(j, c1587l00, i);
        this.e = new AtomicReferenceArray(AbstractC1509k00.f);
    }

    @Override // a.AbstractC2332uZ
    public final int g() {
        return AbstractC1509k00.f;
    }

    @Override // a.AbstractC2332uZ
    public final void h(int i, InterfaceC0372Mi interfaceC0372Mi) {
        this.e.set(i, AbstractC1509k00.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.c + ", hashCode=" + hashCode() + ']';
    }
}
