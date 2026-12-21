package a;

import com.recapai.app.domain.model.StepStatus;
import com.recapai.app.ui.components.PremiumPopupKt;
import com.recapai.app.ui.components.StatusPillKt;
import com.recapai.app.ui.screens.TranslationProgressCardKt;
import com.recapai.app.ui.screens.TranslationRunCardState;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KR implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f659a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ KR(StepStatus stepStatus, GH gh, boolean z, int i, int i2) {
        this.f659a = 1;
        this.e = stepStatus;
        this.f = gh;
        this.b = z;
        this.c = i;
        this.d = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f659a) {
            case 0:
                return PremiumPopupKt.PremiumPopup$lambda$10((InterfaceC0695Yt) this.e, this.b, (InterfaceC1035du) this.f, this.c, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            case 1:
                return StatusPillKt.StatusPill$lambda$1((StepStatus) this.e, (GH) this.f, this.b, this.c, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return TranslationProgressCardKt.TranslationRunProgressCard$lambda$4((TranslationRunCardState) this.e, this.b, (GH) this.f, this.c, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ KR(Object obj, boolean z, Object obj2, int i, int i2, int i3) {
        this.f659a = i3;
        this.e = obj;
        this.b = z;
        this.f = obj2;
        this.c = i;
        this.d = i2;
    }
}
