package a;

import com.recapai.app.data.support.SupportRequestStatusInfo;
import com.recapai.app.di.AppContainer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A8 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f120a;
    public final /* synthetic */ AppContainer b;

    public /* synthetic */ A8(AppContainer appContainer, int i) {
        this.f120a = i;
        this.b = appContainer;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f120a) {
            case 0:
                return AppContainer.supportResumeChecker_delegate$lambda$42$lambda$41(this.b, (SupportRequestStatusInfo) obj);
            case 1:
                return AppContainer.usageLimits_delegate$lambda$48$lambda$46(this.b, (Long) obj);
            case 2:
                return AppContainer.projectRepository_delegate$lambda$5$lambda$4(this.b, (String) obj);
            case 3:
                return AppContainer.naraDownloadManager_delegate$lambda$53$lambda$52(this.b, ((Boolean) obj).booleanValue());
            default:
                return AppContainer.supportRepository_delegate$lambda$39$lambda$38(this.b, (Long) obj);
        }
    }
}
