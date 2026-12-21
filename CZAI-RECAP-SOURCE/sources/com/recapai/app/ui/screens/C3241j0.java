package com.recapai.app.ui.screens;

import a.C0761aM;
import a.InterfaceC1035du;
import a.InterfaceC1191fu;

/* JADX INFO: renamed from: com.recapai.app.ui.screens.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3241j0 implements InterfaceC1191fu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3216a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C3241j0(Object obj, int i) {
        this.f3216a = i;
        this.b = obj;
    }

    @Override // a.InterfaceC1191fu
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f3216a) {
            case 0:
                float fFloatValue = ((Float) obj3).floatValue();
                float fFloatValue2 = ((Float) obj4).floatValue();
                return RenderScreenKt$MovingWatermarkText$2$5$1.invokeSuspend$lambda$0((InterfaceC1035du) this.b, (C0761aM) obj, (C0761aM) obj2, fFloatValue, fFloatValue2);
            default:
                return VoiceoverViewModel.C32091.invokeSuspend$lambda$0((VoiceoverViewModel) this.b, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
        }
    }
}
