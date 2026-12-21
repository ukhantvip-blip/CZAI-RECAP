package com.recapai.app.data.license;

import a.InterfaceC0278Ir;

/* JADX INFO: loaded from: classes.dex */
public interface LicenseTokenStore {

    public static final class DefaultImpls {
        public static /* synthetic */ void saveFlags$default(LicenseTokenStore licenseTokenStore, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveFlags");
            }
            if ((i & 4) != 0) {
                z3 = false;
            }
            licenseTokenStore.saveFlags(z, z2, z3);
        }
    }

    void clear();

    InterfaceC0278Ir getSecureStorageAvailable();

    boolean isUsingTokenFallback();

    void saveAppConfig(String str, long j);

    void saveApprovalRefreshKey(String str);

    void saveClock(long j, long j2, long j3, boolean z);

    void saveFlags(boolean z, boolean z2, boolean z3);

    void saveToken(String str, String str2, long j, long j2);

    void saveVipEndNotifiedFor(Long l);

    void saveVipUntil(Long l);

    StoredLicense snapshot();
}
