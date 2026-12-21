package a;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: a.fK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1150fK extends AbstractC0995dK implements Iterable, InterfaceC0156Dz {
    public static final /* synthetic */ int p = 0;
    public final U30 k;
    public int l;
    public String m;
    public String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1150fK(AK ak) {
        super(ak);
        AbstractC0155Dy.u(ak, "navGraphNavigator");
        this.k = new U30(0);
    }

    @Override // a.AbstractC0995dK
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1150fK)) {
            return false;
        }
        if (super.equals(obj)) {
            U30 u30 = this.k;
            int iE = u30.e();
            C1150fK c1150fK = (C1150fK) obj;
            U30 u31 = c1150fK.k;
            if (iE == u31.e() && this.l == c1150fK.l) {
                for (AbstractC0995dK abstractC0995dK : AbstractC2366v00.a0(new S(u30, 3))) {
                    if (!abstractC0995dK.equals(u31.b(abstractC0995dK.g))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // a.AbstractC0995dK
    public final int hashCode() {
        int iC = this.l;
        U30 u30 = this.k;
        int iE = u30.e();
        for (int i = 0; i < iE; i++) {
            iC = (((iC * 31) + u30.c(i)) * 31) + ((AbstractC0995dK) u30.f(i)).hashCode();
        }
        return iC;
    }

    @Override // a.AbstractC0995dK
    public final C0916cK i(G8 g8) {
        C0916cK c0916cKI = super.i(g8);
        ArrayList arrayList = new ArrayList();
        C1072eK c1072eK = new C1072eK(this);
        while (c1072eK.hasNext()) {
            C0916cK c0916cKI2 = ((AbstractC0995dK) c1072eK.next()).i(g8);
            if (c0916cKI2 != null) {
                arrayList.add(c0916cKI2);
            }
        }
        return (C0916cK) AbstractC0368Me.T0(AbstractC0394Ne.m0(c0916cKI, (C0916cK) AbstractC0368Me.T0(arrayList)));
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1072eK(this);
    }

    public final AbstractC0995dK m(int i, boolean z) {
        C1150fK c1150fK;
        AbstractC0995dK abstractC0995dK = (AbstractC0995dK) this.k.b(i);
        if (abstractC0995dK != null) {
            return abstractC0995dK;
        }
        if (!z || (c1150fK = this.b) == null) {
            return null;
        }
        return c1150fK.m(i, true);
    }

    public final AbstractC0995dK o(String str, boolean z) {
        C1150fK c1150fK;
        Object next;
        AbstractC0155Dy.u(str, "route");
        int iHashCode = "android-app://androidx.navigation/".concat(str).hashCode();
        U30 u30 = this.k;
        AbstractC0995dK abstractC0995dK = (AbstractC0995dK) u30.b(iHashCode);
        if (abstractC0995dK == null) {
            Iterator it = AbstractC2366v00.a0(new S(u30, 3)).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((AbstractC0995dK) next).j(str) == null);
            abstractC0995dK = (AbstractC0995dK) next;
        }
        if (abstractC0995dK != null) {
            return abstractC0995dK;
        }
        if (!z || (c1150fK = this.b) == null || AbstractC1753n50.R0(str)) {
            return null;
        }
        return c1150fK.o(str, true);
    }

    public final C0916cK p(G8 g8) {
        return super.i(g8);
    }

    @Override // a.AbstractC0995dK
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        String str = this.n;
        AbstractC0995dK abstractC0995dKO = (str == null || AbstractC1753n50.R0(str)) ? null : o(str, true);
        if (abstractC0995dKO == null) {
            abstractC0995dKO = m(this.l, true);
        }
        sb.append(" startDestination=");
        if (abstractC0995dKO == null) {
            String str2 = this.n;
            if (str2 != null) {
                sb.append(str2);
            } else {
                String str3 = this.m;
                if (str3 != null) {
                    sb.append(str3);
                } else {
                    sb.append("0x" + Integer.toHexString(this.l));
                }
            }
        } else {
            sb.append("{");
            sb.append(abstractC0995dKO.toString());
            sb.append("}");
        }
        String string = sb.toString();
        AbstractC0155Dy.t(string, "sb.toString()");
        return string;
    }
}
