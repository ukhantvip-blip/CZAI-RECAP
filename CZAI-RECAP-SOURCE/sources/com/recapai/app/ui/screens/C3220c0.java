package com.recapai.app.ui.screens;

import a.C1816nx;
import a.InterfaceC0333Ku;
import a.InterfaceC0721Zt;
import a.InterfaceC2608y40;

/* JADX INFO: renamed from: com.recapai.app.ui.screens.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3220c0 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3194a;
    public final /* synthetic */ InterfaceC2608y40 b;
    public final /* synthetic */ InterfaceC2608y40 c;

    public /* synthetic */ C3220c0(InterfaceC2608y40 interfaceC2608y40, InterfaceC2608y40 interfaceC2608y41, int i) {
        this.f3194a = i;
        this.b = interfaceC2608y40;
        this.c = interfaceC2608y41;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3194a) {
            case 0:
                return NaraTabKt.C30561.invoke$lambda$6$lambda$4$lambda$3$lambda$2((C1816nx) this.b, (C1816nx) this.c, (InterfaceC0333Ku) obj);
            default:
                return RenderScreenKt$ToolPanel$5$2$1$9.invoke$lambda$7$lambda$3$lambda$2(this.b, this.c, (InterfaceC0333Ku) obj);
        }
    }
}
