package a;

/* JADX INFO: renamed from: a.xc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2572xc0 {
    boolean a();

    long b(T7 t7, T7 t8, T7 t9);

    T7 c(long j, T7 t7, T7 t8, T7 t9);

    T7 e(long j, T7 t7, T7 t8, T7 t9);

    default T7 f(T7 t7, T7 t8, T7 t9) {
        return e(b(t7, t8, t9), t7, t8, t9);
    }
}
