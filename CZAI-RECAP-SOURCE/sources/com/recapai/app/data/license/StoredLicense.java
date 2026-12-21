package com.recapai.app.data.license;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.AbstractC2146s70;
import a.LM;

/* JADX INFO: loaded from: classes.dex */
public final class StoredLicense {
    public static final int $stable = 0;
    private final long appConfigFetchedAtMs;
    private final String appConfigJson;
    private final String approvalRefreshKey;
    private final boolean deviceBlocked;
    private final long elapsedAtReceiptMs;
    private final long highWaterMarkMs;
    private final long issuedAtServerMs;
    private final long lastElapsedMs;
    private final boolean licenseExpired;
    private final String licenseKey;
    private final boolean needsOnlineRefresh;
    private final long offlineAccumulatedMs;
    private final boolean suspended;
    private final String token;
    private final Long vipEndNotifiedForMs;
    private final Long vipUntilMs;

    public StoredLicense() {
        this(null, null, 0L, 0L, 0L, 0L, 0L, false, false, false, false, null, null, null, 0L, null, 65535, null);
    }

    public final String component1() {
        return this.token;
    }

    public final boolean component10() {
        return this.deviceBlocked;
    }

    public final boolean component11() {
        return this.licenseExpired;
    }

    public final Long component12() {
        return this.vipUntilMs;
    }

    public final Long component13() {
        return this.vipEndNotifiedForMs;
    }

    public final String component14() {
        return this.appConfigJson;
    }

    public final long component15() {
        return this.appConfigFetchedAtMs;
    }

    public final String component16() {
        return this.approvalRefreshKey;
    }

    public final String component2() {
        return this.licenseKey;
    }

    public final long component3() {
        return this.issuedAtServerMs;
    }

    public final long component4() {
        return this.elapsedAtReceiptMs;
    }

    public final long component5() {
        return this.highWaterMarkMs;
    }

    public final long component6() {
        return this.lastElapsedMs;
    }

    public final long component7() {
        return this.offlineAccumulatedMs;
    }

    public final boolean component8() {
        return this.needsOnlineRefresh;
    }

    public final boolean component9() {
        return this.suspended;
    }

