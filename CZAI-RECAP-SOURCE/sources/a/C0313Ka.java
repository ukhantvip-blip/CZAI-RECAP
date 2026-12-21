package a;

import com.recapai.app.BilibiliDownloadService;

/* JADX INFO: renamed from: a.Ka, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0313Ka implements InterfaceC1113eu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f668a;
    public final /* synthetic */ long b;
    public final /* synthetic */ BilibiliDownloadService c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ C0313Ka(long j, BilibiliDownloadService bilibiliDownloadService, String str, String str2, int i) {
        this.f668a = i;
        this.b = j;
        this.c = bilibiliDownloadService;
        this.d = str;
        this.e = str2;
    }

    @Override // a.InterfaceC1113eu
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.f668a;
        long jLongValue = ((Long) obj).longValue();
        long jLongValue2 = ((Long) obj2).longValue();
        double dDoubleValue = ((Double) obj3).doubleValue();
        switch (i) {
            case 0:
                return BilibiliDownloadService.tryEstimatedDashRangeOutputs$lambda$70(this.b, this.c, this.d, this.e, jLongValue, jLongValue2, dDoubleValue);
            default:
                return BilibiliDownloadService.tryDashSidxOutputs$lambda$39(this.b, this.c, this.d, this.e, jLongValue, jLongValue2, dDoubleValue);
        }
    }
}
