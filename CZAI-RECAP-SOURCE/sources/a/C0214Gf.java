package a;

import com.recapai.app.ui.screens.EpisodeMakerPremiumKt;
import com.recapai.app.ui.screens.EpisodeMakerProgressKt;
import com.recapai.app.ui.screens.combine.CombineClipsScreenKt;

/* JADX INFO: renamed from: a.Gf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0214Gf implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f471a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ GH d;
    public final /* synthetic */ int e;

    public /* synthetic */ C0214Gf(String str, String str2, GH gh, int i, int i2) {
        this.f471a = i2;
        this.b = str;
        this.c = str2;
        this.d = gh;
        this.e = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f471a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return CombineClipsScreenKt.LiveTile$lambda$84(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return EpisodeMakerPremiumKt.EpStat$lambda$47(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj2).intValue();
                return EpisodeMakerProgressKt.EpisodeTile$lambda$9(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue3);
        }
    }
}
