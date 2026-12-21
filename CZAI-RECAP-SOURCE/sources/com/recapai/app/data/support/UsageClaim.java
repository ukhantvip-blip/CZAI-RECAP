package com.recapai.app.data.support;

import a.AbstractC0329Kq;
import a.J7;

/* JADX INFO: loaded from: classes.dex */
public final class UsageClaim {
    public static final int $stable = 0;
    private final boolean allowed;
    private final int dailyLimit;
    private final int used;

    public UsageClaim(boolean z, int i, int i2) {
        this.allowed = z;
        this.used = i;
        this.dailyLimit = i2;
    }

    public static /* synthetic */ UsageClaim copy$default(UsageClaim usageClaim, boolean z, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = usageClaim.allowed;
        }
        if ((i3 & 2) != 0) {
            i = usageClaim.used;
        }
        if ((i3 & 4) != 0) {
            i2 = usageClaim.dailyLimit;
        }
        return usageClaim.copy(z, i, i2);
    }

    public final boolean component1() {
        return this.allowed;
    }

    public final int component2() {
        return this.used;
    }

    public final int component3() {
        return this.dailyLimit;
    }

    public final UsageClaim copy(boolean z, int i, int i2) {
        return new UsageClaim(z, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UsageClaim)) {
            return false;
        }
        UsageClaim usageClaim = (UsageClaim) obj;
        return this.allowed == usageClaim.allowed && this.used == usageClaim.used && this.dailyLimit == usageClaim.dailyLimit;
    }

    public final boolean getAllowed() {
        return this.allowed;
    }

    public final int getDailyLimit() {
        return this.dailyLimit;
    }

    public final int getUsed() {
        return this.used;
    }

    public int hashCode() {
        return Integer.hashCode(this.dailyLimit) + AbstractC0329Kq.b(this.used, Boolean.hashCode(this.allowed) * 31, 31);
    }

    public String toString() {
        boolean z = this.allowed;
        int i = this.used;
        int i2 = this.dailyLimit;
        StringBuilder sb = new StringBuilder("UsageClaim(allowed=");
        sb.append(z);
        sb.append(", used=");
        sb.append(i);
        sb.append(", dailyLimit=");
        return J7.n(sb, i2, ")");
    }
}
