package androidx.emoji2.text;

import a.C0430Oo;
import a.C0456Po;
import a.C2046qt;
import a.G8;
import a.InterfaceC2283tx;
import a.Q1;
import a.SD;
import a.ZD;
import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC2283tx {
    @Override // a.InterfaceC2283tx
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // a.InterfaceC2283tx
    public final /* bridge */ /* synthetic */ Object b(Context context) {
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object objL;
        C2046qt c2046qt = new C2046qt(new Q1(context));
        c2046qt.f732a = 1;
        if (C0430Oo.k == null) {
            synchronized (C0430Oo.j) {
                try {
                    if (C0430Oo.k == null) {
                        C0430Oo.k = new C0430Oo(c2046qt);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        G8 g8R = G8.r(context);
        g8R.getClass();
        synchronized (G8.f) {
            try {
                objL = ((HashMap) g8R.b).get(ProcessLifecycleInitializer.class);
                if (objL == null) {
                    objL = g8R.l(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        SD lifecycle = ((ZD) objL).getLifecycle();
        lifecycle.a(new C0456Po(this, lifecycle));
    }
}
