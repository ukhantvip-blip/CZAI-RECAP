package a;

import com.recapai.app.ui.components.Part1ComponentsKt;
import com.recapai.app.ui.components.VoicePickerComponentsKt;
import com.recapai.app.ui.screens.limits.LimitsCommonKt;

/* JADX INFO: renamed from: a.gE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1222gE implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1859a;
    public final /* synthetic */ String b;
    public final /* synthetic */ InterfaceC0695Yt c;
    public final /* synthetic */ GH d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    public /* synthetic */ C1222gE(String str, InterfaceC0695Yt interfaceC0695Yt, GH gh, int i, int i2, int i3) {
        this.f1859a = i3;
        this.b = str;
        this.c = interfaceC0695Yt;
        this.d = gh;
        this.e = i;
        this.f = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1859a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return LimitsCommonKt.LimitsTextButton$lambda$1(this.b, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return Part1ComponentsKt.Part1Header$lambda$32(this.b, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj2).intValue();
                return VoicePickerComponentsKt.PopoverGhostButton$lambda$47(this.b, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, iIntValue3);
        }
    }
}
