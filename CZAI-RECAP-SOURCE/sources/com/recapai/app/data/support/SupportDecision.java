package com.recapai.app.data.support;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.AbstractC1753n50;
import a.InterfaceC0172Ep;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public enum SupportDecision {
    PENDING,
    APPROVED,
    REJECTED;

    private static final /* synthetic */ InterfaceC0172Ep $ENTRIES = AbstractC0155Dy.E(values());
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        private Companion() {
        }

        public final SupportDecision parse(String str) {
            String lowerCase;
            String string;
            if (str == null || (string = AbstractC1753n50.t1(str).toString()) == null) {
                lowerCase = null;
            } else {
                lowerCase = string.toLowerCase(Locale.ROOT);
                AbstractC0155Dy.t(lowerCase, "toLowerCase(...)");
            }
            if (lowerCase == null) {
                return null;
            }
            int iHashCode = lowerCase.hashCode();
            if (iHashCode == -682587753) {
                if (lowerCase.equals("pending")) {
                    return SupportDecision.PENDING;
                }
                return null;
            }
            if (iHashCode == -608496514) {
                if (lowerCase.equals("rejected")) {
                    return SupportDecision.REJECTED;
                }
                return null;
            }
            if (iHashCode == 1185244855 && lowerCase.equals("approved")) {
                return SupportDecision.APPROVED;
            }
            return null;
        }

        public /* synthetic */ Companion(AbstractC0949cl abstractC0949cl) {
            this();
        }
    }

    public static InterfaceC0172Ep getEntries() {
        return $ENTRIES;
    }
}
