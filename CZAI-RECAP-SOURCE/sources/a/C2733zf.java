package a;

import com.recapai.app.data.VoxServerLive;
import com.recapai.app.data.support.SupportNotice;
import com.recapai.app.ui.screens.NotificationsScreenKt;
import com.recapai.app.ui.screens.VoiceOverScreenKt;
import com.recapai.app.ui.screens.combine.CombineClipsScreenKt;
import com.recapai.app.ui.theme.RecapPalette;

/* JADX INFO: renamed from: a.zf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2733zf implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2908a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ C2733zf(SupportNotice supportNotice, boolean z, InterfaceC0695Yt interfaceC0695Yt, int i) {
        this.f2908a = 1;
        this.e = supportNotice;
        this.b = z;
        this.c = interfaceC0695Yt;
        this.d = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2908a) {
            case 0:
                return CombineClipsScreenKt.SquareButton$lambda$31((InterfaceC0695Yt) this.c, this.b, (InterfaceC1035du) this.e, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            case 1:
                return NotificationsScreenKt.SupportNoticeCard$lambda$17((SupportNotice) this.e, this.b, (InterfaceC0695Yt) this.c, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return VoiceOverScreenKt.VoxServerPreflightRow$lambda$135((VoxServerLive) this.c, this.b, (RecapPalette) this.e, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ C2733zf(Object obj, boolean z, Object obj2, int i, int i2) {
        this.f2908a = i2;
        this.c = obj;
        this.b = z;
        this.e = obj2;
        this.d = i;
    }
}
