package a;

import com.recapai.app.ui.components.StepRowKt;
import com.recapai.app.ui.components.TranscriptionStepperKt;
import com.recapai.app.ui.theme.Part1Colors;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class U40 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1206a = 0;
    public final /* synthetic */ Part1Colors b;
    public final /* synthetic */ float c;

    public /* synthetic */ U40(float f, Part1Colors part1Colors) {
        this.c = f;
        this.b = part1Colors;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f1206a) {
            case 0:
                return StepRowKt.ActiveBadge_RIQooxk$lambda$23$lambda$22$lambda$21(this.c, this.b, (InterfaceC0952co) obj);
            default:
                return TranscriptionStepperKt.StepperDot$lambda$9$lambda$7$lambda$6(this.b, this.c, (InterfaceC0952co) obj);
        }
    }

    public /* synthetic */ U40(Part1Colors part1Colors, float f) {
        this.b = part1Colors;
        this.c = f;
    }
}
