package a;

/* JADX INFO: renamed from: a.cG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0912cG {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0755aG f1654a;
    public static final C0755aG b;

    static {
        C0755aG c0755aG = null;
        try {
            c0755aG = (C0755aG) Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f1654a = c0755aG;
        b = new C0755aG();
    }
}
