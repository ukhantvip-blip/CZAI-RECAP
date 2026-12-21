package a;

import com.recapai.app.ui.components.VoicePickerComponentsKt;
import com.recapai.app.ui.screens.BetterModeToggleCardKt;
import com.recapai.app.ui.screens.HomeScreenKt;
import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.theme.Part1Colors;

/* JADX INFO: renamed from: a.xa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2567xa implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2792a;
    public final /* synthetic */ Part1Colors b;

    public /* synthetic */ C2567xa(Part1Colors part1Colors, int i) {
        this.f2792a = i;
        this.b = part1Colors;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f2792a) {
            case 0:
                return BetterModeToggleCardKt.UprightCrownMark$lambda$13$lambda$12(this.b, (InterfaceC0952co) obj);
            case 1:
                return HomeScreenKt.PlanCrownIcon$lambda$158$lambda$150$lambda$149(this.b, (InterfaceC0952co) obj);
            case 2:
                return HomeScreenKt.SupportDaysChip$lambda$32$lambda$31(this.b, (InterfaceC0952co) obj);
            case 3:
                return RenderScreenKt.Phase1CtaBar_x3qM97A$lambda$350$lambda$349(this.b, (InterfaceC0952co) obj);
            case 4:
                return RenderScreenKt.Phase1CtaBar_x3qM97A$lambda$353$lambda$352(this.b, (InterfaceC0952co) obj);
            default:
                return VoicePickerComponentsKt.VoiceRow$lambda$61$lambda$60$lambda$59$lambda$55$lambda$54(this.b, (InterfaceC0952co) obj);
        }
    }
}
