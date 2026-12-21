package a;

import com.recapai.app.BilibiliDownloadService;

/* JADX INFO: renamed from: a.Ja, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0287Ja implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f619a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;

    public /* synthetic */ C0287Ja(int i, long j, String str) {
        this.f619a = i;
        this.b = str;
        this.c = j;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f619a) {
            case 0:
                return BilibiliDownloadService.tryEstimatedDashRangeOutputs$lambda$68(this.b, this.c, (BilibiliDownloadService.JobState) obj);
            case 1:
                return BilibiliDownloadService.downloadDash$lambda$2(this.b, this.c, (BilibiliDownloadService.JobState) obj);
            case 2:
                return BilibiliDownloadService.tryDashSidxOutputs$lambda$37(this.b, this.c, (BilibiliDownloadService.JobState) obj);
            default:
                return BilibiliDownloadService.tryDashSidxOutputs$lambda$25(this.b, this.c, (BilibiliDownloadService.JobState) obj);
        }
    }
}
