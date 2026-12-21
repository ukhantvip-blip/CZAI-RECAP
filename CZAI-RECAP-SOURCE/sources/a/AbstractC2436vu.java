package a;

/* JADX INFO: renamed from: a.vu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2436vu implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2748zu f2697a;
    public AbstractC2748zu b;

    public AbstractC2436vu(AbstractC2748zu abstractC2748zu) {
        this.f2697a = abstractC2748zu;
        if (abstractC2748zu.j()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.b = abstractC2748zu.l();
    }

    public final AbstractC2748zu a() {
        AbstractC2748zu abstractC2748zuB = b();
        abstractC2748zuB.getClass();
        if (AbstractC2748zu.i(abstractC2748zuB, true)) {
            return abstractC2748zuB;
        }
        throw new C2102rb0();
    }

    public final AbstractC2748zu b() {
        if (!this.b.j()) {
            return this.b;
        }
        AbstractC2748zu abstractC2748zu = this.b;
        abstractC2748zu.getClass();
        C1081eT c1081eT = C1081eT.c;
        c1081eT.getClass();
        c1081eT.a(abstractC2748zu.getClass()).b(abstractC2748zu);
        abstractC2748zu.k();
        return this.b;
    }

    public final void c() {
        if (this.b.j()) {
            return;
        }
        AbstractC2748zu abstractC2748zuL = this.f2697a.l();
        AbstractC2748zu abstractC2748zu = this.b;
        C1081eT c1081eT = C1081eT.c;
        c1081eT.getClass();
        c1081eT.a(abstractC2748zuL.getClass()).a(abstractC2748zuL, abstractC2748zu);
        this.b = abstractC2748zuL;
    }

    public final Object clone() {
        AbstractC2436vu abstractC2436vu = (AbstractC2436vu) this.f2697a.f(5);
        abstractC2436vu.b = b();
        return abstractC2436vu;
    }
}
