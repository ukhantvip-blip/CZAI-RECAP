package com.recapai.app.ui.screens;

import a.AbstractC1247gb0;
import a.C0319Kg;
import a.C1169fb0;
import a.C1800nh;
import a.C2258tb0;
import a.E80;
import a.InterfaceC1035du;
import a.InterfaceC1411ih;
import com.recapai.app.ui.theme.RecapTheme;

/* JADX INFO: loaded from: classes2.dex */
public final class ComposableSingletons$EpisodeMakerPremiumKt {
    public static final ComposableSingletons$EpisodeMakerPremiumKt INSTANCE = new ComposableSingletons$EpisodeMakerPremiumKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static InterfaceC1035du f22lambda1 = new C0319Kg(-852919454, new InterfaceC1035du() { // from class: com.recapai.app.ui.screens.ComposableSingletons$EpisodeMakerPremiumKt$lambda-1$1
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
            E80.b("Episode Maker", null, RecapTheme.INSTANCE.getPalette(interfaceC1411ih, 6).m545getTextPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C1169fb0) ((C1800nh) interfaceC1411ih).n(AbstractC1247gb0.f1870a)).g, interfaceC1411ih, 6, 0, 65530);
        }
    }, false);

    /* JADX INFO: renamed from: getLambda-1$app_userRelease, reason: not valid java name */
    public final InterfaceC1035du m62getLambda1$app_userRelease() {
        return f22lambda1;
    }
}
