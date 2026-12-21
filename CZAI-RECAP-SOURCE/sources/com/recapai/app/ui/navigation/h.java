package com.recapai.app.ui.navigation;

import a.C1384iK;
import a.InterfaceC0695Yt;
import com.recapai.app.ui.screens.limits.LimitsViewModel;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3112a;
    public final /* synthetic */ LimitsViewModel b;
    public final /* synthetic */ C1384iK c;

    public /* synthetic */ h(LimitsViewModel limitsViewModel, C1384iK c1384iK, int i) {
        this.f3112a = i;
        this.b = limitsViewModel;
        this.c = c1384iK;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f3112a) {
            case 0:
                return RecapNavHostKt$RecapNavHost$6$1$1$1.invoke$lambda$37$lambda$36(this.b, this.c);
            default:
                return RecapNavHostKt$RecapNavHost$6$1$1$20.invoke$lambda$25$lambda$24(this.b, this.c);
        }
    }
}
