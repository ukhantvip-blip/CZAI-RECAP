package a;

/* JADX INFO: loaded from: classes.dex */
public final class U90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y7 f1212a;
    public final InterfaceC0997dM b;

    public U90(Y7 y7, InterfaceC0997dM interfaceC0997dM) {
        this.f1212a = y7;
        this.b = interfaceC0997dM;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U90)) {
            return false;
        }
        U90 u90 = (U90) obj;
        return AbstractC0155Dy.n(this.f1212a, u90.f1212a) && AbstractC0155Dy.n(this.b, u90.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f1212a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.f1212a) + ", offsetMapping=" + this.b + ')';
    }
}
