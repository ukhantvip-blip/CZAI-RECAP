package com.recapai.app.ui.screens;

import a.InterfaceC0695Yt;
import a.ZI;

/* JADX INFO: renamed from: com.recapai.app.ui.screens.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3225e implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3200a;
    public final /* synthetic */ ZI b;
    public final /* synthetic */ ZI c;

    public /* synthetic */ C3225e(ZI zi, ZI zi2, int i) {
        this.f3200a = i;
        this.b = zi;
        this.c = zi2;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f3200a) {
            case 0:
                return BilibiliLoginScreenKt.AnonymousClass2.invoke$lambda$8$lambda$7(this.b, this.c);
            case 1:
                return BilibiliLoginScreenKt.AnonymousClass2.AnonymousClass6.invoke$lambda$1$lambda$0(this.b, this.c);
            case 2:
                return ProjectDetailScreenKt$ProjectDetailScreen$7$2$2$1$3.invoke$lambda$1$lambda$0(this.b, this.c);
            default:
                return VoiceOverScreenKt.AnonymousClass37.invoke$lambda$1$lambda$0(this.b, this.c);
        }
    }
}
