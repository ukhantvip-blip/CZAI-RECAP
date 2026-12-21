package a;

import com.recapai.app.ui.components.VoicePickerComponentsKt;
import com.recapai.app.ui.screens.BilibiliScreenKt;

/* JADX INFO: renamed from: a.Za, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0702Za implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1506a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ InterfaceC0695Yt d;
    public final /* synthetic */ int e;

    public /* synthetic */ C0702Za(String str, boolean z, InterfaceC0695Yt interfaceC0695Yt, int i, int i2) {
        this.f1506a = i2;
        this.b = str;
        this.c = z;
        this.d = interfaceC0695Yt;
        this.e = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1506a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return BilibiliScreenKt.QualityChip$lambda$58(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return BilibiliScreenKt.JobStatusHeader$lambda$89(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj2).intValue();
                return VoicePickerComponentsKt.GenderFilterChip$lambda$51(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue3);
        }
    }
}
