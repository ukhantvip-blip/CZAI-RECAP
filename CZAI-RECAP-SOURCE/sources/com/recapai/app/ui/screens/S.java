package com.recapai.app.ui.screens;

import a.C1212g7;
import a.InterfaceC0333Ku;
import a.InterfaceC0721Zt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class S implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3172a;
    public final /* synthetic */ C1212g7 b;
    public final /* synthetic */ C1212g7 c;

    public /* synthetic */ S(C1212g7 c1212g7, C1212g7 c1212g8, int i) {
        this.f3172a = i;
        this.b = c1212g7;
        this.c = c1212g8;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3172a) {
            case 0:
                return MusicAnimationsKt.AnonymousClass1.invoke$lambda$5$lambda$4(this.b, this.c, (InterfaceC0333Ku) obj);
            default:
                return NaraTabKt.AnonymousClass4.invoke$lambda$36$lambda$4$lambda$3(this.b, this.c, (InterfaceC0333Ku) obj);
        }
    }
}
