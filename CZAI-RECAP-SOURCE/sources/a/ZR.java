package a;

import android.view.View;
import com.recapai.app.ui.screens.PauseEntrySample;
import com.recapai.app.ui.screens.PreviewSelfTestRunner;
import com.recapai.app.ui.screens.RenderScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ZR implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1499a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ZR(Object obj, boolean z, int i) {
        this.f1499a = i;
        this.c = obj;
        this.b = z;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f1499a) {
            case 0:
                return PreviewSelfTestRunner.checkPauseEntry$lambda$21((PreviewSelfTestRunner) this.c, this.b, (PauseEntrySample) obj);
            case 1:
                return RenderScreenKt.RenderScreen$lambda$108$lambda$107(this.b, (InterfaceC1028dm) this.c, (InterfaceC2379v7) obj);
            default:
                return RenderScreenKt.RenderProgressView$lambda$580$lambda$579((View) this.c, this.b, (C0506Rm) obj);
        }
    }

    public /* synthetic */ ZR(boolean z, InterfaceC1028dm interfaceC1028dm) {
        this.f1499a = 1;
        this.b = z;
        this.c = interfaceC1028dm;
    }
}
