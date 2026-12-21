package com.recapai.app.data.support;

import a.AbstractC0155Dy;
import a.AbstractC0329Kq;
import a.AbstractC0949cl;
import a.AbstractC1753n50;
import a.AbstractC2146s70;
import a.J7;
import a.LM;
import com.google.gson.Gson;

/* JADX INFO: loaded from: classes.dex */
public final class SupportRequestStatus {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final int amountKs;
    private final int days;
    private final Long decidedAtMs;
    private final String rejectReason;
    private final String requestId;
    private final String status;
    private final long submittedAtMs;

    public static final class Companion {
        private Companion() {
        }

        public final SupportRequestStatus fromJson(String str) {
            if (str == null || AbstractC1753n50.R0(str)) {
                return null;
            }
            try {
                return (SupportRequestStatus) new Gson().fromJson(str, SupportRequestStatus.class);
            } catch (Exception unused) {
                return null;
            }
        }

        public /* synthetic */ Companion(AbstractC0949cl abstractC0949cl) {
            this();
        }
    }

    public SupportRequestStatus(String str, String str2, int i, int i2, long j, String str3, Long l) {
        AbstractC0155Dy.u(str, "requestId");
        AbstractC0155Dy.u(str2, "status");
        this.requestId = str;
        this.status = str2;
        this.days = i;
        this.amountKs = i2;
        this.submittedAtMs = j;
        this.rejectReason = str3;
        this.decidedAtMs = l;
    }

    public final String component1() {
        return this.requestId;
    }

    public final String component2() {
        return this.status;
    }

    public final int component3() {
        return this.days;
    }

    public final int component4() {
        return this.amountKs;
    }

    public final long component5() {
        return this.submittedAtMs;
    }

    public final String component6() {
        return this.rejectReason;
    }

    public final Long component7() {
        return this.decidedAtMs;
    }

    public final SupportRequestStatus copy(String str, String str2, int i, int i2, long j, String str3, Long l) {
        AbstractC0155Dy.u(str, "requestId");
        AbstractC0155Dy.u(str2, "status");
        return new SupportRequestStatus(str, str2, i, i2, j, str3, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportRequestStatus)) {
            return false;
        }
        SupportRequestStatus supportRequestStatus = (SupportRequestStatus) obj;
        return AbstractC0155Dy.n(this.requestId, supportRequestStatus.requestId) && AbstractC0155Dy.n(this.status, supportRequestStatus.status) && this.days == supportRequestStatus.days && this.amountKs == supportRequestStatus.amountKs && this.submittedAtMs == supportRequestStatus.submittedAtMs && AbstractC0155Dy.n(this.rejectReason, supportRequestStatus.rejectReason) && AbstractC0155Dy.n(this.decidedAtMs, supportRequestStatus.decidedAtMs);
    }

    public final int getAmountKs() {
        return this.amountKs;
    }

    public final int getDays() {
        return this.days;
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

    public final long getSubmittedAtMs() {
        return this.submittedAtMs;
    }

    public int hashCode() {
        int iB = LM.b(AbstractC0329Kq.b(this.amountKs, AbstractC0329Kq.b(this.days, AbstractC2146s70.d(this.requestId.hashCode() * 31, 31, this.status), 31), 31), 31, this.submittedAtMs);
        String str = this.rejectReason;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.decidedAtMs;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final boolean isOpen() {
        return AbstractC0155Dy.n(this.status, "pending");
    }

    public final String toJson() {
        String json = new Gson().toJson(this);
        AbstractC0155Dy.t(json, "toJson(...)");
        return json;
    }

    public String toString() {
        String str = this.requestId;
        String str2 = this.status;
        int i = this.days;
        int i2 = this.amountKs;
        long j = this.submittedAtMs;
        String str3 = this.rejectReason;
        Long l = this.decidedAtMs;
        StringBuilder sbN = AbstractC2146s70.n("SupportRequestStatus(requestId=", str, ", status=", str2, ", days=");
        J7.z(sbN, i, ", amountKs=", i2, ", submittedAtMs=");
        sbN.append(j);
        sbN.append(", rejectReason=");
        sbN.append(str3);
        sbN.append(", decidedAtMs=");
        sbN.append(l);
        sbN.append(")");
        return sbN.toString();
    }

    public /* synthetic */ SupportRequestStatus(String str, String str2, int i, int i2, long j, String str3, Long l, int i3, AbstractC0949cl abstractC0949cl) {
        this(str, str2, i, i2, j, (i3 & 32) != 0 ? null : str3, (i3 & 64) != 0 ? null : l);
    }
}
