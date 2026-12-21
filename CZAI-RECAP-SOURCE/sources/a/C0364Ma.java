package a;

import com.recapai.app.BilibiliDownloadService;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: a.Ma, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0364Ma implements InterfaceC1113eu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f772a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    public /* synthetic */ C0364Ma(Object obj, Serializable serializable, Object obj2, int i) {
        this.f772a = i;
        this.b = obj;
        this.c = serializable;
        this.d = obj2;
    }

    @Override // a.InterfaceC1113eu
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.f772a;
        long jLongValue = ((Long) obj).longValue();
        long jLongValue2 = ((Long) obj2).longValue();
        double dDoubleValue = ((Double) obj3).doubleValue();
        Object obj4 = this.b;
        switch (i) {
            case 0:
                return BilibiliDownloadService.downloadDash$lambda$12$lambda$9((AtomicLong) obj4, (AtomicLong) this.c, (InterfaceC0721Zt) this.d, jLongValue, jLongValue2, dDoubleValue);
            case 1:
                return BilibiliDownloadService.downloadDash$lambda$8$lambda$5((AtomicLong) obj4, (AtomicLong) this.c, (InterfaceC0721Zt) this.d, jLongValue, jLongValue2, dDoubleValue);
            default:
                return BilibiliDownloadService.runJob$lambda$92((BilibiliDownloadService) obj4, (String) this.c, (String) this.d, jLongValue, jLongValue2, dDoubleValue);
        }
    }
}
