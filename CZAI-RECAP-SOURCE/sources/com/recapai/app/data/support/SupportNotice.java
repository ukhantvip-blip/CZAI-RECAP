package com.recapai.app.data.support;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.LM;

/* JADX INFO: loaded from: classes.dex */
public final class SupportNotice {
    public static final int $stable = 0;
    private final long atMs;
    private final Integer days;
    private final String reason;
    private final String requestId;
    private final SupportDecision status;
    private final Long vipUntilMs;

    public SupportNotice(SupportDecision supportDecision, String str, String str2, long j, Integer num, Long l) {
        AbstractC0155Dy.u(supportDecision, "status");
        this.status = supportDecision;
        this.reason = str;
        this.requestId = str2;
        this.atMs = j;
        this.days = num;
        this.vipUntilMs = l;
    }

    public static /* synthetic */ SupportNotice copy$default(SupportNotice supportNotice, SupportDecision supportDecision, String str, String str2, long j, Integer num, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            supportDecision = supportNotice.status;
        }
        if ((i & 2) != 0) {
            str = supportNotice.reason;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = supportNotice.requestId;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            j = supportNotice.atMs;
        }
        long j2 = j;
        if ((i & 16) != 0) {
            num = supportNotice.days;
        }
        Integer num2 = num;
        if ((i & 32) != 0) {
            l = supportNotice.vipUntilMs;
        }
        return supportNotice.copy(supportDecision, str3, str4, j2, num2, l);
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

    public final long component4() {
        return this.atMs;
    }

    public final Integer component5() {
        return this.days;
    }

    public final Long component6() {
        return this.vipUntilMs;
    }

    public final SupportNotice copy(SupportDecision supportDecision, String str, String str2, long j, Integer num, Long l) {
        AbstractC0155Dy.u(supportDecision, "status");
        return new SupportNotice(supportDecision, str, str2, j, num, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportNotice)) {
            return false;
        }
        SupportNotice supportNotice = (SupportNotice) obj;
        return this.status == supportNotice.status && AbstractC0155Dy.n(this.reason, supportNotice.reason) && AbstractC0155Dy.n(this.requestId, supportNotice.requestId) && this.atMs == supportNotice.atMs && AbstractC0155Dy.n(this.days, supportNotice.days) && AbstractC0155Dy.n(this.vipUntilMs, supportNotice.vipUntilMs);
    }

    public final long getAtMs() {
        return this.atMs;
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

    public final Long getVipUntilMs() {
        return this.vipUntilMs;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        String str = this.reason;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.requestId;
        int iB = LM.b((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.atMs);
        Integer num = this.days;
        int iHashCode3 = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.vipUntilMs;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "SupportNotice(status=" + this.status + ", reason=" + this.reason + ", requestId=" + this.requestId + ", atMs=" + this.atMs + ", days=" + this.days + ", vipUntilMs=" + this.vipUntilMs + ")";
    }

    public /* synthetic */ SupportNotice(SupportDecision supportDecision, String str, String str2, long j, Integer num, Long l, int i, AbstractC0949cl abstractC0949cl) {
        this(supportDecision, str, str2, j, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : l);
    }
}
