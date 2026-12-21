package a;

import com.recapai.app.ui.screens.HomeScreenKt;

/* JADX INFO: renamed from: a.Kv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0334Kv implements XD {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f680a;
    public final /* synthetic */ ZD b;
    public final /* synthetic */ ZI c;

    public /* synthetic */ C0334Kv(ZD zd, ZI zi, int i) {
        this.f680a = i;
        this.b = zd;
        this.c = zi;
    }

    @Override // a.XD
    public final void d(ZD zd, QD qd) {
        switch (this.f680a) {
            case 0:
                HomeScreenKt.rememberHomeIconPhase$lambda$95$lambda$94$lambda$92(this.b, this.c, zd, qd);
                break;
            default:
                HomeScreenKt.rememberHomeResumed$lambda$73$lambda$72$lambda$70(this.b, this.c, zd, qd);
                break;
        }
    }
}
