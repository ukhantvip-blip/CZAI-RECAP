package a;

/* JADX INFO: renamed from: a.zs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2746zs extends O {
    public final /* synthetic */ int c = 1;
    public final Iterable d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2746zs(C0071As c0071As, int i) {
        super(i, 0);
        this.d = c0071As;
    }

    @Override // a.O
    public final Object a(int i) {
        switch (this.c) {
            case 0:
                return ((C0071As) this.d).f159a[i].iterator();
            default:
                return ((AbstractC0386Mw) this.d).get(i);
        }
    }

    public C2746zs(int i, AbstractC0386Mw abstractC0386Mw) {
        super(abstractC0386Mw.size(), i);
        this.d = abstractC0386Mw;
    }
}
