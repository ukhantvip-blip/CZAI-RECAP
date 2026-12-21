package com.recapai.app.data;

import a.AbstractC1897p;
import a.C0476Qi;
import a.InterfaceC0372Mi;
import a.InterfaceC0502Ri;
import com.recapai.app.util.DiagnosticsLogger;

/* JADX INFO: loaded from: classes.dex */
public final class RenderRepository$special$$inlined$CoroutineExceptionHandler$1 extends AbstractC1897p implements InterfaceC0502Ri {
    public RenderRepository$special$$inlined$CoroutineExceptionHandler$1(C0476Qi c0476Qi) {
        super(c0476Qi);
    }

    @Override // a.InterfaceC0502Ri
    public void handleException(InterfaceC0372Mi interfaceC0372Mi, Throwable th) {
        try {
            DiagnosticsLogger.INSTANCE.log("RENDER", "repoScope uncaught: " + th.getClass().getName() + ": " + th.getMessage());
        } catch (Throwable unused) {
        }
    }
}
