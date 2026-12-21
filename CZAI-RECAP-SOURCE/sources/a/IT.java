package a;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes.dex */
public abstract class IT {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2 f562a = new C2(7);

    public static byte[] a(int i) {
        byte[] bArr = new byte[i];
        ((SecureRandom) f562a.get()).nextBytes(bArr);
        return bArr;
    }
}
