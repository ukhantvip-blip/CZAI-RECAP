package a;

/* JADX INFO: renamed from: a.Iq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0277Iq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0225Gq f578a = new C0225Gq();
    public static final C0225Gq b;

    static {
        C0225Gq c0225Gq = null;
        try {
            c0225Gq = (C0225Gq) Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = c0225Gq;
    }
}
