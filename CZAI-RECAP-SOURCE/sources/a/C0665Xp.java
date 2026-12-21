package a;

import com.recapai.app.ui.screens.EpisodeMakerScreenKt;
import com.recapai.app.ui.screens.RenderScreenKt;

/* JADX INFO: renamed from: a.Xp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0665Xp implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1410a;
    public final /* synthetic */ float b;
    public final /* synthetic */ C1212g7 c;
    public final /* synthetic */ float d;

    public /* synthetic */ C0665Xp(float f, C1212g7 c1212g7, float f2, int i) {
        this.f1410a = i;
        this.b = f;
        this.c = c1212g7;
        this.d = f2;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f1410a) {
            case 0:
                return EpisodeMakerScreenKt.CutterRenderProgress$lambda$68$lambda$67$lambda$61$lambda$60$lambda$59$lambda$58(this.b, this.c, this.d, (InterfaceC0333Ku) obj);
            default:
                return RenderScreenKt.RenderProgressView$lambda$605$lambda$604$lambda$600$lambda$599$lambda$598$lambda$597(this.b, this.c, this.d, (InterfaceC0333Ku) obj);
        }
    }
}
