package com.recapai.app.ui.screens;

import a.AbstractC2049qw;
import a.AbstractC2504wk;
import a.C0319Kg;
import a.C0576Ue;
import a.C1800nh;
import a.C2258tb0;
import a.InterfaceC1035du;
import a.InterfaceC1411ih;

/* JADX INFO: loaded from: classes2.dex */
public final class ComposableSingletons$EpisodeMakerProgressKt {
    public static final ComposableSingletons$EpisodeMakerProgressKt INSTANCE = new ComposableSingletons$EpisodeMakerProgressKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static InterfaceC1035du f23lambda1 = new C0319Kg(-1576678864, new InterfaceC1035du() { // from class: com.recapai.app.ui.screens.ComposableSingletons$EpisodeMakerProgressKt$lambda-1$1
        @Override // a.InterfaceC1035du
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((InterfaceC1411ih) obj, ((Number) obj2).intValue());
            return C2258tb0.f2566a;
        }

        public final void invoke(InterfaceC1411ih interfaceC1411ih, int i) {
            if ((i & 3) == 2) {
                C1800nh c1800nh = (C1800nh) interfaceC1411ih;
                if (c1800nh.H()) {
                    c1800nh.V();
                    return;
                }
            }
            AbstractC2049qw.a(AbstractC2504wk.s(), "Back", null, C0576Ue.c, interfaceC1411ih, 3120, 4);
        }
    }, false);

    /* JADX INFO: renamed from: getLambda-1$app_userRelease, reason: not valid java name */
    public final InterfaceC1035du m63getLambda1$app_userRelease() {
        return f23lambda1;
    }
}