    public final StoredLicense copy(String str, String str2, long j, long j2, long j3, long j4, long j5, boolean z, boolean z2, boolean z3, boolean z4, Long l, Long l2, String str3, long j6, String str4) {
        return new StoredLicense(str, str2, j, j2, j3, j4, j5, z, z2, z3, z4, l, l2, str3, j6, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoredLicense)) {
            return false;
        }
        StoredLicense storedLicense = (StoredLicense) obj;
        return AbstractC0155Dy.n(this.token, storedLicense.token) && AbstractC0155Dy.n(this.licenseKey, storedLicense.licenseKey) && this.issuedAtServerMs == storedLicense.issuedAtServerMs && this.elapsedAtReceiptMs == storedLicense.elapsedAtReceiptMs && this.highWaterMarkMs == storedLicense.highWaterMarkMs && this.lastElapsedMs == storedLicense.lastElapsedMs && this.offlineAccumulatedMs == storedLicense.offlineAccumulatedMs && this.needsOnlineRefresh == storedLicense.needsOnlineRefresh && this.suspended == storedLicense.suspended && this.deviceBlocked == storedLicense.deviceBlocked && this.licenseExpired == storedLicense.licenseExpired && AbstractC0155Dy.n(this.vipUntilMs, storedLicense.vipUntilMs) && AbstractC0155Dy.n(this.vipEndNotifiedForMs, storedLicense.vipEndNotifiedForMs) && AbstractC0155Dy.n(this.appConfigJson, storedLicense.appConfigJson) && this.appConfigFetchedAtMs == storedLicense.appConfigFetchedAtMs && AbstractC0155Dy.n(this.approvalRefreshKey, storedLicense.approvalRefreshKey);
    }

    public final long getAppConfigFetchedAtMs() {
        return this.appConfigFetchedAtMs;
    }

    public final String getAppConfigJson() {
        return this.appConfigJson;
    }

    public final String getApprovalRefreshKey() {
        return this.approvalRefreshKey;
    }

    public final boolean getDeviceBlocked() {
        return this.deviceBlocked;
    }

    public final long getElapsedAtReceiptMs() {
        return this.elapsedAtReceiptMs;
    }

    public final long getHighWaterMarkMs() {
        return this.highWaterMarkMs;
    }

    public final long getIssuedAtServerMs() {
        return this.issuedAtServerMs;
    }

    public final long getLastElapsedMs() {
        return this.lastElapsedMs;
    }

    public final boolean getLicenseExpired() {
        return this.licenseExpired;
    }

    public final String getLicenseKey() {
        return this.licenseKey;
    }

    public final boolean getNeedsOnlineRefresh() {
        return this.needsOnlineRefresh;
    }

    public final long getOfflineAccumulatedMs() {
        return this.offlineAccumulatedMs;
    }

    public final boolean getSuspended() {
        return this.suspended;
    }

    public final String getToken() {
        return this.token;
    }

    public final Long getVipEndNotifiedForMs() {
        return this.vipEndNotifiedForMs;
    }

    public final Long getVipUntilMs() {
        return this.vipUntilMs;
    }

    public int hashCode() {
        String str = this.token;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.licenseKey;
        int iE = AbstractC2146s70.e(AbstractC2146s70.e(AbstractC2146s70.e(AbstractC2146s70.e(LM.b(LM.b(LM.b(LM.b(LM.b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.issuedAtServerMs), 31, this.elapsedAtReceiptMs), 31, this.highWaterMarkMs), 31, this.lastElapsedMs), 31, this.offlineAccumulatedMs), 31, this.needsOnlineRefresh), 31, this.suspended), 31, this.deviceBlocked), 31, this.licenseExpired);
        Long l = this.vipUntilMs;
        int iHashCode2 = (iE + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.vipEndNotifiedForMs;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.appConfigJson;
        int iB = LM.b((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.appConfigFetchedAtMs);
        String str4 = this.approvalRefreshKey;
        return iB + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        String str = this.token;
        String str2 = this.licenseKey;
        long j = this.issuedAtServerMs;
        long j2 = this.elapsedAtReceiptMs;
        long j3 = this.highWaterMarkMs;
        long j4 = this.lastElapsedMs;
        long j5 = this.offlineAccumulatedMs;
        boolean z = this.needsOnlineRefresh;
        boolean z2 = this.suspended;
        boolean z3 = this.deviceBlocked;
        boolean z4 = this.licenseExpired;
        Long l = this.vipUntilMs;
        Long l2 = this.vipEndNotifiedForMs;
        String str3 = this.appConfigJson;
        long j6 = this.appConfigFetchedAtMs;
        String str4 = this.approvalRefreshKey;
        StringBuilder sbN = AbstractC2146s70.n("StoredLicense(token=", str, ", licenseKey=", str2, ", issuedAtServerMs=");
        sbN.append(j);
        LM.A(sbN, ", elapsedAtReceiptMs=", j2, ", highWaterMarkMs=");
        sbN.append(j3);
        LM.A(sbN, ", lastElapsedMs=", j4, ", offlineAccumulatedMs=");
        sbN.append(j5);
        sbN.append(", needsOnlineRefresh=");
        sbN.append(z);
        sbN.append(", suspended=");
        sbN.append(z2);
        sbN.append(", deviceBlocked=");
        sbN.append(z3);
        sbN.append(", licenseExpired=");
        sbN.append(z4);
        sbN.append(", vipUntilMs=");
        sbN.append(l);
        sbN.append(", vipEndNotifiedForMs=");
        sbN.append(l2);
        sbN.append(", appConfigJson=");
        sbN.append(str3);
        LM.A(sbN, ", appConfigFetchedAtMs=", j6, ", approvalRefreshKey=");
        return AbstractC2146s70.m(sbN, str4, ")");
    }

    public StoredLicense(String str, String str2, long j, long j2, long j3, long j4, long j5, boolean z, boolean z2, boolean z3, boolean z4, Long l, Long l2, String str3, long j6, String str4) {
        this.token = str;
        this.licenseKey = str2;
        this.issuedAtServerMs = j;
        this.elapsedAtReceiptMs = j2;
        this.highWaterMarkMs = j3;
        this.lastElapsedMs = j4;
        this.offlineAccumulatedMs = j5;
        this.needsOnlineRefresh = z;
        this.suspended = z2;
        this.deviceBlocked = z3;
        this.licenseExpired = z4;
        this.vipUntilMs = l;
        this.vipEndNotifiedForMs = l2;
        this.appConfigJson = str3;
        this.appConfigFetchedAtMs = j6;
        this.approvalRefreshKey = str4;
    }

    public /* synthetic */ StoredLicense(String str, String str2, long j, long j2, long j3, long j4, long j5, boolean z, boolean z2, boolean z3, boolean z4, Long l, Long l2, String str3, long j6, String str4, int i, AbstractC0949cl abstractC0949cl) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? 0L : j, (i & 8) != 0 ? 0L : j2, (i & 16) != 0 ? 0L : j3, (i & 32) != 0 ? 0L : j4, (i & 64) != 0 ? 0L : j5, (i & 128) != 0 ? false : z, (i & 256) != 0 ? false : z2, (i & 512) != 0 ? false : z3, (i & 1024) == 0 ? z4 : false, (i & 2048) != 0 ? null : l, (i & 4096) != 0 ? null : l2, (i & 8192) != 0 ? null : str3, (i & 16384) != 0 ? 0L : j6, (i & 32768) != 0 ? null : str4);
    }
}
