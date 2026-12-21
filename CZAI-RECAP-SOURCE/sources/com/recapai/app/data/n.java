package com.recapai.app.data;

import a.InterfaceC0721Zt;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3067a;

    public /* synthetic */ n(int i) {
        this.f3067a = i;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3067a) {
            case 0:
                return RenderDiagnostics.summaryLineUnsafe$lambda$34$lambda$31((RenderDiagnostics.SplitAgg) obj);
            case 1:
                return RenderDiagnostics.summaryLineUnsafe$lambda$34$lambda$32((RenderDiagnostics.SplitAgg) obj);
            case 2:
                return RenderDiagnostics.summaryLineUnsafe$lambda$34$lambda$33((RenderDiagnostics.SplitAgg) obj);
            case 3:
                return RetiredModelStore.writeRetired$lambda$4((RetiredModelStore.RetiredEntry) obj);
            case 4:
                return RetiredModelStore.writeSightings$lambda$9((RetiredModelStore.Sighting) obj);
            default:
                return StorageScanner.C28442.invokeSuspend$lambda$2((StorageItem) obj);
        }
    }
}
