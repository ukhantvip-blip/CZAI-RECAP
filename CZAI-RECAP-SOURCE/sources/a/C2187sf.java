package a;

import com.recapai.app.ui.screens.HomeScreenKt;
import com.recapai.app.ui.screens.combine.CombineAnimationsKt;

/* JADX INFO: renamed from: a.sf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2187sf implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2514a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;

    public /* synthetic */ C2187sf(float f, int i, int i2) {
        this.f2514a = i2;
        this.b = f;
        this.c = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f2514a;
        InterfaceC1411ih interfaceC1411ih = (InterfaceC1411ih) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                return CombineAnimationsKt.AnimatedCombineIcon$lambda$3(this.b, this.c, interfaceC1411ih, iIntValue);
            default:
                return HomeScreenKt.AnimatedClapperIcon$lambda$106(this.b, this.c, interfaceC1411ih, iIntValue);
        }
    }
}
