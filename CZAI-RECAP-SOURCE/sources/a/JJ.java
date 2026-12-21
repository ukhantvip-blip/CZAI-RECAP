package a;

/* JADX INFO: loaded from: classes.dex */
public final class JJ {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2629yK f605a;
    public final boolean b;
    public final boolean c;
    public final Object d;

    public JJ(AbstractC2629yK abstractC2629yK, boolean z, Object obj, boolean z2) {
        if (!abstractC2629yK.f2835a && z) {
            throw new IllegalArgumentException(abstractC2629yK.b().concat(" does not allow nullable values").toString());
        }
        if (!z && z2 && obj == null) {
            throw new IllegalArgumentException(("Argument with type " + abstractC2629yK.b() + " has null value but is not nullable.").toString());
        }
        this.f605a = abstractC2629yK;
        this.b = z;
        this.d = obj;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !JJ.class.equals(obj.getClass())) {
            return false;
        }
        JJ jj = (JJ) obj;
        if (this.b != jj.b || this.c != jj.c || !AbstractC0155Dy.n(this.f605a, jj.f605a)) {
            return false;
        }
        Object obj2 = jj.d;
        Object obj3 = this.d;
        if (obj3 != null) {
            return AbstractC0155Dy.n(obj3, obj2);
        }
        return obj2 == null;
    }

    public final int hashCode() {
        int iHashCode = ((((this.f605a.hashCode() * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31;
        Object obj = this.d;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(JJ.class.getSimpleName());
        sb.append(" Type: " + this.f605a);
        sb.append(" Nullable: " + this.b);
        if (this.c) {
            sb.append(" DefaultValue: " + this.d);
        }
        String string = sb.toString();
        AbstractC0155Dy.t(string, "sb.toString()");
        return string;
    }
}
