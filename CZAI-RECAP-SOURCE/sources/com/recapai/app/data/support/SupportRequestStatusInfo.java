package com.recapai.app.data.support;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;

/* JADX INFO: loaded from: classes.dex */
public final class SupportRequestStatusInfo {
    public static final int $stable = 0;
    private final Integer days;
    private final String reason;
    private final String requestId;
    private final SupportDecision status;
    private final Long submittedAtMs;

    public SupportRequestStatusInfo(SupportDecision supportDecision, String str, String str2, Integer num, Long l) {
        AbstractC0155Dy.u(supportDecision, "status");
        this.status = supportDecision;
        this.reason = str;
        this.requestId = str2;
        this.days = num;
        this.submittedAtMs = l;
    }

    public static /* synthetic */ SupportRequestStatusInfo copy$default(SupportRequestStatusInfo supportRequestStatusInfo, SupportDecision supportDecision, String str, String str2, Integer num, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            supportDecision = supportRequestStatusInfo.status;
        }
        if ((i & 2) != 0) {
            str = supportRequestStatusInfo.reason;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = supportRequestStatusInfo.requestId;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            num = supportRequestStatusInfo.days;
        }
        Integer num2 = num;
        if ((i & 16) != 0) {
            l = supportRequestStatusInfo.submittedAtMs;
        }
        return supportRequestStatusInfo.copy(supportDecision, str3, str4, num2, l);
    }

    public final SupportDecision component1() {
        return this.status;
    }

    public final String component2() {
        return this.reason;
    }

    public final String component3() {
        return this.requestId;
    }

    public final Integer component4() {
        return this.days;
    }

    public final Long component5() {
        return this.submittedAtMs;
    }

    public final SupportRequestStatusInfo copy(SupportDecision supportDecision, String str, String str2, Integer num, Long l) {
        AbstractC0155Dy.u(supportDecision, "status");
        return new SupportRequestStatusInfo(supportDecision, str, str2, num, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportRequestStatusInfo)) {
            return false;
        }
        SupportRequestStatusInfo supportRequestStatusInfo = (SupportRequestStatusInfo) obj;
        return this.status == supportRequestStatusInfo.status && AbstractC0155Dy.n(this.reason, supportRequestStatusInfo.reason) && AbstractC0155Dy.n(this.requestId, supportRequestStatusInfo.requestId) && AbstractC0155Dy.n(this.days, supportRequestStatusInfo.days) && AbstractC0155Dy.n(this.submittedAtMs, supportRequestStatusInfo.submittedAtMs);
    }

    public final Integer getDays() {
        return this.days;
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final SupportDecision getStatus() {
        return this.status;
    }

    public final Long getSubmittedAtMs() {
        return this.submittedAtMs;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        String str = this.reason;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.requestId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.days;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.submittedAtMs;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "SupportRequestStatusInfo(status=" + this.status + ", reason=" + this.reason + ", requestId=" + this.requestId + ", days=" + this.days + ", submittedAtMs=" + this.submittedAtMs + ")";
    }

    public /* synthetic */ SupportRequestStatusInfo(SupportDecision supportDecision, String str, String str2, Integer num, Long l, int i, AbstractC0949cl abstractC0949cl) {
        this(supportDecision, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : l);
    }
}
