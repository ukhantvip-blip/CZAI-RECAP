package a;

import android.content.Context;
import com.recapai.app.ui.screens.SettingsScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class L00 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f684a;
    public final /* synthetic */ ZD b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ ZI d;

    public /* synthetic */ L00(ZD zd, Context context, ZI zi, int i) {
        this.f684a = i;
        this.b = zd;
        this.c = context;
        this.d = zi;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f684a) {
            case 0:
                return SettingsScreenKt.SettingsScreen$lambda$41$lambda$40(this.b, this.c, this.d, (C0506Rm) obj);
            default:
                return SettingsScreenKt.BackgroundSettingsScreen$lambda$258$lambda$257(this.b, this.c, this.d, (C0506Rm) obj);
        }
    }
}
