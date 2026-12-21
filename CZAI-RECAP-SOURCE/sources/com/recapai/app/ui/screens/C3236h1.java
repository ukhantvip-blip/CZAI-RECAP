package com.recapai.app.ui.screens;

import a.C0761aM;
import a.EI;
import a.InterfaceC0721Zt;
import a.InterfaceC1235gR;
import a.LI;
import a.ZI;

/* JADX INFO: renamed from: com.recapai.app.ui.screens.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3236h1 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3211a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ZI e;

    public /* synthetic */ C3236h1(long j, LI li, EI ei, EI ei2) {
        this.b = j;
        this.c = li;
        this.d = ei;
        this.e = ei2;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3211a) {
            case 0:
                return StorageScreenKt$StorageSettingsScreen$4$1.invokeSuspend$lambda$0(this.b, (LI) this.c, (EI) this.d, (EI) this.e, ((Float) obj).floatValue());
            default:
                return VoiceOverScreenKt$CompletedCard$2$2$2$1.invokeSuspend$lambda$0((InterfaceC1235gR) this.c, this.b, (InterfaceC0721Zt) this.d, this.e, (C0761aM) obj);
        }
    }

    public /* synthetic */ C3236h1(InterfaceC1235gR interfaceC1235gR, long j, InterfaceC0721Zt interfaceC0721Zt, ZI zi) {
        this.c = interfaceC1235gR;
        this.b = j;
        this.d = interfaceC0721Zt;
        this.e = zi;
    }
}
