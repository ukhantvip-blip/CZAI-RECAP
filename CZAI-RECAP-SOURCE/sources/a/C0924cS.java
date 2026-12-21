package a;

import java.security.GeneralSecurityException;
import java.security.Key;
import javax.crypto.Mac;

/* JADX INFO: renamed from: a.cS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0924cS extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1003dS f1663a;

    public C0924cS(C1003dS c1003dS) {
        this.f1663a = c1003dS;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        C1003dS c1003dS = this.f1663a;
        try {
            C2042qp c2042qp = C2042qp.c;
            Mac mac = (Mac) c2042qp.f2414a.a((String) c1003dS.c);
            mac.init((Key) c1003dS.d);
            return mac;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
