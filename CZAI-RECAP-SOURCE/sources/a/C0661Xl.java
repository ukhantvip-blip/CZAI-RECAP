package a;

import com.recapai.app.ui.components.DeleteProjectDialogKt;
import com.recapai.app.ui.components.VipRequiredDialogKt;

/* JADX INFO: renamed from: a.Xl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0661Xl implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1406a;
    public final /* synthetic */ String b;
    public final /* synthetic */ InterfaceC0695Yt c;
    public final /* synthetic */ InterfaceC0695Yt d;
    public final /* synthetic */ int e;

    public /* synthetic */ C0661Xl(String str, InterfaceC0695Yt interfaceC0695Yt, InterfaceC0695Yt interfaceC0695Yt2, int i, int i2) {
        this.f1406a = i2;
        this.b = str;
        this.c = interfaceC0695Yt;
        this.d = interfaceC0695Yt2;
        this.e = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1406a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return DeleteProjectDialogKt.DeleteProjectDialog$lambda$0(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return VipRequiredDialogKt.VipRequiredDialog$lambda$0(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue2);
        }
    }
}
