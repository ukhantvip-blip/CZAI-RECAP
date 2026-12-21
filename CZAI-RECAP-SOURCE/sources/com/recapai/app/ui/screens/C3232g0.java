package com.recapai.app.ui.screens;

import a.InterfaceC0695Yt;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.recapai.app.ui.screens.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3232g0 implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3207a;
    public final /* synthetic */ SharedPreferences b;

    public /* synthetic */ C3232g0(SharedPreferences sharedPreferences, int i) {
        this.f3207a = i;
        this.b = sharedPreferences;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f3207a) {
            case 0:
                return Boolean.valueOf(ProjectDetailViewModel.AnonymousClass3.invokeSuspend$lambda$0(this.b));
            case 1:
                return ProjectDetailViewModel.AnonymousClass3.invokeSuspend$lambda$1(this.b);
            case 2:
                return Boolean.valueOf(ProjectDetailViewModel.AnonymousClass4.invokeSuspend$lambda$0(this.b));
            default:
                return ProjectDetailViewModel.AnonymousClass4.invokeSuspend$lambda$1(this.b);
        }
    }
}
