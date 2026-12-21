package a;

/* JADX INFO: renamed from: a.dG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0991dG {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0834bG f1710a;
    public static final C0834bG b;

    static {
        C0834bG c0834bG = null;
        try {
            c0834bG = (C0834bG) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f1710a = c0834bG;
        b = new C0834bG();
    }
}
