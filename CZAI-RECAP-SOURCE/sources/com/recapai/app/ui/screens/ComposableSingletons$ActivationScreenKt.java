package com.recapai.app.ui.screens;

import a.C0319Kg;
import a.C1800nh;
import a.C2258tb0;
import a.E80;
import a.InterfaceC1035du;
import a.InterfaceC1411ih;

/* JADX INFO: loaded from: classes2.dex */
public final class ComposableSingletons$ActivationScreenKt {
    public static final ComposableSingletons$ActivationScreenKt INSTANCE = new ComposableSingletons$ActivationScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static InterfaceC1035du f11lambda1 = new C0319Kg(1419613529, new InterfaceC1035du() { // from class: com.recapai.app.ui.screens.ComposableSingletons$ActivationScreenKt$lambda-1$1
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
            E80.b("License key", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC1411ih, 6, 0, 131070);
        }
    }, false);

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    public static InterfaceC1035du f12lambda2 = new C0319Kg(-927623334, new InterfaceC1035du() { // from class: com.recapai.app.ui.screens.ComposableSingletons$ActivationScreenKt$lambda-2$1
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
            E80.b("XXXX-XXXX", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC1411ih, 6, 0, 131070);
        }
    }, false);

    /* JADX INFO: renamed from: getLambda-1$app_userRelease, reason: not valid java name */
    public final InterfaceC1035du m51getLambda1$app_userRelease() {
        return f11lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_userRelease, reason: not valid java name */
    public final InterfaceC1035du m52getLambda2$app_userRelease() {
        return f12lambda2;
    }
}
