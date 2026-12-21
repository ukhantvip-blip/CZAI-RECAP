package a;

import com.recapai.app.ui.screens.SettingsScreenKt;
import com.recapai.app.ui.screens.VoiceOverScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class X00 implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1367a;
    public final /* synthetic */ NF b;
    public final /* synthetic */ ZI c;

    public /* synthetic */ X00(NF nf, ZI zi, int i) {
        this.f1367a = i;
        this.b = nf;
        this.c = zi;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f1367a) {
            case 0:
                return SettingsScreenKt.FontsSettingsScreen$lambda$248$lambda$247(this.b, this.c);
            case 1:
                return SettingsScreenKt.FontsSettingsScreen$lambda$242$lambda$241(this.b, this.c);
            default:
                return VoiceOverScreenKt.VoxcpmPanel$lambda$220$lambda$170$lambda$169(this.b, this.c);
        }
    }
}
