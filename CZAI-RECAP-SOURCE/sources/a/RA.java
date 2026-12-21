package a;

import com.recapai.app.data.TranscriptionStage;
import com.recapai.app.ui.components.LaunchRiseOverlayKt;
import com.recapai.app.ui.screens.LicenseScreensCommonKt;
import com.recapai.app.ui.screens.TranscriptionProgressViewsKt;
import com.recapai.app.ui.screens.TranslationScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RA implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1033a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ RA(TranscriptionStage transcriptionStage, boolean z, boolean z2, GH gh, int i, int i2) {
        this.f1033a = 2;
        this.b = transcriptionStage;
        this.c = z;
        this.d = z2;
        this.g = gh;
        this.e = i;
        this.f = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1033a) {
            case 0:
                return LaunchRiseOverlayKt.LaunchRiseOverlay$lambda$29(this.c, this.d, (InterfaceC0695Yt) this.b, (InterfaceC0695Yt) this.g, this.e, this.f, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            case 1:
                return LicenseScreensCommonKt.LicenseGradientButton$lambda$3((String) this.g, (InterfaceC0695Yt) this.b, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            case 2:
                return TranscriptionProgressViewsKt.StageChips$lambda$2((TranscriptionStage) this.b, this.c, this.d, (GH) this.g, this.e, this.f, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return TranslationScreenKt.ImportJsonButton$lambda$197(this.c, this.d, (InterfaceC0695Yt) this.b, (GH) this.g, this.e, this.f, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ RA(String str, InterfaceC0695Yt interfaceC0695Yt, boolean z, boolean z2, int i, int i2) {
        this.f1033a = 1;
        this.g = str;
        this.b = interfaceC0695Yt;
        this.c = z;
        this.d = z2;
        this.e = i;
        this.f = i2;
    }

    public /* synthetic */ RA(boolean z, boolean z2, InterfaceC0695Yt interfaceC0695Yt, Object obj, int i, int i2, int i3) {
        this.f1033a = i3;
        this.c = z;
        this.d = z2;
        this.b = interfaceC0695Yt;
        this.g = obj;
        this.e = i;
        this.f = i2;
    }
}
