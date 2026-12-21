package com.recapai.app.ui.screens.combine;

import a.InterfaceC0721Zt;
import a.PA;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class CombineClipsScreenKt$ListStage$lambda$28$lambda$25$lambda$24$$inlined$itemsIndexed$default$2 extends PA implements InterfaceC0721Zt {
    final /* synthetic */ List $items;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineClipsScreenKt$ListStage$lambda$28$lambda$25$lambda$24$$inlined$itemsIndexed$default$2(List list) {
        super(1);
        this.$items = list;
    }

    @Override // a.InterfaceC0721Zt
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }

    public final Object invoke(int i) {
        this.$items.get(i);
        return null;
    }
}
