package com.recapai.app.ui.screens.support;

import a.AbstractC0155Dy;
import a.AbstractC1194fx;
import a.C0150Dt;
import a.C0319Kg;
import a.C1800nh;
import a.C2258tb0;
import a.DX;
import a.E80;
import a.InterfaceC1113eu;
import a.InterfaceC1411ih;

/* JADX INFO: loaded from: classes2.dex */
public final class ComposableSingletons$SupportProofScreenKt {
    public static final ComposableSingletons$SupportProofScreenKt INSTANCE = new ComposableSingletons$SupportProofScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static InterfaceC1113eu f103lambda1 = new C0319Kg(1751074772, new InterfaceC1113eu() { // from class: com.recapai.app.ui.screens.support.ComposableSingletons$SupportProofScreenKt$lambda-1$1
        @Override // a.InterfaceC1113eu
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((DX) obj, (InterfaceC1411ih) obj2, ((Number) obj3).intValue());
            return C2258tb0.f2566a;
        }

        public final void invoke(DX dx, InterfaceC1411ih interfaceC1411ih, int i) {
            AbstractC0155Dy.u(dx, "$this$TextButton");
            if ((i & 17) == 16) {
                C1800nh c1800nh = (C1800nh) interfaceC1411ih;
                if (c1800nh.H()) {
                    c1800nh.V();
                    return;
                }
            }
            long jI = AbstractC1194fx.I(14);
            C0150Dt c0150Dt = C0150Dt.b;
            E80.b("Change", null, SupportDesignKt.supportColors(interfaceC1411ih, 0).m327getInk0d7_KjU(), jI, null, C0150Dt.f, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC1411ih, 199686, 0, 131026);
        }
    }, false);

    /* JADX INFO: renamed from: getLambda-1$app_userRelease, reason: not valid java name */
    public final InterfaceC1113eu m245getLambda1$app_userRelease() {
        return f103lambda1;
    }
}
