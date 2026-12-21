package a;

import com.recapai.app.ui.components.Part1ComponentsKt;
import com.recapai.app.ui.screens.SettingsScreenKt;

/* JADX INFO: renamed from: a.pP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1933pP implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2336a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ C1933pP(long j, GH gh, int i, int i2) {
        this.c = j;
        this.e = gh;
        this.b = i;
        this.d = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2336a) {
            case 0:
                return Part1ComponentsKt.WaveformIcon_3J_VO9M$lambda$10(this.c, (GH) this.e, this.b, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return SettingsScreenKt.KeySummaryLegend_XO_JAsU$lambda$198((String) this.e, this.b, this.c, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ C1933pP(String str, int i, int i2, long j) {
        this.e = str;
        this.b = i;
        this.c = j;
        this.d = i2;
    }
}
