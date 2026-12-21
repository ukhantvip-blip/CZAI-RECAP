package com.recapai.app.ui.screens;

import a.C0761aM;
import a.InterfaceC0695Yt;
import a.InterfaceC0721Zt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class X0 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3183a;
    public final /* synthetic */ InterfaceC0695Yt b;

    public /* synthetic */ X0(InterfaceC0695Yt interfaceC0695Yt, int i) {
        this.f3183a = i;
        this.b = interfaceC0695Yt;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3183a) {
            case 0:
                return RenderScreenKt$ToolPanel$5$2$1$1$1.invokeSuspend$lambda$0(this.b, (C0761aM) obj);
            default:
                return VoiceOverScreenKt.C31811.invokeSuspend$lambda$0(this.b, (C0761aM) obj);
        }
    }
}
