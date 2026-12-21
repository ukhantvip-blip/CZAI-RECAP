package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: a.li, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1645li extends AbstractC1632la {
    private final InterfaceC0372Mi _context;
    private transient InterfaceC1567ki<Object> intercepted;

    public AbstractC1645li(InterfaceC1567ki interfaceC1567ki, InterfaceC0372Mi interfaceC0372Mi) {
        super(interfaceC1567ki);
        this._context = interfaceC0372Mi;
    }

    @Override // a.InterfaceC1567ki
    public InterfaceC0372Mi getContext() {
        InterfaceC0372Mi interfaceC0372Mi = this._context;
        AbstractC0155Dy.r(interfaceC0372Mi);
        return interfaceC0372Mi;
    }

    public final InterfaceC1567ki<Object> intercepted() {
        InterfaceC1567ki<Object> c0247Hm = this.intercepted;
        if (c0247Hm == null) {
            InterfaceC1723mi interfaceC1723mi = (InterfaceC1723mi) getContext().get(H3.t);
            c0247Hm = interfaceC1723mi != null ? new C0247Hm((AbstractC0450Pi) interfaceC1723mi, this) : this;
            this.intercepted = c0247Hm;
        }
        return c0247Hm;
    }

    @Override // a.AbstractC1632la
    public void releaseIntercepted() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC1567ki<Object> interfaceC1567ki = this.intercepted;
        if (interfaceC1567ki != null && interfaceC1567ki != this) {
            InterfaceC0321Ki interfaceC0321Ki = getContext().get(H3.t);
            AbstractC0155Dy.r(interfaceC0321Ki);
            C0247Hm c0247Hm = (C0247Hm) interfaceC1567ki;
            do {
                atomicReferenceFieldUpdater = C0247Hm.h;
            } while (atomicReferenceFieldUpdater.get(c0247Hm) == AbstractC0129Cy.d);
            Object obj = atomicReferenceFieldUpdater.get(c0247Hm);
            C1094ed c1094ed = obj instanceof C1094ed ? (C1094ed) obj : null;
            if (c1094ed != null) {
                c1094ed.n();
            }
        }
        this.intercepted = C1799ng.b;
    }

    public AbstractC1645li(InterfaceC1567ki interfaceC1567ki) {
        this(interfaceC1567ki, interfaceC1567ki != null ? interfaceC1567ki.getContext() : null);
    }
}
