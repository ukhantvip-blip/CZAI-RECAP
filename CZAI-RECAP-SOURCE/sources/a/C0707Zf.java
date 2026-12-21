package a;

/* JADX INFO: renamed from: a.Zf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0707Zf extends AbstractC0866bg {
    public final /* synthetic */ int e;
    public final /* synthetic */ C1099eg f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0707Zf(C1099eg c1099eg, int i) {
        super(c1099eg);
        this.e = i;
        this.f = c1099eg;
    }

    @Override // a.AbstractC0866bg
    public final Object a(int i) {
        switch (this.e) {
            case 0:
                return this.f.k()[i];
            case 1:
                return new C0944cg(this.f, i);
            default:
                return this.f.l()[i];
        }
    }
}
