package a;

import com.recapai.app.ui.screens.ThumbnailMakerScreenKt;
import com.recapai.app.ui.screens.VideoImportScreenKt;
import com.recapai.app.ui.screens.VoiceOverScreenKt;
import com.recapai.app.ui.screens.keys.SuspendedLockedCardKt;

/* JADX INFO: renamed from: a.j60, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1443j60 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1994a;
    public final /* synthetic */ int b;

    public /* synthetic */ C1443j60(int i, int i2) {
        this.f1994a = i2;
        this.b = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f1994a;
        InterfaceC1411ih interfaceC1411ih = (InterfaceC1411ih) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                return SuspendedLockedCardKt.SuspendedLockedCardDarkPreview$lambda$16(this.b, interfaceC1411ih, iIntValue);
            case 1:
                return ThumbnailMakerScreenKt.ThumbnailGradientProgressBar$lambda$30(this.b, interfaceC1411ih, iIntValue);
            case 2:
                return VideoImportScreenKt.WaitingCard$lambda$44(this.b, interfaceC1411ih, iIntValue);
            default:
                return VoiceOverScreenKt.VoiceGeneratingChip$lambda$232(this.b, interfaceC1411ih, iIntValue);
        }
    }
}
