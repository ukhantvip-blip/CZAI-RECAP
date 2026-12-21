package com.recapai.app.data;

import a.InterfaceC0721Zt;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3068a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ o(String str, String str2, int i) {
        this.f3068a = i;
        this.b = str;
        this.c = str2;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3068a) {
            case 0:
                return Boolean.valueOf(RetiredModelStore.retire$lambda$13(this.b, this.c, (RetiredModelStore.RetiredEntry) obj));
            case 1:
                return Boolean.valueOf(RetiredModelStore.unretire$lambda$15(this.b, this.c, (RetiredModelStore.RetiredEntry) obj));
            case 2:
                return Boolean.valueOf(RetiredModelStore.unretire$lambda$16(this.b, this.c, (RetiredModelStore.Sighting) obj));
            default:
                return Boolean.valueOf(RetiredModelStore.recordModel404$lambda$12(this.b, this.c, (RetiredModelStore.Sighting) obj));
        }
    }
}
