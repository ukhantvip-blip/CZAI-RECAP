package a;

import java.security.GeneralSecurityException;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class IA {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArrayList f548a = new CopyOnWriteArrayList();

    public static S5 a(String str) throws GeneralSecurityException {
        boolean zStartsWith;
        for (S5 s5 : f548a) {
            synchronized (s5) {
                zStartsWith = str.toLowerCase(Locale.US).startsWith("android-keystore://");
            }
            if (zStartsWith) {
                return s5;
            }
        }
        throw new GeneralSecurityException(LM.n("No KMS client does support: ", str));
    }
}
