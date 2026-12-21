package com.recapai.app.ui.screens;

import a.InterfaceC0721Zt;
import com.recapai.app.domain.render.RenderSettings;

/* JADX INFO: renamed from: com.recapai.app.ui.screens.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3278x0 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3262a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;

    public /* synthetic */ C3278x0(float f, float f2, float f3, float f4, int i) {
        this.f3262a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3262a) {
            case 0:
                return RenderScreenKt$PreviewCard$15$1$1$2$1$27$1.AnonymousClass1.invokeSuspend$applyLogo$lambda$1(this.b, this.c, this.d, this.e, (RenderSettings) obj);
            default:
                return RenderScreenKt$RenderScreen$launchSelfTest$1.invokeSuspend$lambda$5$lambda$4(this.b, this.c, this.d, this.e, (RenderSettings) obj);
        }
    }
}
