package a;

/* JADX INFO: renamed from: a.Jq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0303Jq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0251Hq f628a = new C0251Hq();
    public static final C0251Hq b;

    static {
        C0251Hq c0251Hq = null;
        try {
            c0251Hq = (C0251Hq) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = c0251Hq;
    }
}
