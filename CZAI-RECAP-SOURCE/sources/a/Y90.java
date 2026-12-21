package a;

/* JADX INFO: loaded from: classes.dex */
public interface Y90 {
    Object a();

    default boolean b(Object obj, Object obj2) {
        return obj.equals(a()) && obj2.equals(c());
    }

    Object c();
}
