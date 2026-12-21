package com.recapai.app.ui.navigation;

import a.C1384iK;
import a.InterfaceC0721Zt;
import a.InterfaceC2608y40;
import com.recapai.app.data.license.LicenseState;
import com.recapai.app.ui.screens.AutoProgressRenderTab;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3115a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ C1384iK c;

    public /* synthetic */ k(C1384iK c1384iK, String str, int i) {
        this.f3115a = i;
        this.c = c1384iK;
        this.b = str;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3115a) {
            case 0:
                return RecapNavHostKt$RecapNavHost$6$1$1$10.invoke$lambda$3$lambda$2(this.c, (String) this.b, (LicenseState) obj);
            case 1:
                return RecapNavHostKt$RecapNavHost$6$1$1$16.AnonymousClass5.invoke$lambda$16$lambda$15((String) this.b, this.c, (AutoProgressRenderTab) obj);
            case 2:
                return RecapNavHostKt$RecapNavHost$6$1$1$36.AnonymousClass4.invoke$lambda$9$lambda$8(this.c, (String) this.b, ((Integer) obj).intValue());
            default:
                return RecapNavHostKt$RecapNavHost$6$1$1$16.AnonymousClass5.invoke$lambda$6$lambda$5((InterfaceC2608y40) this.b, this.c, ((Integer) obj).intValue());
        }
    }

    public /* synthetic */ k(Object obj, C1384iK c1384iK, int i) {
        this.f3115a = i;
        this.b = obj;
        this.c = c1384iK;
    }
}
