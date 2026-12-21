package a;

import com.recapai.app.ui.components.StepRowKt;
import com.recapai.app.ui.components.TranscriptionStepperKt;
import com.recapai.app.ui.screens.TranslationProgressCardKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class T40 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1149a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ T40(Object obj, boolean z, int i, int i2) {
        this.f1149a = i2;
        this.d = obj;
        this.b = z;
        this.c = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f1149a;
        InterfaceC1411ih interfaceC1411ih = (InterfaceC1411ih) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                return StepRowKt.StepProgressBar$lambda$32((Float) this.d, this.b, this.c, interfaceC1411ih, iIntValue);
            case 1:
                return TranscriptionStepperKt.StatusTextWithDots$lambda$14((String) this.d, this.b, this.c, interfaceC1411ih, iIntValue);
            default:
                return TranslationProgressCardKt.StepConnector$lambda$15((DX) this.d, this.b, this.c, interfaceC1411ih, iIntValue);
        }
    }
}
