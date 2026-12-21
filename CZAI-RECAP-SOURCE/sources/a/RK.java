package a;

/* JADX INFO: loaded from: classes.dex */
public abstract class RK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PK f1042a;
    public static final PK b;

    static {
        PK pk = null;
        try {
            pk = (PK) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f1042a = pk;
        b = new PK();
    }
}
