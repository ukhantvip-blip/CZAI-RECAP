package a;

import com.recapai.app.data.ApiKeyRotation;
import com.recapai.app.data.RateLimitScope;
import com.recapai.app.data.ResilientLlmCaller;
import com.recapai.app.data.TranscriptionRepository;
import com.recapai.app.data.TranscriptionRepositoryKt;
import com.recapai.app.data.UploadFailure;
import com.recapai.app.data.VoiceClipCheck;

/* JADX INFO: renamed from: a.j8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1446j8 implements InterfaceC1113eu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1997a;

    public /* synthetic */ C1446j8(int i) {
        this.f1997a = i;
    }

    @Override // a.InterfaceC1113eu
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f1997a) {
            case 0:
                return ApiKeyRotation._init_$lambda$3((String) obj, (RateLimitScope) obj2, ((Long) obj3).longValue());
            case 1:
                return ResilientLlmCaller._init_$lambda$2(((Integer) obj).intValue(), ((Long) obj2).longValue(), ((Long) obj3).longValue());
            case 2:
                return TranscriptionRepository.uploadAssemblyAiAudio$lambda$13(((Integer) obj).intValue(), ((Long) obj2).longValue(), (UploadFailure) obj3);
            case 3:
                return TranscriptionRepositoryKt.uploadWithRetries$lambda$1(((Integer) obj).intValue(), ((Long) obj2).longValue(), (UploadFailure) obj3);
            default:
                return VoiceClipCheck.findBrokenVoiceClips$lambda$12(((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Boolean) obj3).booleanValue());
        }
    }
}
