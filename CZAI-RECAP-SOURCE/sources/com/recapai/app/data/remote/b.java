package com.recapai.app.data.remote;

import a.InterfaceC1567ki;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3073a = 0;
    public final /* synthetic */ InterfaceC1567ki b;
    public final /* synthetic */ Serializable c;

    public /* synthetic */ b(InterfaceC1567ki interfaceC1567ki, String str) {
        this.b = interfaceC1567ki;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3073a) {
            case 0:
                WebViewTtsClient.Bridge.onError$lambda$6$lambda$5(this.b, (String) this.c);
                break;
            default:
                WebViewTtsClient.Bridge.onComplete$lambda$4$lambda$3((byte[]) this.c, this.b);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ b(byte[] bArr, InterfaceC1567ki interfaceC1567ki) {
        this.c = bArr;
        this.b = interfaceC1567ki;
    }
}
