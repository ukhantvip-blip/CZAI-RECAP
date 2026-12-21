package a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class OU {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PU f875a;

    static {
        PU pu = null;
        try {
            pu = (PU) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (pu == null) {
            pu = new PU();
        }
        f875a = pu;
    }

    public static C1174fe a(Class cls) {
        f875a.getClass();
        return new C1174fe(cls);
    }
}
