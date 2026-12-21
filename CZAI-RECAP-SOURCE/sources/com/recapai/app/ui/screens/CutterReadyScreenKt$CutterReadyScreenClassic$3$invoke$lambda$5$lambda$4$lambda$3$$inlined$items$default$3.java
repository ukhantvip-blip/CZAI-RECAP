package com.recapai.app.ui.screens;

import a.C0410Nu;
import a.InterfaceC1035du;
import a.PA;
import a.VB;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class CutterReadyScreenKt$CutterReadyScreenClassic$3$invoke$lambda$5$lambda$4$lambda$3$$inlined$items$default$3 extends PA implements InterfaceC1035du {
    final /* synthetic */ List $items;
    final /* synthetic */ InterfaceC1035du $span;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CutterReadyScreenKt$CutterReadyScreenClassic$3$invoke$lambda$5$lambda$4$lambda$3$$inlined$items$default$3(InterfaceC1035du interfaceC1035du, List list) {
        super(2);
        this.$span = interfaceC1035du;
        this.$items = list;
    }

    @Override // a.InterfaceC1035du
    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        return new C0410Nu(m151invoke_orMbw((VB) obj, ((Number) obj2).intValue()));
    }

    /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
    public final long m151invoke_orMbw(VB vb, int i) {
        return ((C0410Nu) this.$span.invoke(vb, this.$items.get(i))).f843a;
    }
}
