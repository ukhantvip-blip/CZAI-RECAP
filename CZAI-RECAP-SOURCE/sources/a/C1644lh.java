package a;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: a.lh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1644lh extends AbstractC2111rh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2138a;
    public final boolean b;
    public final boolean c;
    public HashSet d;
    public final LinkedHashSet e = new LinkedHashSet();
    public final C1311hP f = AbstractC0673Xx.O(XP.d, H3.L);
    public final /* synthetic */ C1800nh g;

    public C1644lh(C1800nh c1800nh, int i, boolean z, boolean z2, C0060Ah c0060Ah) {
        this.g = c1800nh;
        this.f2138a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // a.AbstractC2111rh
    public final void a(C2345uh c2345uh, C0319Kg c0319Kg) {
        this.g.b.a(c2345uh, c0319Kg);
    }

    @Override // a.AbstractC2111rh
    public final void b() {
        this.g.z--;
    }

    @Override // a.AbstractC2111rh
    public final boolean c() {
        return this.b;
    }

    @Override // a.AbstractC2111rh
    public final boolean d() {
        return this.c;
    }

    @Override // a.AbstractC2111rh
    public final YP e() {
        return (YP) this.f.getValue();
    }

    @Override // a.AbstractC2111rh
    public final int f() {
        return this.f2138a;
    }

    @Override // a.AbstractC2111rh
    public final InterfaceC0372Mi g() {
        return this.g.b.g();
    }

    @Override // a.AbstractC2111rh
    public final void h(C2345uh c2345uh) {
        C1800nh c1800nh = this.g;
        c1800nh.b.h(c1800nh.g);
        c1800nh.b.h(c2345uh);
    }

    @Override // a.AbstractC2111rh
    public final AbstractC1148fI i(AbstractC1226gI abstractC1226gI) {
        return this.g.b.i(abstractC1226gI);
    }

    @Override // a.AbstractC2111rh
    public final void j(Set set) {
        HashSet hashSet = this.d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // a.AbstractC2111rh
    public final void k(C1800nh c1800nh) {
        this.e.add(c1800nh);
    }

    @Override // a.AbstractC2111rh
    public final void l(C2345uh c2345uh) {
        this.g.b.l(c2345uh);
    }

    @Override // a.AbstractC2111rh
    public final void m() {
        this.g.z++;
    }

    @Override // a.AbstractC2111rh
    public final void n(InterfaceC1411ih interfaceC1411ih) {
        HashSet<Set> hashSet = this.d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                AbstractC0155Dy.s(interfaceC1411ih, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                set.remove(((C1800nh) interfaceC1411ih).c);
            }
        }
        Ua0.i(this.e).remove(interfaceC1411ih);
    }

    @Override // a.AbstractC2111rh
    public final void o(C2345uh c2345uh) {
        this.g.b.o(c2345uh);
    }

    public final void p() {
        LinkedHashSet<C1800nh> linkedHashSet = this.e;
        if (!linkedHashSet.isEmpty()) {
            HashSet hashSet = this.d;
            if (hashSet != null) {
                for (C1800nh c1800nh : linkedHashSet) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((Set) it.next()).remove(c1800nh.c);
                    }
                }
            }
            linkedHashSet.clear();
        }
    }
}
