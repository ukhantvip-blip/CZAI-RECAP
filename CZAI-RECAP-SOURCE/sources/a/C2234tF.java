package a;

import java.util.Map;

/* JADX INFO: renamed from: a.tF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2234tF implements InterfaceC2235tG {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2549a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ InterfaceC0721Zt d;
    public final /* synthetic */ AbstractC2312uF e;

    public C2234tF(int i, int i2, Map map, InterfaceC0721Zt interfaceC0721Zt, AbstractC2312uF abstractC2312uF) {
        this.f2549a = i;
        this.b = i2;
        this.c = map;
        this.d = interfaceC0721Zt;
        this.e = abstractC2312uF;
    }

    @Override // a.InterfaceC2235tG
    public final int a() {
        return this.f2549a;
    }

    @Override // a.InterfaceC2235tG
    public final void b() {
        this.d.invoke(this.e.h);
    }

    @Override // a.InterfaceC2235tG
    public final Map c() {
        return this.c;
    }

    @Override // a.InterfaceC2235tG
    public final int getHeight() {
        return this.b;
    }
}
