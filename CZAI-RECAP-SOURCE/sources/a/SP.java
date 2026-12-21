package a;

/* JADX INFO: loaded from: classes.dex */
public abstract class SP {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1104a;
    public final boolean b;

    public SP(int i, boolean z, boolean z2) {
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        this.f1104a = z;
        this.b = z2;
    }
}
