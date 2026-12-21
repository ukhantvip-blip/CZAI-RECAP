package a;

/* JADX INFO: loaded from: classes.dex */
public final class L7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O7 f694a;
    public final int b;

    public L7(int i, O7 o7) {
        this.f694a = o7;
        this.b = i;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AnimationResult(endReason=");
        int i = this.b;
        if (i != 1) {
            str = i != 2 ? "null" : "Finished";
        } else {
            str = "BoundReached";
        }
        sb.append(str);
        sb.append(", endState=");
        sb.append(this.f694a);
        sb.append(')');
        return sb.toString();
    }
}
