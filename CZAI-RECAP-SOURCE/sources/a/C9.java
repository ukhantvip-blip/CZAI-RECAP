package a;

import com.recapai.app.ui.screens.AutoProgressScreenKt;
import com.recapai.app.ui.screens.AutoProgressStatus;
import com.recapai.app.ui.screens.combine.CombineClipsScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f235a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ GH c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ C9(float f, AutoProgressStatus autoProgressStatus, GH gh, int i, int i2) {
        this.b = f;
        this.f = autoProgressStatus;
        this.c = gh;
        this.d = i;
        this.e = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f235a) {
            case 0:
                return AutoProgressScreenKt.AutoProgressThinBar$lambda$75(this.b, (AutoProgressStatus) this.f, this.c, this.d, this.e, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return CombineClipsScreenKt.FilmStrip$lambda$51((AbstractC1015dc) this.f, this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ C9(AbstractC1015dc abstractC1015dc, float f, GH gh, int i, int i2) {
        this.f = abstractC1015dc;
        this.b = f;
        this.c = gh;
        this.d = i;
        this.e = i2;
    }
}
