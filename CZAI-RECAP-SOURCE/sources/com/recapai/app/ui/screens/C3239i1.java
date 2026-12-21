package com.recapai.app.ui.screens;

import a.EI;
import a.InterfaceC0721Zt;
import a.LI;

/* JADX INFO: renamed from: com.recapai.app.ui.screens.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3239i1 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3214a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ LI f;
    public final /* synthetic */ EI g;

    public /* synthetic */ C3239i1(long j, long j2, float f, float f2, LI li, EI ei, int i) {
        this.f3214a = i;
        this.b = j;
        this.c = j2;
        this.d = f;
        this.e = f2;
        this.f = li;
        this.g = ei;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        int i = this.f3214a;
        float fFloatValue = ((Float) obj).floatValue();
        switch (i) {
            case 0:
                return StorageScreenKt$StorageSettingsScreen$4$1.invokeSuspend$lambda$1(this.b, this.c, this.d, this.e, this.f, this.g, fFloatValue);
            default:
                return StorageScreenKt$StorageSettingsScreen$5$1.invokeSuspend$lambda$0(this.b, this.c, this.d, this.e, this.f, this.g, fFloatValue);
        }
    }
}
