package a;

import com.recapai.app.ui.screens.HomeScreenKt;
import com.recapai.app.ui.screens.SettingsScreenKt;

/* JADX INFO: renamed from: a.Av, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0074Av implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f162a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ C0074Av(int i, int i2, int i3, Object obj) {
        this.f162a = i3;
        this.b = i;
        this.d = obj;
        this.c = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f162a;
        InterfaceC1411ih interfaceC1411ih = (InterfaceC1411ih) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                return HomeScreenKt.NotificationBell$lambda$46(this.b, (InterfaceC0695Yt) this.d, this.c, interfaceC1411ih, iIntValue);
            default:
                return SettingsScreenKt.BackgroundStepRow$lambda$262(this.b, (String) this.d, this.c, interfaceC1411ih, iIntValue);
        }
    }
}
