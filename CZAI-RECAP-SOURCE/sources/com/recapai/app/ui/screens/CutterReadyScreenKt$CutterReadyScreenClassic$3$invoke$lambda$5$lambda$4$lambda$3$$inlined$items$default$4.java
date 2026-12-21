package com.recapai.app.ui.screens;

import a.InterfaceC0721Zt;
import a.PA;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class CutterReadyScreenKt$CutterReadyScreenClassic$3$invoke$lambda$5$lambda$4$lambda$3$$inlined$items$default$4 extends PA implements InterfaceC0721Zt {
    final /* synthetic */ InterfaceC0721Zt $contentType;
    final /* synthetic */ List $items;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CutterReadyScreenKt$CutterReadyScreenClassic$3$invoke$lambda$5$lambda$4$lambda$3$$inlined$items$default$4(InterfaceC0721Zt interfaceC0721Zt, List list) {
        super(1);
        this.$contentType = interfaceC0721Zt;
        this.$items = list;
    }

    @Override // a.InterfaceC0721Zt
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }

    public final Object invoke(int i) {
        return this.$contentType.invoke(this.$items.get(i));
    }
}
