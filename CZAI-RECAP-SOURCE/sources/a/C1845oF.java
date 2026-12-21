package a;

import com.recapai.app.ui.screens.LookPanelKt;
import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.theme.ThemeKt;

/* JADX INFO: renamed from: a.oF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1845oF implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2279a;
    public final /* synthetic */ InterfaceC0880bu b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    public /* synthetic */ C1845oF(int i, int i2, InterfaceC0695Yt interfaceC0695Yt, boolean z) {
        this.f2279a = 1;
        this.b = interfaceC0695Yt;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2279a) {
            case 0:
                return LookPanelKt.LookReset$lambda$63(this.c, (InterfaceC0695Yt) this.b, this.d, this.e, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            case 1:
                return RenderScreenKt.Phase1Reset$lambda$199((InterfaceC0695Yt) this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return ThemeKt.RecapAITheme$lambda$2(this.c, (InterfaceC1035du) this.b, this.d, this.e, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ C1845oF(boolean z, InterfaceC0880bu interfaceC0880bu, int i, int i2, int i3) {
        this.f2279a = i3;
        this.c = z;
        this.b = interfaceC0880bu;
        this.d = i;
        this.e = i2;
    }
}
