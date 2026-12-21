package a;

/* JADX INFO: renamed from: a.aT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0768aT extends AbstractC0600Vc implements InterfaceC0389Mz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1555a;

    public AbstractC0768aT(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.f1555a = false;
    }

    @Override // a.AbstractC0600Vc
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final InterfaceC0389Mz getReflected() {
        if (this.f1555a) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        InterfaceC2753zz interfaceC2753zzCompute = compute();
        if (interfaceC2753zzCompute != this) {
            return (InterfaceC0389Mz) interfaceC2753zzCompute;
        }
        throw new C0869bj("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // a.AbstractC0600Vc
    public final InterfaceC2753zz compute() {
        return this.f1555a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0768aT) {
            AbstractC0768aT abstractC0768aT = (AbstractC0768aT) obj;
            return getOwner().equals(abstractC0768aT.getOwner()) && getName().equals(abstractC0768aT.getName()) && getSignature().equals(abstractC0768aT.getSignature()) && AbstractC0155Dy.n(getBoundReceiver(), abstractC0768aT.getBoundReceiver());
        }
        if (obj instanceof InterfaceC0389Mz) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        InterfaceC2753zz interfaceC2753zzCompute = compute();
        if (interfaceC2753zzCompute != this) {
            return interfaceC2753zzCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
