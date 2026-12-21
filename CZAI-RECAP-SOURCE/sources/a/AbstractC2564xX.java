package a;

/* JADX INFO: renamed from: a.xX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2564xX {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2486wX f2789a = a();

    public static final C2486wX a() {
        VP vp = new VP(50);
        return new C2486wX(vp, vp, vp, vp);
    }

    public static final C2486wX b(float f) {
        C1494jn c1494jn = new C1494jn(f);
        return new C2486wX(c1494jn, c1494jn, c1494jn, c1494jn);
    }

    public static C2486wX c(float f, float f2) {
        return new C2486wX(new C1494jn(f), new C1494jn(f2), new C1494jn(0), new C1494jn(0));
    }

    public static final C2486wX d() {
        return f2789a;
    }
}
