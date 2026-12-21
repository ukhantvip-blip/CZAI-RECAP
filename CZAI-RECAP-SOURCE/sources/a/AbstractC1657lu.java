package a;

/* JADX INFO: renamed from: a.lu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1657lu extends AbstractC0600Vc implements InterfaceC1579ku, InterfaceC0130Cz {
    private final int arity;
    private final int flags;

    public AbstractC1657lu(int i, int i2, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // a.AbstractC0600Vc
    public InterfaceC2753zz computeReflected() {
        OU.f875a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1657lu) {
            AbstractC1657lu abstractC1657lu = (AbstractC1657lu) obj;
            return getName().equals(abstractC1657lu.getName()) && getSignature().equals(abstractC1657lu.getSignature()) && this.flags == abstractC1657lu.flags && this.arity == abstractC1657lu.arity && AbstractC0155Dy.n(getBoundReceiver(), abstractC1657lu.getBoundReceiver()) && AbstractC0155Dy.n(getOwner(), abstractC1657lu.getOwner());
        }
        if (obj instanceof InterfaceC0130Cz) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // a.InterfaceC1579ku
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // a.InterfaceC0130Cz
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // a.InterfaceC0130Cz
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // a.InterfaceC0130Cz
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // a.InterfaceC0130Cz
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // a.InterfaceC0130Cz
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        InterfaceC2753zz interfaceC2753zzCompute = compute();
        if (interfaceC2753zzCompute != this) {
            return interfaceC2753zzCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // a.AbstractC0600Vc
    public InterfaceC0130Cz getReflected() {
        InterfaceC2753zz interfaceC2753zzCompute = compute();
        if (interfaceC2753zzCompute != this) {
            return (InterfaceC0130Cz) interfaceC2753zzCompute;
        }
        throw new C0869bj("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }
}
