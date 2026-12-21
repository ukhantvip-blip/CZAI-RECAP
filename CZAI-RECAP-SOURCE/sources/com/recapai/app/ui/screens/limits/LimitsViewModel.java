package com.recapai.app.ui.screens.limits;

import a.AbstractC0155Dy;
import a.AbstractC2730zd0;
import a.InterfaceC2686z40;
import com.recapai.app.data.support.HistoryProject;
import com.recapai.app.data.support.UsageLimits;
import com.recapai.app.ui.navigation.Routes;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class LimitsViewModel extends AbstractC2730zd0 {
    public static final int $stable = 8;
    private final UsageLimits limits;

    public LimitsViewModel(UsageLimits usageLimits) {
        AbstractC0155Dy.u(usageLimits, "limits");
        this.limits = usageLimits;
    }

    public final void checkHistoryFull(List<HistoryProject> list) {
        AbstractC0155Dy.u(list, "projects");
        this.limits.checkHistoryFull(list);
    }

    public final void dismissDailyLimit() {
        this.limits.dismissDailyLimit();
    }

    public final void dismissHistoryFull() {
        this.limits.dismissHistoryFull();
    }

    public final InterfaceC2686z40 getClaimErrorFlow() {
        return this.limits.getClaimErrorFlow();
    }

    public final InterfaceC2686z40 getConfigFlow() {
        return this.limits.getConfigFlow();
    }

    public final InterfaceC2686z40 getDailyLimitFlow() {
        return this.limits.getDailyLimitFlow();
    }

    public final InterfaceC2686z40 getHistoryFullProject() {
        return this.limits.getHistoryFullProject();
    }

    public final InterfaceC2686z40 getLastClaimFlow() {
        return this.limits.getLastClaimFlow();
    }

    public final InterfaceC2686z40 getPendingClaimsFlow() {
        return this.limits.getPendingClaimsFlow();
    }

    public final InterfaceC2686z40 getPlanKnownFlow() {
        return this.limits.getPlanKnownFlow();
    }

    public final InterfaceC2686z40 getShowDailyLimitDialog() {
        return this.limits.getShowDailyLimitDialog();
    }

    public final InterfaceC2686z40 getUsedTodayFlow() {
        return this.limits.getUsedTodayFlow();
    }

    public final InterfaceC2686z40 isClaimingFlow() {
        return this.limits.isClaimingFlow();
    }

    public final InterfaceC2686z40 isVipFlow() {
        return this.limits.isVipFlow();
    }

    public final void onStep2Success(String str) {
        AbstractC0155Dy.u(str, Routes.ARG_PROJECT_ID);
        this.limits.onStep2Success(str);
    }

    public final void recordStep2Offline(String str) {
        AbstractC0155Dy.u(str, Routes.ARG_PROJECT_ID);
        this.limits.recordStep2Offline(str);
    }

    public final void refresh() {
        this.limits.refresh();
    }

    public final void refreshUsage() {
        this.limits.refreshUsage();
    }

    public final void setHistoryFullTarget(HistoryProject historyProject) {
        this.limits.setHistoryFullTarget(historyProject);
    }

    public final void syncPendingClaims() {
        this.limits.syncPendingClaims();
    }
}
