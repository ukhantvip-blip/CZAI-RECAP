package a;

/* JADX INFO: loaded from: classes.dex */
public final class OF implements RG {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RG[] f865a;

    @Override // a.RG
    public final JT a(Class cls) {
        for (RG rg : this.f865a) {
            if (rg.b(cls)) {
                return rg.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // a.RG
    public final boolean b(Class cls) {
        for (RG rg : this.f865a) {
            if (rg.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
