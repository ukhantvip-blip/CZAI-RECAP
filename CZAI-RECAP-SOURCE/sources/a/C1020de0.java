package a;

import com.recapai.app.data.VoiceoverRepository;

/* JADX INFO: renamed from: a.de0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1020de0 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1727a;
    public final /* synthetic */ VoiceoverRepository b;
    public final /* synthetic */ String c;
    public final /* synthetic */ InterfaceC1274gz d;

    public /* synthetic */ C1020de0(VoiceoverRepository voiceoverRepository, String str, C2062r40 c2062r40, int i) {
        this.f1727a = i;
        this.b = voiceoverRepository;
        this.c = str;
        this.d = c2062r40;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        switch (this.f1727a) {
            case 0:
                return VoiceoverRepository.startVoiceoverBackground$lambda$15(this.b, this.c, (C2062r40) this.d, th);
            case 1:
                return VoiceoverRepository.startVoxCpmBackground$lambda$93(this.b, this.c, (C2062r40) this.d, th);
            default:
                return VoiceoverRepository.startNaraBackground$lambda$23(this.b, this.c, (C2062r40) this.d, th);
        }
    }
}
