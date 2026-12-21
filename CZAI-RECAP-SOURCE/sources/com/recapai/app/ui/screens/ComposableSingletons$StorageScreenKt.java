package com.recapai.app.ui.screens;

import a.C0319Kg;
import a.C1800nh;
import a.C2258tb0;
import a.E80;
import a.InterfaceC1035du;
import a.InterfaceC1411ih;

/* JADX INFO: loaded from: classes2.dex */
public final class ComposableSingletons$StorageScreenKt {
    public static final ComposableSingletons$StorageScreenKt INSTANCE = new ComposableSingletons$StorageScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static InterfaceC1035du f66lambda1 = new C0319Kg(-284106057, new InterfaceC1035du() { // from class: com.recapai.app.ui.screens.ComposableSingletons$StorageScreenKt$lambda-1$1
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
            E80.b("Free up space?", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC1411ih, 6, 0, 131070);
        }
    }, false);

    /* JADX INFO: renamed from: getLambda-1$app_userRelease, reason: not valid java name */
    public final InterfaceC1035du m106getLambda1$app_userRelease() {
        return f66lambda1;
    }
}
