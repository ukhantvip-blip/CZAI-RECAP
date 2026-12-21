package a;

import com.recapai.app.ui.screens.HomeScreenKt;
import com.recapai.app.ui.screens.StorageScreenKt;

/* JADX INFO: renamed from: a.wv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2515wv implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2755a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ float d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    public /* synthetic */ C2515wv(float f, boolean z, GH gh, int i, int i2) {
        this.f2755a = 5;
        this.d = f;
        this.c = z;
        this.b = gh;
        this.e = i;
        this.f = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2755a) {
            case 0:
                return HomeScreenKt.EpisodeMakerButton_6a0pyJM$lambda$139((InterfaceC0695Yt) this.b, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            case 1:
                return HomeScreenKt.CreateDubbingButton_6a0pyJM$lambda$111((InterfaceC0695Yt) this.b, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            case 2:
                return HomeScreenKt.ThumbnailMakerButton_6a0pyJM$lambda$144((InterfaceC0695Yt) this.b, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            case 3:
                return HomeScreenKt.BilibiliButton_6a0pyJM$lambda$119((InterfaceC0695Yt) this.b, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            case 4:
                return HomeScreenKt.SubtitleModeButton_6a0pyJM$lambda$127(this.c, (InterfaceC0695Yt) this.b, this.d, this.e, this.f, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return StorageScreenKt.StorageSizeBar$lambda$139(this.d, this.c, (GH) this.b, this.e, this.f, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ C2515wv(InterfaceC0695Yt interfaceC0695Yt, boolean z, float f, int i, int i2, int i3) {
        this.f2755a = i3;
        this.b = interfaceC0695Yt;
        this.c = z;
        this.d = f;
        this.e = i;
        this.f = i2;
    }

    public /* synthetic */ C2515wv(boolean z, InterfaceC0695Yt interfaceC0695Yt, float f, int i, int i2) {
        this.f2755a = 4;
        this.c = z;
        this.b = interfaceC0695Yt;
        this.d = f;
        this.e = i;
        this.f = i2;
    }
}
