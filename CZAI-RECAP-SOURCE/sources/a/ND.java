package a;

import com.google.gson.JsonObject;
import com.recapai.app.data.license.LicenseApi;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ND implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f810a;
    public final /* synthetic */ LicenseApi b;

    public /* synthetic */ ND(LicenseApi licenseApi, int i) {
        this.f810a = i;
        this.b = licenseApi;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f810a) {
            case 0:
                return LicenseApi.activate$lambda$2(this.b, (JsonObject) obj);
            case 1:
                return LicenseApi.redeemInvite$lambda$5(this.b, (JsonObject) obj);
            case 2:
                return LicenseApi.getAppConfig$lambda$20(this.b, (JsonObject) obj);
            default:
                return LicenseApi.refresh$lambda$8(this.b, (JsonObject) obj);
        }
    }
}
