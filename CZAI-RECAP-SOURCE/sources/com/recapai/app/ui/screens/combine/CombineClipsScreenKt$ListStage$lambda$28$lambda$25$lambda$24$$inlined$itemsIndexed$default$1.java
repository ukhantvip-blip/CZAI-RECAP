package com.recapai.app.ui.screens.combine;

import a.InterfaceC0721Zt;
import a.InterfaceC1035du;
import a.PA;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class CombineClipsScreenKt$ListStage$lambda$28$lambda$25$lambda$24$$inlined$itemsIndexed$default$1 extends PA implements InterfaceC0721Zt {
    final /* synthetic */ List $items;
    final /* synthetic */ InterfaceC1035du $key;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineClipsScreenKt$ListStage$lambda$28$lambda$25$lambda$24$$inlined$itemsIndexed$default$1(InterfaceC1035du interfaceC1035du, List list) {
        super(1);
        this.$key = interfaceC1035du;
        this.$items = list;
    }

    @Override // a.InterfaceC0721Zt
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }

    public final Object invoke(int i) {
        return this.$key.invoke(Integer.valueOf(i), this.$items.get(i));
    }
}
