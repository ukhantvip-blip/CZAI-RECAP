package a;

import com.recapai.app.ui.screens.TranslationScreenKt;
import com.recapai.app.ui.screens.VoiceOverScreenKt;

/* JADX INFO: renamed from: a.xa0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2568xa0 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2793a;
    public final /* synthetic */ C1212g7 b;
    public final /* synthetic */ C1212g7 c;

    public /* synthetic */ C2568xa0(C1212g7 c1212g7, C1212g7 c1212g8, int i) {
        this.f2793a = i;
        this.b = c1212g7;
        this.c = c1212g8;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f2793a) {
            case 0:
                return TranslationScreenKt.fadeUpEntrance$lambda$205$lambda$204(this.b, this.c, (InterfaceC0333Ku) obj);
            default:
                return VoiceOverScreenKt.fadeUpEntranceVoice$lambda$253$lambda$252(this.b, this.c, (InterfaceC0333Ku) obj);
        }
    }
}
