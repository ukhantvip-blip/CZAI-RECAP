package com.recapai.app.data;

import a.InterfaceC0721Zt;
import com.recapai.app.data.remote.GroqServerStage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3070a;
    public final /* synthetic */ TranscriptionRepository b;
    public final /* synthetic */ String c;

    public /* synthetic */ q(TranscriptionRepository transcriptionRepository, String str, int i) {
        this.f3070a = i;
        this.b = transcriptionRepository;
        this.c = str;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3070a) {
            case 0:
                return TranscriptionRepository$runLongVideoParts$2$1$1.invokeSuspend$lambda$0(this.b, this.c, (GroqServerStage) obj);
            default:
                return TranscriptionRepository.AnonymousClass3.invokeSuspend$lambda$3(this.b, this.c, ((Boolean) obj).booleanValue());
        }
    }
}
