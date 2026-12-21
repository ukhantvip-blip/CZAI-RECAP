package com.recapai.app.ui.screens;

import a.AbstractC0155Dy;
import a.AbstractC2205sx;
import a.C0319Kg;
import a.C1800nh;
import a.C2258tb0;
import a.DH;
import a.InterfaceC1113eu;
import a.InterfaceC1411ih;
import a.InterfaceC1998qC;

/* JADX INFO: loaded from: classes2.dex */
public final class ComposableSingletons$AutoProgressScreenKt {
    public static final ComposableSingletons$AutoProgressScreenKt INSTANCE = new ComposableSingletons$AutoProgressScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static InterfaceC1113eu f13lambda1 = new C0319Kg(532477091, new InterfaceC1113eu() { // from class: com.recapai.app.ui.screens.ComposableSingletons$AutoProgressScreenKt$lambda-1$1
        @Override // a.InterfaceC1113eu
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((InterfaceC1998qC) obj, (InterfaceC1411ih) obj2, ((Number) obj3).intValue());
            return C2258tb0.f2566a;
        }

        public final void invoke(InterfaceC1998qC interfaceC1998qC, InterfaceC1411ih interfaceC1411ih, int i) {
            AbstractC0155Dy.u(interfaceC1998qC, "$this$item");
            if ((i & 17) == 16) {
                C1800nh c1800nh = (C1800nh) interfaceC1411ih;
                if (c1800nh.H()) {
                    c1800nh.V();
                    return;
                }
            }
            AutoProgressScreenKt.AutoProgressListSectionHeader("IN PROGRESS", AbstractC2205sx.b0(DH.b, "list-section-in-progress"), interfaceC1411ih, 54, 0);
        }
    }, false);

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    public static InterfaceC1113eu f14lambda2 = new C0319Kg(-419066598, new InterfaceC1113eu() { // from class: com.recapai.app.ui.screens.ComposableSingletons$AutoProgressScreenKt$lambda-2$1
        @Override // a.InterfaceC1113eu
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((InterfaceC1998qC) obj, (InterfaceC1411ih) obj2, ((Number) obj3).intValue());
            return C2258tb0.f2566a;
        }

        public final void invoke(InterfaceC1998qC interfaceC1998qC, InterfaceC1411ih interfaceC1411ih, int i) {
            AbstractC0155Dy.u(interfaceC1998qC, "$this$item");
            if ((i & 17) == 16) {
                C1800nh c1800nh = (C1800nh) interfaceC1411ih;
                if (c1800nh.H()) {
                    c1800nh.V();
                    return;
                }
            }
            AutoProgressScreenKt.AutoProgressListSectionHeader("COMPLETED", AbstractC2205sx.b0(DH.b, "list-section-completed"), interfaceC1411ih, 54, 0);
        }
    }, false);

    /* JADX INFO: renamed from: getLambda-1$app_userRelease, reason: not valid java name */
    public final InterfaceC1113eu m53getLambda1$app_userRelease() {
        return f13lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_userRelease, reason: not valid java name */
    public final InterfaceC1113eu m54getLambda2$app_userRelease() {
        return f14lambda2;
    }
}
