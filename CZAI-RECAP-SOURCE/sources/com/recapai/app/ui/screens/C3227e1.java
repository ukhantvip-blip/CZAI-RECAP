package com.recapai.app.ui.screens;

import a.InterfaceC0658Xi;
import a.InterfaceC0695Yt;
import a.InterfaceC1035du;
import a.ZI;

/* JADX INFO: renamed from: com.recapai.app.ui.screens.e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3227e1 implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3202a;
    public final /* synthetic */ InterfaceC0658Xi b;
    public final /* synthetic */ ZI c;
    public final /* synthetic */ ZI d;
    public final /* synthetic */ InterfaceC1035du e;
    public final /* synthetic */ ZI f;

    public /* synthetic */ C3227e1(InterfaceC0658Xi interfaceC0658Xi, ZI zi, ZI zi2, InterfaceC1035du interfaceC1035du, ZI zi3, int i) {
        this.f3202a = i;
        this.b = interfaceC0658Xi;
        this.c = zi;
        this.d = zi2;
        this.e = interfaceC1035du;
        this.f = zi3;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f3202a) {
            case 0:
                return SettingsScreenKt.C31031.C00251.invoke$lambda$8$lambda$4$lambda$3$lambda$2(this.b, this.c, this.d, this.e, this.f);
            default:
                return SettingsScreenKt.C31061.C00281.invoke$lambda$8$lambda$4$lambda$3$lambda$2(this.b, this.c, this.d, this.e, this.f);
        }
    }
}
