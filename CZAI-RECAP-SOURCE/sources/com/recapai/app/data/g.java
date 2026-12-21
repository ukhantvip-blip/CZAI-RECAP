package com.recapai.app.data;

import a.InterfaceC0695Yt;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3060a;
    public final /* synthetic */ CutterWorkRunner b;

    public /* synthetic */ g(CutterWorkRunner cutterWorkRunner, int i) {
        this.f3060a = i;
        this.b = cutterWorkRunner;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f3060a) {
            case 0:
                return Boolean.valueOf(CutterWorkRunner.AnonymousClass3.invokeSuspend$lambda$8$lambda$6$lambda$5$lambda$4(this.b));
            case 1:
                return Boolean.valueOf(CutterWorkRunner$runCutter$files$1.invokeSuspend$lambda$0(this.b));
            case 2:
                return Boolean.valueOf(CutterWorkRunner$runRenderCutter$files$1.invokeSuspend$lambda$0(this.b));
            case 3:
                return Boolean.valueOf(CutterWorkRunner$runRenderCutter$written$1.invokeSuspend$lambda$0(this.b));
            default:
                return Boolean.valueOf(CutterWorkRunner.C28003.invokeSuspend$lambda$4(this.b));
        }
    }
}
