package a;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: a.Mh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0371Mh implements InterfaceC2132s00 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f779a;

    public C0371Mh(InterfaceC2132s00 interfaceC2132s00) {
        this.f779a = new AtomicReference(interfaceC2132s00);
    }

    @Override // a.InterfaceC2132s00
    public final Iterator iterator() {
        InterfaceC2132s00 interfaceC2132s00 = (InterfaceC2132s00) this.f779a.getAndSet(null);
        if (interfaceC2132s00 != null) {
            return interfaceC2132s00.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
