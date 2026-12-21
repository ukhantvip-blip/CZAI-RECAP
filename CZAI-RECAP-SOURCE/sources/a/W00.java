package a;

import android.content.Context;
import com.recapai.app.ui.screens.SettingsScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class W00 implements XD {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1311a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ZI c;

    public /* synthetic */ W00(Context context, ZI zi, int i) {
        this.f1311a = i;
        this.b = context;
        this.c = zi;
    }

    @Override // a.XD
    public final void d(ZD zd, QD qd) {
        switch (this.f1311a) {
            case 0:
                SettingsScreenKt.SettingsScreen$lambda$41$lambda$40$lambda$38(this.b, this.c, zd, qd);
                break;
            default:
                SettingsScreenKt.BackgroundSettingsScreen$lambda$258$lambda$257$lambda$255(this.b, this.c, zd, qd);
                break;
        }
    }
}
