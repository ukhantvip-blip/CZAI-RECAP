package com.recapai.app.ui.screens;

import a.InterfaceC0695Yt;
import a.InterfaceC2608y40;
import android.content.Context;

/* JADX INFO: renamed from: com.recapai.app.ui.screens.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3229f0 implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3204a;
    public final /* synthetic */ String b;
    public final /* synthetic */ InterfaceC0695Yt c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ InterfaceC2608y40 f;
    public final /* synthetic */ InterfaceC2608y40 g;
    public final /* synthetic */ InterfaceC2608y40 h;

    public /* synthetic */ C3229f0(String str, Context context, InterfaceC2608y40 interfaceC2608y40, InterfaceC2608y40 interfaceC2608y41, InterfaceC2608y40 interfaceC2608y42, int i, String str2, InterfaceC0695Yt interfaceC0695Yt) {
        this.f3204a = i;
        this.b = str;
        this.c = interfaceC0695Yt;
        this.d = str2;
        this.e = context;
        this.f = interfaceC2608y40;
        this.g = interfaceC2608y41;
        this.h = interfaceC2608y42;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        int i = this.f3204a;
        InterfaceC2608y40 interfaceC2608y40 = this.g;
        InterfaceC2608y40 interfaceC2608y41 = this.h;
        String str = this.b;
        InterfaceC0695Yt interfaceC0695Yt = this.c;
        String str2 = this.d;
        Context context = this.e;
        InterfaceC2608y40 interfaceC2608y42 = this.f;
        switch (i) {
            case 0:
                return ProjectDetailScreenKt$ProjectDetailScreen$7$3$2$1$10.invoke$lambda$1$lambda$0(str, interfaceC0695Yt, str2, context, interfaceC2608y42, interfaceC2608y40, interfaceC2608y41);
            case 1:
                return ProjectDetailScreenKt$ProjectDetailScreen$7$3$2$1$4.invoke$lambda$1$lambda$0(str, interfaceC0695Yt, str2, context, interfaceC2608y42, interfaceC2608y40, interfaceC2608y41);
            case 2:
                return ProjectDetailScreenKt$ProjectDetailScreen$7$3$2$1$6.invoke$lambda$1$lambda$0(str, interfaceC0695Yt, str2, context, interfaceC2608y42, interfaceC2608y40, interfaceC2608y41);
            default:
                return ProjectDetailScreenKt$ProjectDetailScreen$7$3$2$1$8.invoke$lambda$1$lambda$0(str, interfaceC0695Yt, str2, context, interfaceC2608y42, interfaceC2608y40, interfaceC2608y41);
        }
    }
}
