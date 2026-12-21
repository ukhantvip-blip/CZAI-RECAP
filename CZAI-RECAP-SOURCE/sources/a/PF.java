package a;

/* JADX INFO: loaded from: classes.dex */
public final class PF implements SG {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SG[] f923a;

    @Override // a.SG
    public final KT a(Class cls) {
        for (SG sg : this.f923a) {
            if (sg.b(cls)) {
                return sg.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // a.SG
    public final boolean b(Class cls) {
        for (SG sg : this.f923a) {
            if (sg.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
