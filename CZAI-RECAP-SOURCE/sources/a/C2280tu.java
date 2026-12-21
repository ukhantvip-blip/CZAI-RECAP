package a;

/* JADX INFO: renamed from: a.tu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2280tu implements SG {
    public static final C2280tu b = new C2280tu(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2585a;

    public /* synthetic */ C2280tu(int i) {
        this.f2585a = i;
    }

    @Override // a.SG
    public final KT a(Class cls) {
        switch (this.f2585a) {
            case 0:
                if (!AbstractC2748zu.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (KT) AbstractC2748zu.g(cls.asSubclass(AbstractC2748zu.class)).f(3);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // a.SG
    public final boolean b(Class cls) {
        switch (this.f2585a) {
            case 0:
                return AbstractC2748zu.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
