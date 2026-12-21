package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: a.jz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1506jz extends C2285tz {
    public final boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1506jz(InterfaceC1274gz interfaceC1274gz) {
        super(true);
        boolean z = true;
        V(interfaceC1274gz);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C2285tz.b;
        InterfaceC0627Wd interfaceC0627Wd = (InterfaceC0627Wd) atomicReferenceFieldUpdater.get(this);
        C0653Xd c0653Xd = interfaceC0627Wd instanceof C0653Xd ? (C0653Xd) interfaceC0627Wd : null;
        if (c0653Xd == null) {
            z = false;
            break;
        }
        C2285tz c2285tzI = c0653Xd.i();
        while (!c2285tzI.O()) {
            InterfaceC0627Wd interfaceC0627Wd2 = (InterfaceC0627Wd) atomicReferenceFieldUpdater.get(c2285tzI);
            C0653Xd c0653Xd2 = interfaceC0627Wd2 instanceof C0653Xd ? (C0653Xd) interfaceC0627Wd2 : null;
            if (c0653Xd2 == null) {
                z = false;
                break;
            }
            c2285tzI = c0653Xd2.i();
        }
        this.c = z;
    }

    @Override // a.C2285tz
    public final boolean O() {
        return this.c;
    }

    @Override // a.C2285tz
    public final boolean Q() {
        return true;
    }
}
