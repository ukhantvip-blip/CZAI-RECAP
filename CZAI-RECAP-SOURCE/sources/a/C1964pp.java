package a;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: a.pp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1964pp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2358a;
    public final InterfaceC2197sp b;

    public /* synthetic */ C1964pp(InterfaceC2197sp interfaceC2197sp, int i) {
        this.f2358a = i;
        this.b = interfaceC2197sp;
    }

    public final Object a(String str) throws GeneralSecurityException {
        switch (this.f2358a) {
            case 0:
                String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < 2; i++) {
                    Provider provider = Security.getProvider(strArr[i]);
                    if (provider != null) {
                        arrayList.add(provider);
                    }
                }
                Iterator it = arrayList.iterator();
                Exception exc = null;
                while (true) {
                    boolean zHasNext = it.hasNext();
                    InterfaceC2197sp interfaceC2197sp = this.b;
                    if (!zHasNext) {
                        return interfaceC2197sp.e(str, null);
                    }
                    try {
                        return interfaceC2197sp.e(str, (Provider) it.next());
                    } catch (Exception e) {
                        if (exc == null) {
                            exc = e;
                        }
                    }
                }
                break;
            case 1:
                return this.b.e(str, null);
            default:
                String[] strArr2 = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < 3; i2++) {
                    Provider provider2 = Security.getProvider(strArr2[i2]);
                    if (provider2 != null) {
                        arrayList2.add(provider2);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                Exception exc2 = null;
                while (true) {
                    if (!it2.hasNext()) {
                        throw new GeneralSecurityException("No good Provider found.", exc2);
                    }
                    try {
                        return this.b.e(str, (Provider) it2.next());
                    } catch (Exception e2) {
                        if (exc2 == null) {
                            exc2 = e2;
                        }
                    }
                }
                break;
        }
    }
}
