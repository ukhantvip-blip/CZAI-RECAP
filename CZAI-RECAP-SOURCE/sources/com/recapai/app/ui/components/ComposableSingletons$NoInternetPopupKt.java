package com.recapai.app.ui.components;

import a.AbstractC0155Dy;
import a.C0319Kg;
import a.C1800nh;
import a.C2258tb0;
import a.DX;
import a.E80;
import a.InterfaceC1035du;
import a.InterfaceC1113eu;
import a.InterfaceC1411ih;
import com.recapai.app.data.LlmFailureMessages;

/* JADX INFO: loaded from: classes2.dex */
public final class ComposableSingletons$NoInternetPopupKt {
    public static final ComposableSingletons$NoInternetPopupKt INSTANCE = new ComposableSingletons$NoInternetPopupKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static InterfaceC1113eu f0lambda1 = new C0319Kg(775852296, new InterfaceC1113eu() { // from class: com.recapai.app.ui.components.ComposableSingletons$NoInternetPopupKt$lambda-1$1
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
            E80.b("ပြန်ကြိုးစားမယ်", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC1411ih, 6, 0, 131070);
        }
    }, false);

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    public static InterfaceC1113eu f1lambda2 = new C0319Kg(1263899402, new InterfaceC1113eu() { // from class: com.recapai.app.ui.components.ComposableSingletons$NoInternetPopupKt$lambda-2$1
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
            E80.b("ပိတ်မယ်", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC1411ih, 6, 0, 131070);
        }
    }, false);

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    public static InterfaceC1035du f2lambda3 = new C0319Kg(-1198324593, new InterfaceC1035du() { // from class: com.recapai.app.ui.components.ComposableSingletons$NoInternetPopupKt$lambda-3$1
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
            E80.b(LlmFailureMessages.NO_INTERNET, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC1411ih, 6, 0, 131070);
        }
    }, false);

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    public static InterfaceC1035du f3lambda4 = new C0319Kg(1193182608, new InterfaceC1035du() { // from class: com.recapai.app.ui.components.ComposableSingletons$NoInternetPopupKt$lambda-4$1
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
            E80.b("VPN ဖွင့်ပြီး ပြန်ကြိုးစားပါ", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC1411ih, 6, 0, 131070);
        }
    }, false);

    /* JADX INFO: renamed from: getLambda-1$app_userRelease, reason: not valid java name */
    public final InterfaceC1113eu m12getLambda1$app_userRelease() {
        return f0lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_userRelease, reason: not valid java name */
    public final InterfaceC1113eu m13getLambda2$app_userRelease() {
        return f1lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_userRelease, reason: not valid java name */
    public final InterfaceC1035du m14getLambda3$app_userRelease() {
        return f2lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_userRelease, reason: not valid java name */
    public final InterfaceC1035du m15getLambda4$app_userRelease() {
        return f3lambda4;
    }
}
