package a;

import android.view.View;
import android.view.autofill.AutofillManager;

/* JADX INFO: renamed from: a.w4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2451w4 implements P9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f2707a;
    public final U9 b;
    public final AutofillManager c;

    public C2451w4(View view, U9 u9) {
        this.f2707a = view;
        this.b = u9;
        AutofillManager autofillManager = (AutofillManager) view.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.".toString());
        }
        this.c = autofillManager;
        view.setImportantForAutofill(1);
    }
}
