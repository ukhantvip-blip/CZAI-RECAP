package a;

/* JADX INFO: renamed from: a.uu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2358uu implements TG, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2670yu f2637a;
    public AbstractC2670yu b;

    public AbstractC2358uu(AbstractC2670yu abstractC2670yu) {
        this.f2637a = abstractC2670yu;
        if (abstractC2670yu.p()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.b = abstractC2670yu.t();
    }

    public static void h(Object obj, Object obj2) {
        C1004dT c1004dT = C1004dT.c;
        c1004dT.getClass();
        c1004dT.a(obj.getClass()).a(obj, obj2);
    }

    public final AbstractC2670yu b() {
        AbstractC2670yu abstractC2670yuD = d();
        abstractC2670yuD.getClass();
        if (AbstractC2670yu.o(abstractC2670yuD, true)) {
            return abstractC2670yuD;
        }
        throw new C2025qb0();
    }

    public /* bridge */ AbstractC2670yu c() {
        return d();
    }

    public final AbstractC2670yu d() {
        if (!this.b.p()) {
            return this.b;
        }
        this.b.q();
        return this.b;
    }

    public final AbstractC2358uu e() {
        AbstractC2358uu abstractC2358uuS = this.f2637a.d();
        abstractC2358uuS.b = d();
        return abstractC2358uuS;
    }

    public final void f() {
        if (this.b.p()) {
            return;
        }
        AbstractC2670yu abstractC2670yuT = this.f2637a.t();
        h(abstractC2670yuT, this.b);
        this.b = abstractC2670yuT;
    }

    public final void g(AbstractC2670yu abstractC2670yu) {
        if (this.f2637a.equals(abstractC2670yu)) {
            return;
        }
        f();
        h(this.b, abstractC2670yu);
    }
}
