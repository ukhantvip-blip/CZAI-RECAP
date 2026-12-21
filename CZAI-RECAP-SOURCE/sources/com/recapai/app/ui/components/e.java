package com.recapai.app.ui.components;

import a.InterfaceC0695Yt;
import a.InterfaceC0721Zt;
import com.recapai.app.data.UserLogoEntry;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3090a;
    public final /* synthetic */ InterfaceC0721Zt b;
    public final /* synthetic */ UserLogoEntry c;

    public /* synthetic */ e(InterfaceC0721Zt interfaceC0721Zt, UserLogoEntry userLogoEntry, int i) {
        this.f3090a = i;
        this.b = interfaceC0721Zt;
        this.c = userLogoEntry;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f3090a) {
            case 0:
                return LogoPickerDialogKt.AnonymousClass1.invoke$lambda$8$lambda$7$lambda$3$lambda$2$lambda$1(this.b, this.c);
            default:
                return WatermarkPopupKt.AnonymousClass2.invoke$lambda$39$lambda$34$lambda$33$lambda$25$lambda$24(this.b, this.c);
        }
    }
}
