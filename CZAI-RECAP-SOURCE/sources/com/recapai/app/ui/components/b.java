package com.recapai.app.ui.components;

import a.IU;
import a.InterfaceC0695Yt;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3087a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.f3087a = i;
        this.b = obj;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f3087a) {
            case 0:
                return AppDrawerKt$AppDrawerContent$1$1.invokeSuspend$lambda$1((IU) this.b);
            case 1:
                return AppDrawerKt$AppDrawerContent$1$1.invokeSuspend$lambda$2((IU) this.b);
            default:
                return VoicePickerComponentsKt.AnonymousClass8.invoke$lambda$51$lambda$50$lambda$49$lambda$43$lambda$37$lambda$36((Context) this.b);
        }
    }
}
