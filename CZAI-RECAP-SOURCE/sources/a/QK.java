package a;

/* JADX INFO: loaded from: classes.dex */
public abstract class QK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final OK f984a;
    public static final OK b;

    static {
        OK ok = null;
        try {
            ok = (OK) Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f984a = ok;
        b = new OK();
    }
}
