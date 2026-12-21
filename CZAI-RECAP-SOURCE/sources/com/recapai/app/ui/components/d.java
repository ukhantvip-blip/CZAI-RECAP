package com.recapai.app.ui.components;

import a.InterfaceC0695Yt;
import a.InterfaceC0721Zt;
import a.ZI;
import com.recapai.app.data.SubtitleFontEntry;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3089a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d(Object obj, int i, Object obj2) {
        this.f3089a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f3089a) {
            case 0:
                return AppDrawerKt.AnonymousClass2.invoke$lambda$8$lambda$6$lambda$3$lambda$2$lambda$1((InterfaceC0721Zt) this.b, (DrawerDestination) this.c);
            case 1:
                return SubtitleFontPickerDialogKt.AnonymousClass1.invoke$lambda$20$lambda$19$fontRow$lambda$3$lambda$2((InterfaceC0721Zt) this.b, (String) this.c);
            case 2:
                return SubtitleFontPickerDialogKt.AnonymousClass1.invoke$lambda$20$lambda$19$fontRow$lambda$9$lambda$8$lambda$7$lambda$6((InterfaceC0721Zt) this.b, (SubtitleFontEntry) this.c);
            default:
                return VoicePickerComponentsKt$VoicePickerDialog$8$3$4$1$1$5.invoke$lambda$1$lambda$0((ZI) this.b, (ZI) this.c);
        }
    }
}
