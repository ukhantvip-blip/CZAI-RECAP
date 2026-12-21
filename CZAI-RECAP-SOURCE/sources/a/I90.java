package a;

import android.os.Handler;
import com.recapai.app.data.ServerRender;
import com.recapai.app.data.TranscriptionRepository;
import com.recapai.app.data.local.RenderDao;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I90 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f547a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ I90(Object obj, Object obj2, Object obj3, int i) {
        this.f547a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f547a) {
            case 0:
                float fFloatValue = ((Float) obj2).floatValue();
                return TranscriptionRepository.transcribeWithGroq$lambda$16((Handler) this.b, (InterfaceC1274gz) this.c, (InterfaceC1035du) this.d, (String) obj, fFloatValue);
            case 1:
                float fFloatValue2 = ((Float) obj2).floatValue();
                return TranscriptionRepository.transcribeLongVideo$lambda$37((Handler) this.b, (InterfaceC1274gz) this.c, (InterfaceC1035du) this.d, (String) obj, fFloatValue2);
            default:
                return ServerRender.run$lambda$5((LU) this.b, (RenderDao) this.c, (String) this.d, ((Long) obj).longValue(), ((Long) obj2).longValue());
        }
    }
}
