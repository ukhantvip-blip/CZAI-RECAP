package a;

import com.recapai.app.data.AutoCandidate;
import com.recapai.app.data.TranslationRepository;
import com.recapai.app.data.secure.ApiKeyStatus;

/* JADX INFO: renamed from: a.ja0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1477ja0 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2015a;
    public final /* synthetic */ TranslationRepository b;

    public /* synthetic */ C1477ja0(TranslationRepository translationRepository, int i) {
        this.f2015a = i;
        this.b = translationRepository;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2015a) {
            case 0:
                return TranslationRepository.translateSegments$lambda$88$lambda$86(this.b, (String) obj, (String) obj2);
            case 1:
                return TranslationRepository.translateSegments$lambda$88$lambda$87(this.b, (String) obj, (String) obj2);
            case 2:
                return TranslationRepository.buildRunner$lambda$38(this.b, (String) obj, (String) obj2);
            case 3:
                return TranslationRepository.buildRunner$lambda$39(this.b, (String) obj, (String) obj2);
            case 4:
                return TranslationRepository.buildRunner$lambda$49(this.b, (AutoCandidate) obj, (String) obj2);
            case 5:
                return TranslationRepository.buildRunner$lambda$47$lambda$45(this.b, (String) obj, (String) obj2);
            case 6:
                return TranslationRepository.buildRunner$lambda$47$lambda$46(this.b, (String) obj, (String) obj2);
            case 7:
                return TranslationRepository.geminiRotation$lambda$3(this.b, (String) obj, (ApiKeyStatus) obj2);
            case 8:
                return TranslationRepository.geminiRotation$lambda$6(this.b, (String) obj, (String) obj2);
            case 9:
                return TranslationRepository.openRouterRotation$lambda$8(this.b, (String) obj, (ApiKeyStatus) obj2);
            default:
                return TranslationRepository.openRouterRotation$lambda$11(this.b, (String) obj, (String) obj2);
        }
    }
}
