package a;

import java.util.Map;

/* JADX INFO: renamed from: a.Um, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0584Um implements VX {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0695Yt f1247a;
    public final /* synthetic */ VX b;

    public C0584Um(WX wx, C0113Ci c0113Ci) {
        this.f1247a = c0113Ci;
        this.b = wx;
    }

    @Override // a.VX
    public final UX a(String str, InterfaceC0695Yt interfaceC0695Yt) {
        return this.b.a(str, interfaceC0695Yt);
    }

    @Override // a.VX
    public final boolean b(Object obj) {
        return this.b.b(obj);
    }

    @Override // a.VX
    public final Map c() {
        return this.b.c();
    }

    @Override // a.VX
    public final Object d(String str) {
        return this.b.d(str);
    }
}
