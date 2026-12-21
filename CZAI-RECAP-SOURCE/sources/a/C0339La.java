package a;

import com.recapai.app.BilibiliDownloadService;

/* JADX INFO: renamed from: a.La, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0339La implements InterfaceC1113eu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f717a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ BilibiliDownloadService d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;

    public /* synthetic */ C0339La(long j, long j2, BilibiliDownloadService bilibiliDownloadService, String str, String str2, int i) {
        this.f717a = i;
        this.b = j;
        this.c = j2;
        this.d = bilibiliDownloadService;
        this.e = str;
        this.f = str2;
    }

    @Override // a.InterfaceC1113eu
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f717a) {
            case 0:
                return BilibiliDownloadService.tryEstimatedDashRangeOutputs$lambda$74(this.b, this.c, this.d, this.e, this.f, ((Long) obj).longValue(), ((Long) obj2).longValue(), ((Double) obj3).doubleValue());
            default:
                return BilibiliDownloadService.tryDashSidxOutputs$lambda$44(this.b, this.c, this.d, this.e, this.f, ((Long) obj).longValue(), ((Long) obj2).longValue(), ((Double) obj3).doubleValue());
        }
    }
}
