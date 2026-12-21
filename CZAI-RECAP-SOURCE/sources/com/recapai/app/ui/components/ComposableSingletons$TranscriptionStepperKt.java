package com.recapai.app.ui.components;

import a.AbstractC0155Dy;
import a.AbstractC2438vw;
import a.C0319Kg;
import a.C1800nh;
import a.C2258tb0;
import a.DH;
import a.InterfaceC1113eu;
import a.InterfaceC1411ih;
import a.InterfaceC1876of;

/* JADX INFO: loaded from: classes2.dex */
public final class ComposableSingletons$TranscriptionStepperKt {
    public static final ComposableSingletons$TranscriptionStepperKt INSTANCE = new ComposableSingletons$TranscriptionStepperKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static InterfaceC1113eu f9lambda1 = new C0319Kg(-1015593530, new InterfaceC1113eu() { // from class: com.recapai.app.ui.components.ComposableSingletons$TranscriptionStepperKt$lambda-1$1
        @Override // a.InterfaceC1113eu
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((InterfaceC1876of) obj, (InterfaceC1411ih) obj2, ((Number) obj3).intValue());
            return C2258tb0.f2566a;
        }

        public final void invoke(InterfaceC1876of interfaceC1876of, InterfaceC1411ih interfaceC1411ih, int i) {
            AbstractC0155Dy.u(interfaceC1876of, "$this$SectionCard");
            if ((i & 17) == 16) {
                C1800nh c1800nh = (C1800nh) interfaceC1411ih;
                if (c1800nh.H()) {
                    c1800nh.V();
                    return;
                }
            }
            TranscriptionStepperKt.m31ShimmerBarziNgDLE(0.75f, 14, interfaceC1411ih, 54);
            AbstractC2438vw.g(interfaceC1411ih, androidx.compose.foundation.layout.d.n(DH.b, 8));
            TranscriptionStepperKt.m31ShimmerBarziNgDLE(0.45f, 12, interfaceC1411ih, 54);
        }
    }, false);

    /* JADX INFO: renamed from: getLambda-1$app_userRelease, reason: not valid java name */
    public final InterfaceC1113eu m21getLambda1$app_userRelease() {
        return f9lambda1;
    }
}
