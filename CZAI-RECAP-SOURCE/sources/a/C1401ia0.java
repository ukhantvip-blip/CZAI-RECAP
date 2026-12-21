package a;

import com.recapai.app.data.AutoCandidate;
import com.recapai.app.data.LlmProvider;
import com.recapai.app.data.TranslationRepository;

/* JADX INFO: renamed from: a.ia0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1401ia0 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1965a;
    public final /* synthetic */ TranslationRepository b;

    public /* synthetic */ C1401ia0(TranslationRepository translationRepository, int i) {
        this.f1965a = i;
        this.b = translationRepository;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f1965a) {
            case 0:
                return Boolean.valueOf(TranslationRepository.retryFailedLines$lambda$28(this.b, (AutoCandidate) obj));
            case 1:
                return TranslationRepository.buildRunner$lambda$36(this.b, (AutoCandidate) obj);
            case 2:
                return TranslationRepository.buildRunner$lambda$40(this.b, (LlmProvider) obj);
            case 3:
                return TranslationRepository.buildRunner$lambda$48(this.b, (AutoCandidate) obj);
            case 4:
                return Boolean.valueOf(TranslationRepository.translateSegments$lambda$74(this.b, (AutoCandidate) obj));
            default:
                return Boolean.valueOf(TranslationRepository.translateSegments$lambda$75(this.b, (AutoCandidate) obj));
        }
    }
}
