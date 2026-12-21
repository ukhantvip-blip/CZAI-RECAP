package com.recapai.app.ui.screens;

import a.InterfaceC0695Yt;
import a.ZI;

/* JADX INFO: renamed from: com.recapai.app.ui.screens.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3217b0 implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3191a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ZI c;

    public /* synthetic */ C3217b0(String str, ZI zi, int i) {
        this.f3191a = i;
        this.b = str;
        this.c = zi;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f3191a) {
            case 0:
                return NaraTabKt.AnonymousClass4.invoke$lambda$36$lambda$35$lambda$34$lambda$22$lambda$9$lambda$8(this.b, this.c);
            case 1:
                return VideoImportScreenKt$VideoInfoCard$1$1$2.invoke$lambda$6$lambda$1$lambda$0(this.b, this.c);
            default:
                return VideoImportScreenKt$VideoInfoCard$1$1$2.invoke$lambda$6$lambda$3$lambda$2(this.b, this.c);
        }
    }
}
