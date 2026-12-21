package com.recapai.app.ui.screens;

import a.C0761aM;
import a.C0845bR;
import a.IU;
import a.InterfaceC1035du;
import a.InterfaceC2608y40;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3126a;
    public final /* synthetic */ InterfaceC2608y40 b;
    public final /* synthetic */ IU c;
    public final /* synthetic */ InterfaceC1035du d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;

    public /* synthetic */ B(InterfaceC2608y40 interfaceC2608y40, IU iu, InterfaceC1035du interfaceC1035du, float f, float f2, int i) {
        this.f3126a = i;
        this.b = interfaceC2608y40;
        this.c = iu;
        this.d = interfaceC1035du;
        this.e = f;
        this.f = f2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3126a) {
            case 0:
                return EpisodeMakerScreenKt$CutterPreviewCard$11$1$1$12$1.invokeSuspend$lambda$1(this.b, this.c, this.d, this.e, this.f, (C0845bR) obj, (C0761aM) obj2);
            case 1:
                return EpisodeMakerScreenKt$CutterPreviewCard$11$1$1$17$1.invokeSuspend$lambda$1(this.b, this.c, this.d, this.e, this.f, (C0845bR) obj, (C0761aM) obj2);
            default:
                return EpisodeMakerScreenKt$CutterPreviewCard$11$1$1$22$1.invokeSuspend$lambda$1(this.b, this.c, this.d, this.e, this.f, (C0845bR) obj, (C0761aM) obj2);
        }
    }
}
