package com.recapai.app.ui.components;

import a.InterfaceC0721Zt;
import a.PA;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class VoicePickerComponentsKt$VoicePickerDialog$8$invoke$lambda$51$lambda$50$lambda$49$lambda$43$lambda$26$lambda$25$$inlined$items$default$2 extends PA implements InterfaceC0721Zt {
    final /* synthetic */ List $items;
    final /* synthetic */ InterfaceC0721Zt $key;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoicePickerComponentsKt$VoicePickerDialog$8$invoke$lambda$51$lambda$50$lambda$49$lambda$43$lambda$26$lambda$25$$inlined$items$default$2(InterfaceC0721Zt interfaceC0721Zt, List list) {
        super(1);
        this.$key = interfaceC0721Zt;
        this.$items = list;
    }

    @Override // a.InterfaceC0721Zt
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }

    public final Object invoke(int i) {
        return this.$key.invoke(this.$items.get(i));
    }
}
