package a;

/* JADX INFO: renamed from: a.yy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2674yy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2867a;
    public final int b;
    public final Object c;

    public C2674yy(int i, int i2, GC gc) {
        this.f2867a = i;
        this.b = i2;
        this.c = gc;
        if (i < 0) {
            throw new IllegalArgumentException(LM.h(i, "startIndex should be >= 0, but was ").toString());
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException(LM.h(i2, "size should be >0, but was ").toString());
        }
    }
}
