package com.recapai.app.data.support;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.AbstractC2146s70;

/* JADX INFO: loaded from: classes.dex */
public final class SupportRequestReview {
    public static final int $stable = 0;
    private final Long decidedAtMs;
    private final String rejectReason;
    private final String requestId;
    private final String status;

    public SupportRequestReview(String str, String str2, String str3, Long l) {
        AbstractC0155Dy.u(str, "requestId");
        AbstractC0155Dy.u(str2, "status");
        this.requestId = str;
        this.status = str2;
        this.rejectReason = str3;
        this.decidedAtMs = l;
    }

    public static /* synthetic */ SupportRequestReview copy$default(SupportRequestReview supportRequestReview, String str, String str2, String str3, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = supportRequestReview.requestId;
        }
        if ((i & 2) != 0) {
            str2 = supportRequestReview.status;
        }
        if ((i & 4) != 0) {
            str3 = supportRequestReview.rejectReason;
        }
        if ((i & 8) != 0) {
            l = supportRequestReview.decidedAtMs;
        }
        return supportRequestReview.copy(str, str2, str3, l);
    }

    public final String component1() {
        return this.requestId;
    }

    public final String component2() {
        return this.status;
    }

    public final String component3() {
        return this.rejectReason;
    }

    public final Long component4() {
        return this.decidedAtMs;
    }

    public final SupportRequestReview copy(String str, String str2, String str3, Long l) {
        AbstractC0155Dy.u(str, "requestId");
        AbstractC0155Dy.u(str2, "status");
        return new SupportRequestReview(str, str2, str3, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportRequestReview)) {
            return false;
        }
        SupportRequestReview supportRequestReview = (SupportRequestReview) obj;
        return AbstractC0155Dy.n(this.requestId, supportRequestReview.requestId) && AbstractC0155Dy.n(this.status, supportRequestReview.status) && AbstractC0155Dy.n(this.rejectReason, supportRequestReview.rejectReason) && AbstractC0155Dy.n(this.decidedAtMs, supportRequestReview.decidedAtMs);
    }

    public final Long getDecidedAtMs() {
        return this.decidedAtMs;
    }

    public final String getRejectReason() {
        return this.rejectReason;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iD = AbstractC2146s70.d(this.requestId.hashCode() * 31, 31, this.status);
        String str = this.rejectReason;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.decidedAtMs;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        String str = this.requestId;
        String str2 = this.status;
        String str3 = this.rejectReason;
        Long l = this.decidedAtMs;
        StringBuilder sbN = AbstractC2146s70.n("SupportRequestReview(requestId=", str, ", status=", str2, ", rejectReason=");
        sbN.append(str3);
        sbN.append(", decidedAtMs=");
        sbN.append(l);
        sbN.append(")");
        return sbN.toString();
    }

    public /* synthetic */ SupportRequestReview(String str, String str2, String str3, Long l, int i, AbstractC0949cl abstractC0949cl) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : l);
    }
}
