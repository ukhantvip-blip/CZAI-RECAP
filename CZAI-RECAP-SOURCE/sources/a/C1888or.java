package a;

import java.util.Iterator;

/* JADX INFO: renamed from: a.or, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1888or implements InterfaceC2132s00 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2132s00 f2308a;
    public final boolean b;
    public final InterfaceC0721Zt c;

    public C1888or(InterfaceC2132s00 interfaceC2132s00, boolean z, InterfaceC0721Zt interfaceC0721Zt) {
        AbstractC0155Dy.u(interfaceC0721Zt, "predicate");
        this.f2308a = interfaceC2132s00;
        this.b = z;
        this.c = interfaceC0721Zt;
    }

    @Override // a.InterfaceC2132s00
    public final Iterator iterator() {
        return new C1810nr(this);
    }
}
