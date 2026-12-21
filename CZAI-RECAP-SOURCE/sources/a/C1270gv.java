package a;

import android.content.Context;
import com.recapai.app.ui.screens.HelpAboutScreenKt;
import com.recapai.app.ui.screens.UpdateRequiredScreenKt;

/* JADX INFO: renamed from: a.gv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1270gv implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1880a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;

    public /* synthetic */ C1270gv(Context context, int i, String str) {
        this.f1880a = i;
        this.b = context;
        this.c = str;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f1880a) {
            case 0:
                return HelpAboutScreenKt.ContactTile$lambda$20$lambda$19(this.b, this.c);
            default:
                return UpdateRequiredScreenKt.UpdateRequiredScreen$lambda$4$lambda$3$lambda$2$lambda$1(this.b, this.c);
        }
    }
}
