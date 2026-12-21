package a;

/* JADX INFO: loaded from: classes.dex */
public final class O3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f850a;

    public O3(int i) {
        this.f850a = i;
    }

    public final boolean a() {
        return this.f850a != Integer.MIN_VALUE;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{ location = ");
        return J7.n(sb, this.f850a, " }");
    }
}
