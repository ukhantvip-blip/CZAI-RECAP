package a;

import com.recapai.app.data.TranscriptionProgressState;
import com.recapai.app.data.TranscriptionRepository;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F90 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f391a;
    public final /* synthetic */ int b;

    public /* synthetic */ F90(int i, int i2) {
        this.f391a = i2;
        this.b = i;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f391a) {
            case 0:
                return TranscriptionRepository.runLongVideoParts$markSending$lambda$56(this.b, (TranscriptionProgressState) obj);
            default:
                return TranscriptionRepository.runLongVideoParts$markFailed$lambda$54(this.b, (TranscriptionProgressState) obj);
        }
    }
}
