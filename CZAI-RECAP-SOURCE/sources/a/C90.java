package a;

import com.recapai.app.ui.screens.TranscriptionProgressViewsKt;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C90 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f236a;
    public final /* synthetic */ List b;
    public final /* synthetic */ GH c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    public /* synthetic */ C90(List list, GH gh, int i, int i2, int i3) {
        this.f236a = i3;
        this.b = list;
        this.c = gh;
        this.d = i;
        this.e = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f236a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return TranscriptionProgressViewsKt.ProvisionalLines$lambda$16(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return TranscriptionProgressViewsKt.LongPartList$lambda$13(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue2);
        }
    }
}
