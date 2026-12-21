package com.recapai.app.ui.screens.combine;

import a.AbstractC0155Dy;
import a.AbstractC2049qw;
import a.BG;
import a.C0319Kg;
import a.C0576Ue;
import a.C1800nh;
import a.C2258tb0;
import a.DH;
import a.DX;
import a.E80;
import a.InterfaceC1035du;
import a.InterfaceC1113eu;
import a.InterfaceC1411ih;
import androidx.compose.foundation.layout.d;

/* JADX INFO: loaded from: classes2.dex */
public final class ComposableSingletons$CombineClipsScreenKt {
    public static final ComposableSingletons$CombineClipsScreenKt INSTANCE = new ComposableSingletons$CombineClipsScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static InterfaceC1113eu f100lambda1 = new C0319Kg(1779697329, new InterfaceC1113eu() { // from class: com.recapai.app.ui.screens.combine.ComposableSingletons$CombineClipsScreenKt$lambda-1$1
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
            E80.b("OK", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC1411ih, 6, 0, 131070);
        }
    }, false);

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    public static InterfaceC1035du f101lambda2 = new C0319Kg(-2002115318, new InterfaceC1035du() { // from class: com.recapai.app.ui.screens.combine.ComposableSingletons$CombineClipsScreenKt$lambda-2$1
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
            E80.b("ပေါင်းလို့ မရပါ", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC1411ih, 6, 0, 131070);
        }
    }, false);

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    public static InterfaceC1035du f102lambda3 = new C0319Kg(1511802508, new InterfaceC1035du() { // from class: com.recapai.app.ui.screens.combine.ComposableSingletons$CombineClipsScreenKt$lambda-3$1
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
            AbstractC2049qw.a(BG.m0(), "Add more videos", d.n(DH.b, 20), C0576Ue.c, interfaceC1411ih, 3504, 0);
        }
    }, false);

    /* JADX INFO: renamed from: getLambda-1$app_userRelease, reason: not valid java name */
    public final InterfaceC1113eu m241getLambda1$app_userRelease() {
        return f100lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_userRelease, reason: not valid java name */
    public final InterfaceC1035du m242getLambda2$app_userRelease() {
        return f101lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_userRelease, reason: not valid java name */
    public final InterfaceC1035du m243getLambda3$app_userRelease() {
        return f102lambda3;
    }
}
