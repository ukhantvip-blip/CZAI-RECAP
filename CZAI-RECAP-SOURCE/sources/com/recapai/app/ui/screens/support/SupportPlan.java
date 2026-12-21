package com.recapai.app.ui.screens.support;

import a.AbstractC0329Kq;

/* JADX INFO: loaded from: classes2.dex */
public final class SupportPlan {
    public static final int $stable = 0;
    private final int bonusDays;
    private final int months;

    public SupportPlan(int i, int i2) {
        this.months = i;
        this.bonusDays = i2;
    }

    public static /* synthetic */ SupportPlan copy$default(SupportPlan supportPlan, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = supportPlan.months;
        }
        if ((i3 & 2) != 0) {
            i2 = supportPlan.bonusDays;
        }
        return supportPlan.copy(i, i2);
    }

    public final int component1() {
        return this.months;
    }

    public final int component2() {
        return this.bonusDays;
    }

    public final SupportPlan copy(int i, int i2) {
        return new SupportPlan(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportPlan)) {
            return false;
        }
        SupportPlan supportPlan = (SupportPlan) obj;
        return this.months == supportPlan.months && this.bonusDays == supportPlan.bonusDays;
    }

    public final int getBonusDays() {
        return this.bonusDays;
    }

    public final int getMonths() {
        return this.months;
    }

    public final int getPriceKs() {
        return this.months * 5000;
    }

    public final int getTotalDays() {
        return (this.months * 30) + this.bonusDays;
    }

    public int hashCode() {
        return Integer.hashCode(this.bonusDays) + (Integer.hashCode(this.months) * 31);
    }

    public String toString() {
        return AbstractC0329Kq.g("SupportPlan(months=", this.months, ", bonusDays=", this.bonusDays, ")");
    }
}
