package a;

import com.recapai.app.ui.screens.EpisodeMakerProgressKt;
import com.recapai.app.ui.screens.EpisodeMakerScreenKt;
import com.recapai.app.ui.screens.combine.CombineClipsScreenKt;

/* JADX INFO: renamed from: a.Op, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0431Op implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f896a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;

    public /* synthetic */ C0431Op(String str, int i, int i2, boolean z, boolean z2) {
        this.f896a = i2;
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f896a) {
            case 0:
                return EpisodeMakerProgressKt.StepPill$lambda$7((String) this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            case 1:
                return EpisodeMakerScreenKt.CutterProgressDot$lambda$71((String) this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return CombineClipsScreenKt.MoveButton$lambda$69(this.c, this.d, (InterfaceC0695Yt) this.b, this.e, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ C0431Op(boolean z, boolean z2, InterfaceC0695Yt interfaceC0695Yt, int i) {
        this.f896a = 2;
        this.c = z;
        this.d = z2;
        this.b = interfaceC0695Yt;
        this.e = i;
    }
}
