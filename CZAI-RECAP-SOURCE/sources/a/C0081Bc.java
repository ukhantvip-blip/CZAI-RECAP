package a;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: a.Bc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0081Bc extends AbstractC2164sN implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1501ju f201a;
    public final AbstractC2164sN b;

    public C0081Bc(InterfaceC1501ju interfaceC1501ju, AbstractC2164sN abstractC2164sN) {
        this.f201a = interfaceC1501ju;
        abstractC2164sN.getClass();
        this.b = abstractC2164sN;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        InterfaceC1501ju interfaceC1501ju = this.f201a;
        return this.b.compare(interfaceC1501ju.apply(obj), interfaceC1501ju.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0081Bc)) {
            return false;
        }
        C0081Bc c0081Bc = (C0081Bc) obj;
        return this.f201a.equals(c0081Bc.f201a) && this.b.equals(c0081Bc.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f201a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.f201a + ")";
    }
}
