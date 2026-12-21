package a;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: a.vO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2399vO implements InterfaceC2235tG {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f2669a;
    public final int b;
    public final int c;
    public final int d;
    public final EnumC2242tN e;
    public final int f;
    public final int g;
    public final int h;
    public final C2391vG i;
    public final C2391vG j;
    public float k;
    public int l;
    public boolean m;
    public final boolean n;
    public final /* synthetic */ InterfaceC2235tG o;

    public C2399vO(List list, int i, int i2, int i3, int i4, int i5, int i6, C2391vG c2391vG, C2391vG c2391vG2, float f, int i7, boolean z, InterfaceC2235tG interfaceC2235tG, boolean z2) {
        EnumC2242tN enumC2242tN = EnumC2242tN.b;
        this.f2669a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = enumC2242tN;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = c2391vG;
        this.j = c2391vG2;
        this.k = f;
        this.l = i7;
        this.m = z;
        this.n = z2;
        this.o = interfaceC2235tG;
    }

    @Override // a.InterfaceC2235tG
    public final int a() {
        return this.o.a();
    }

    @Override // a.InterfaceC2235tG
    public final void b() {
        this.o.b();
    }

    @Override // a.InterfaceC2235tG
    public final Map c() {
        return this.o.c();
    }

    @Override // a.InterfaceC2235tG
    public final int getHeight() {
        return this.o.getHeight();
    }
}
