package a;

import com.recapai.app.ui.components.Part1ComponentsKt;
import com.recapai.app.ui.screens.ProjectDetailScreenKt;
import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.screens.TranslationScreenKt;
import com.recapai.app.ui.screens.VideoImportScreenKt;
import com.recapai.app.ui.screens.VoiceOverScreenKt;
import com.recapai.app.ui.screens.support.SupportProofScreenKt;

/* JADX INFO: renamed from: a.oP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1855oP implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2287a;
    public final /* synthetic */ long b;

    public /* synthetic */ C1855oP(long j, int i) {
        this.f2287a = i;
        this.b = j;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f2287a) {
            case 0:
                return Part1ComponentsKt.WaveformIcon_3J_VO9M$lambda$9$lambda$8(this.b, (InterfaceC0952co) obj);
            case 1:
                return ProjectDetailScreenKt.ProjectDetailScreen$lambda$45$lambda$44$lambda$43(this.b, (InterfaceC0952co) obj);
            case 2:
                return RenderScreenKt.Step5TopGlow$lambda$566$lambda$565(this.b, (InterfaceC0952co) obj);
            case 3:
                return SupportProofScreenKt.SupportScreenshotCard$lambda$39$lambda$38(this.b, (InterfaceC0952co) obj);
            case 4:
                return TranslationScreenKt.TranslationScreen$lambda$120$lambda$119$lambda$118(this.b, (InterfaceC0952co) obj);
            case 5:
                return VideoImportScreenKt.dashedBorder_4WTKRHQ$lambda$39(this.b, (InterfaceC0952co) obj);
            default:
                return VoiceOverScreenKt.VoiceOverScreen$lambda$81$lambda$80$lambda$79(this.b, (InterfaceC0952co) obj);
        }
    }
}
