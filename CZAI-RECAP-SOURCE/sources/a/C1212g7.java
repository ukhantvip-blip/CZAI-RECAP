package a;

/* JADX INFO: renamed from: a.g7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1212g7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ta0 f1852a;
    public final Object b;
    public final O7 c;
    public final C1311hP d;
    public final C1311hP e;
    public Object f;
    public Object g;
    public final C1849oJ h;
    public final T7 i;
    public final T7 j;
    public T7 k;
    public T7 l;

    public C1212g7(Object obj, Ta0 ta0, Object obj2) {
        this.f1852a = ta0;
        this.b = obj2;
        O7 o7 = new O7(ta0, obj, null, 60);
        this.c = o7;
        Boolean bool = Boolean.FALSE;
        H3 h3 = H3.W;
        this.d = AbstractC0673Xx.O(bool, h3);
        this.e = AbstractC0673Xx.O(obj, h3);
        this.h = new C1849oJ();
        new C1439j40(obj2, 3);
        T7 t7 = o7.c;
        boolean z = t7 instanceof P7;
        T7 t8 = z ? BG.e : t7 instanceof Q7 ? BG.f : t7 instanceof R7 ? BG.g : BG.h;
        this.i = t8;
        T7 t9 = z ? BG.f184a : t7 instanceof Q7 ? BG.b : t7 instanceof R7 ? BG.c : BG.d;
        this.j = t9;
        this.k = t8;
        this.l = t9;
    }

    public static final void a(C1212g7 c1212g7) {
        O7 o7 = c1212g7.c;
        o7.c.d();
        o7.d = Long.MIN_VALUE;
        c1212g7.d.setValue(Boolean.FALSE);
    }

    public static Object b(C1212g7 c1212g7, Object obj, N7 n7, InterfaceC0721Zt interfaceC0721Zt, InterfaceC1567ki interfaceC1567ki, int i) {
        Object objInvoke = c1212g7.f1852a.b.invoke(c1212g7.c.c);
        InterfaceC0721Zt interfaceC0721Zt2 = (i & 8) != 0 ? null : interfaceC0721Zt;
        Object objD = c1212g7.d();
        Ta0 ta0 = c1212g7.f1852a;
        return C1849oJ.a(c1212g7.h, new C0979d7(c1212g7, objInvoke, new C1679m70(n7, ta0, objD, obj, (T7) ta0.f1178a.invoke(objInvoke)), c1212g7.c.d, interfaceC0721Zt2, null), interfaceC1567ki);
    }

    public final Object c(Object obj) {
        if (AbstractC0155Dy.n(this.k, this.i) && AbstractC0155Dy.n(this.l, this.j)) {
            return obj;
        }
        Ta0 ta0 = this.f1852a;
        T7 t7 = (T7) ta0.f1178a.invoke(obj);
        int iB = t7.b();
        boolean z = false;
        for (int i = 0; i < iB; i++) {
            if (t7.a(i) < this.k.a(i) || t7.a(i) > this.l.a(i)) {
                t7.e(AbstractC2205sx.y(t7.a(i), this.k.a(i), this.l.a(i)), i);
                z = true;
            }
        }
        return z ? ta0.b.invoke(t7) : obj;
    }

    public final Object d() {
        return this.c.b.getValue();
    }

    public final Object e(InterfaceC1567ki interfaceC1567ki, Object obj) {
        Object objA = C1849oJ.a(this.h, new C1056e7(this, obj, null), interfaceC1567ki);
        return objA == EnumC0684Yi.f1459a ? objA : C2258tb0.f2566a;
    }

    public /* synthetic */ C1212g7(Object obj, Ta0 ta0, Object obj2, int i) {
        this(obj, ta0, (i & 4) != 0 ? null : obj2);
    }
}
