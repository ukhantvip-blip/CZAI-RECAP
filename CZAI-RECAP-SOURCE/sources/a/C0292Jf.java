package a;

import com.recapai.app.ui.screens.ProjectDetailScreenKt;
import com.recapai.app.ui.screens.VoiceOverScreenKt;
import com.recapai.app.ui.screens.combine.CombineClipsScreenKt;
import com.recapai.app.ui.theme.RecapPalette;

/* JADX INFO: renamed from: a.Jf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0292Jf implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f621a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ C0292Jf(String str, Object obj, long j, Object obj2, int i, int i2) {
        this.f621a = i2;
        this.b = str;
        this.e = obj;
        this.c = j;
        this.f = obj2;
        this.d = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f621a) {
            case 0:
                return CombineClipsScreenKt.Stat_FNF3uiM$lambda$82(this.b, (String) this.e, this.c, (GH) this.f, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            case 1:
                return ProjectDetailScreenKt.VideoHeader$lambda$54(this.b, (Float) this.e, this.c, (InterfaceC0695Yt) this.f, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return VoiceOverScreenKt.VoxChecklistRow_FNF3uiM$lambda$137(this.b, (String) this.e, this.c, (RecapPalette) this.f, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }
}
