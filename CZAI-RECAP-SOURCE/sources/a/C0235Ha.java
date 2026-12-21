package a;

import com.recapai.app.BilibiliDownloadService;

/* JADX INFO: renamed from: a.Ha, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0235Ha implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f517a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ double d;
    public final /* synthetic */ Long e;

    public /* synthetic */ C0235Ha(long j, long j2, double d, Long l, int i) {
        this.f517a = i;
        this.b = j;
        this.c = j2;
        this.d = d;
        this.e = l;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f517a) {
            case 0:
                return BilibiliDownloadService.tryDashSidxOutputs$lambda$39$lambda$38(this.b, this.c, this.d, this.e, (BilibiliDownloadService.JobState) obj);
            case 1:
                return BilibiliDownloadService.runJob$lambda$92$lambda$91(this.b, this.c, this.d, this.e, (BilibiliDownloadService.JobState) obj);
            case 2:
                return BilibiliDownloadService.tryEstimatedDashRangeOutputs$lambda$74$lambda$73(this.b, this.c, this.d, this.e, (BilibiliDownloadService.JobState) obj);
            case 3:
                return BilibiliDownloadService.tryEstimatedDashRangeOutputs$lambda$70$lambda$69(this.b, this.c, this.d, this.e, (BilibiliDownloadService.JobState) obj);
            case 4:
                return BilibiliDownloadService.tryDashSidxOutputs$lambda$44$lambda$43(this.b, this.c, this.d, this.e, (BilibiliDownloadService.JobState) obj);
            default:
                return BilibiliDownloadService.downloadDash$lambda$4$lambda$3(this.b, this.c, this.d, this.e, (BilibiliDownloadService.JobState) obj);
        }
    }
}
