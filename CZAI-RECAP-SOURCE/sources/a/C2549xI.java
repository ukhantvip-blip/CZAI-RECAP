package a;

import com.recapai.app.data.local.TranscriptSegmentEntity;
import com.recapai.app.ui.components.TranscriptionStepperKt;
import com.recapai.app.ui.screens.MusicWaveformViewKt;

/* JADX INFO: renamed from: a.xI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2549xI implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2778a;
    public final /* synthetic */ int b;
    public final /* synthetic */ GH c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ C2549xI(int i, Object obj, GH gh, int i2, int i3, int i4) {
        this.f2778a = i4;
        this.b = i;
        this.f = obj;
        this.c = gh;
        this.d = i2;
        this.e = i3;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2778a) {
            case 0:
                return MusicWaveformViewKt.MusicVolumeSlider$lambda$34(this.b, (InterfaceC0721Zt) this.f, this.c, this.d, this.e, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return TranscriptionStepperKt.TranscriptionSegmentCard$lambda$31(this.b, (TranscriptSegmentEntity) this.f, this.c, this.d, this.e, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }
}
