package a;

import com.recapai.app.ui.screens.EpisodeMakerProgressKt;
import com.recapai.app.ui.screens.combine.CombineClipsScreenKt;

/* JADX INFO: renamed from: a.Ef, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0162Ef implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f355a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ C0162Ef(int i, int i2, int i3, int i4) {
        this.f355a = i4;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f355a;
        InterfaceC1411ih interfaceC1411ih = (InterfaceC1411ih) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                return CombineClipsScreenKt.ClipChip$lambda$107(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            default:
                return EpisodeMakerProgressKt.PartChip$lambda$21(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
        }
    }
}
