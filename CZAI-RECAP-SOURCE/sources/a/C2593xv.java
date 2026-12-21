package a;

import com.recapai.app.ui.screens.HomeScreenKt;

/* JADX INFO: renamed from: a.xv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2593xv implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2809a;
    public final /* synthetic */ ZD b;
    public final /* synthetic */ ZI c;

    public /* synthetic */ C2593xv(ZD zd, ZI zi, int i) {
        this.f2809a = i;
        this.b = zd;
        this.c = zi;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f2809a) {
            case 0:
                return HomeScreenKt.rememberHomeResumed$lambda$73$lambda$72(this.b, this.c, (C0506Rm) obj);
            case 1:
                return HomeScreenKt.rememberHomeIconPhase$lambda$95$lambda$94(this.b, this.c, (C0506Rm) obj);
            default:
                return HomeScreenKt.AnnouncementBannerPager$lambda$55$lambda$54(this.b, this.c, (C0506Rm) obj);
        }
    }
}
