package com.recapai.app.ui.navigation;

import a.C1384iK;
import a.InterfaceC0695Yt;
import com.recapai.app.data.support.SupportRequestStatus;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3111a;
    public final /* synthetic */ C1384iK b;
    public final /* synthetic */ SupportRequestStatus c;

    public /* synthetic */ g(C1384iK c1384iK, SupportRequestStatus supportRequestStatus, int i) {
        this.f3111a = i;
        this.b = c1384iK;
        this.c = supportRequestStatus;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f3111a) {
            case 0:
                return RecapNavHostKt$RecapNavHost$6$1$1$1.invoke$lambda$35$lambda$34(this.b, this.c);
            default:
                return RecapNavHostKt$RecapNavHost$6$1$1$25.invoke$lambda$10$lambda$9(this.b, this.c);
        }
    }
}
