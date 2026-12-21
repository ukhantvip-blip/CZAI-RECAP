package com.recapai.app.data;

import a.C2166sP;
import a.InterfaceC1035du;
import a.InterfaceC1274gz;
import android.os.Handler;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3057a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d(Handler handler, InterfaceC1274gz interfaceC1274gz, InterfaceC1035du interfaceC1035du) {
        this.f3057a = 5;
        this.b = handler;
        this.d = interfaceC1274gz;
        this.c = interfaceC1035du;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3057a) {
            case 0:
                return ApiTranslationRunner$translateParallel$2$1$1$outcome$1.invokeSuspend$lambda$1((ConcurrentHashMap) this.b, (C2166sP) this.c, (ConcurrentHashMap) this.d, (AutoCandidate) obj, (String) obj2);
            case 1:
                return ApiTranslationRunner$translateParallel$2$1$1$outcome$2.invokeSuspend$lambda$1((ConcurrentHashMap) this.b, (C2166sP) this.c, (ConcurrentHashMap) this.d, (AutoCandidate) obj, (String) obj2);
            case 2:
                return ApiTranslationRunner$translateParallel$2$1$1$outcome$3.invokeSuspend$lambda$1((ConcurrentHashMap) this.b, (C2166sP) this.c, (ConcurrentHashMap) this.d, (AutoCandidate) obj, (String) obj2);
            case 3:
                return ApiTranslationRunner$translateSequential$outcome$1.invokeSuspend$lambda$1((ConcurrentHashMap) this.b, (C2166sP) this.c, (ConcurrentHashMap) this.d, (AutoCandidate) obj, (String) obj2);
            case 4:
                return ApiTranslationRunner$translateSequential$outcome$2.invokeSuspend$lambda$1((ConcurrentHashMap) this.b, (C2166sP) this.c, (ConcurrentHashMap) this.d, (AutoCandidate) obj, (String) obj2);
            default:
                return TranscriptionRepository.C28732.invokeSuspend$lambda$1((Handler) this.b, (InterfaceC1274gz) this.d, (InterfaceC1035du) this.c, ((Long) obj).longValue(), ((Long) obj2).longValue());
        }
    }

    public /* synthetic */ d(ConcurrentHashMap concurrentHashMap, C2166sP c2166sP, ConcurrentHashMap concurrentHashMap2, int i) {
        this.f3057a = i;
        this.b = concurrentHashMap;
        this.c = c2166sP;
        this.d = concurrentHashMap2;
    }
}
