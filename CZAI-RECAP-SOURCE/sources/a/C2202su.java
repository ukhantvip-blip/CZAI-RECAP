package a;

/* JADX INFO: renamed from: a.su, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2202su implements RG {
    public static final C2202su b = new C2202su(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2525a;

    public /* synthetic */ C2202su(int i) {
        this.f2525a = i;
    }

    @Override // a.RG
    public final JT a(Class cls) {
        switch (this.f2525a) {
            case 0:
                if (!AbstractC2670yu.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (JT) AbstractC2670yu.l(cls.asSubclass(AbstractC2670yu.class)).k(3);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // a.RG
    public final boolean b(Class cls) {
        switch (this.f2525a) {
            case 0:
                return AbstractC2670yu.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
