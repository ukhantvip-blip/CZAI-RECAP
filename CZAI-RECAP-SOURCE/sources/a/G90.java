package a;

import com.recapai.app.data.TranscriptionRepository;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G90 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f448a;
    public final /* synthetic */ InterfaceC1274gz b;
    public final /* synthetic */ InterfaceC1035du c;
    public final /* synthetic */ String d;
    public final /* synthetic */ float e;

    public /* synthetic */ G90(InterfaceC1274gz interfaceC1274gz, InterfaceC1035du interfaceC1035du, String str, float f, int i) {
        this.f448a = i;
        this.b = interfaceC1274gz;
        this.c = interfaceC1035du;
        this.d = str;
        this.e = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f448a) {
            case 0:
                TranscriptionRepository.transcribeLongVideo$lambda$37$lambda$36(this.b, this.c, this.d, this.e);
                break;
            default:
                TranscriptionRepository.transcribeWithGroq$lambda$16$lambda$15(this.b, this.c, this.d, this.e);
                break;
        }
    }
}
