package com.recapai.app.ui.components;

import a.AbstractC0155Dy;
import a.AbstractC0673Xx;
import a.AbstractC2049qw;
import a.AbstractC2504wk;
import a.C0319Kg;
import a.C1800nh;
import a.C2258tb0;
import a.DX;
import a.InterfaceC1035du;
import a.InterfaceC1113eu;
import a.InterfaceC1411ih;
import com.recapai.app.ui.theme.RecapTheme;

/* JADX INFO: loaded from: classes2.dex */
public final class ComposableSingletons$RecapTopBarKt {
    public static final ComposableSingletons$RecapTopBarKt INSTANCE = new ComposableSingletons$RecapTopBarKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static InterfaceC1035du f4lambda1 = new C0319Kg(1885489519, new InterfaceC1035du() { // from class: com.recapai.app.ui.components.ComposableSingletons$RecapTopBarKt$lambda-1$1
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
            RecapTopBarKt.BrandTitle(interfaceC1411ih, 0);
        }
    }, false);

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    public static InterfaceC1113eu f5lambda2 = new C0319Kg(1363105090, new InterfaceC1113eu() { // from class: com.recapai.app.ui.components.ComposableSingletons$RecapTopBarKt$lambda-2$1
        @Override // a.InterfaceC1113eu
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((DX) obj, (InterfaceC1411ih) obj2, ((Number) obj3).intValue());
            return C2258tb0.f2566a;
        }

        public final void invoke(DX dx, InterfaceC1411ih interfaceC1411ih, int i) {
            AbstractC0155Dy.u(dx, "<this>");
            if ((i & 17) == 16) {
                C1800nh c1800nh = (C1800nh) interfaceC1411ih;
                if (c1800nh.H()) {
                    c1800nh.V();
                }
            }
        }
    }, false);

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    public static InterfaceC1035du f6lambda3 = new C0319Kg(1618701462, new InterfaceC1035du() { // from class: com.recapai.app.ui.components.ComposableSingletons$RecapTopBarKt$lambda-3$1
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
            AbstractC2049qw.a(AbstractC0673Xx.A(), "Open menu", null, RecapTheme.INSTANCE.getPalette(interfaceC1411ih, 6).m545getTextPrimary0d7_KjU(), interfaceC1411ih, 48, 4);
        }
    }, false);

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    public static InterfaceC1035du f7lambda4 = new C0319Kg(346783423, new InterfaceC1035du() { // from class: com.recapai.app.ui.components.ComposableSingletons$RecapTopBarKt$lambda-4$1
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
            AbstractC2049qw.a(AbstractC2504wk.s(), "Back", null, RecapTheme.INSTANCE.getPalette(interfaceC1411ih, 6).m545getTextPrimary0d7_KjU(), interfaceC1411ih, 48, 4);
        }
    }, false);

    /* JADX INFO: renamed from: getLambda-1$app_userRelease, reason: not valid java name */
    public final InterfaceC1035du m16getLambda1$app_userRelease() {
        return f4lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_userRelease, reason: not valid java name */
    public final InterfaceC1113eu m17getLambda2$app_userRelease() {
        return f5lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_userRelease, reason: not valid java name */
    public final InterfaceC1035du m18getLambda3$app_userRelease() {
        return f6lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_userRelease, reason: not valid java name */
    public final InterfaceC1035du m19getLambda4$app_userRelease() {
        return f7lambda4;
    }
}
