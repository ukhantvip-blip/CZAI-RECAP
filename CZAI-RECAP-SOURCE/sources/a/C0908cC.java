package a;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: a.cC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0908cC implements InterfaceC2235tG {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1064eC f1650a;
    public int b;
    public boolean c;
    public float d;
    public final boolean e;
    public final List f;
    public final int g;
    public final int h;
    public final int i;
    public final EnumC2242tN j;
    public final /* synthetic */ InterfaceC2235tG k;

    public C0908cC(C1064eC c1064eC, int i, boolean z, float f, InterfaceC2235tG interfaceC2235tG, boolean z2, List list, int i2, int i3, int i4, EnumC2242tN enumC2242tN, int i5) {
        this.f1650a = c1064eC;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = z2;
        this.f = list;
        this.g = i2;
        this.h = i3;
        this.i = i4;
        this.j = enumC2242tN;
        this.k = interfaceC2235tG;
    }

    @Override // a.InterfaceC2235tG
    public final int a() {
        return this.k.a();
    }

    @Override // a.InterfaceC2235tG
    public final void b() {
        this.k.b();
    }

    @Override // a.InterfaceC2235tG
    public final Map c() {
        return this.k.c();
    }

    @Override // a.InterfaceC2235tG
    public final int getHeight() {
        return this.k.getHeight();
    }
}
