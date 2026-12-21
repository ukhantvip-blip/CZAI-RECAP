package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;

/* JADX INFO: loaded from: classes.dex */
public interface KeyCheckResult {

    public static final class Invalid implements KeyCheckResult {
        public static final int $stable = 0;
        public static final Invalid INSTANCE = new Invalid();

        private Invalid() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Invalid);
        }

        public int hashCode() {
            return 1826685874;
        }

        public String toString() {
            return "Invalid";
        }
    }

    public static final class LocationBlocked implements KeyCheckResult {
        public static final int $stable = 0;
        public static final LocationBlocked INSTANCE = new LocationBlocked();

        private LocationBlocked() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof LocationBlocked);
        }

        public int hashCode() {
            return 658692914;
        }

        public String toString() {
            return "LocationBlocked";
        }
    }

    public static final class NetworkError implements KeyCheckResult {
        public static final int $stable = 0;
        public static final NetworkError INSTANCE = new NetworkError();

        private NetworkError() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NetworkError);
        }

        public int hashCode() {
            return -1452048481;
        }

        public String toString() {
            return "NetworkError";
        }
    }

    public static final class NoFreeTier implements KeyCheckResult {
        public static final int $stable = 0;
        public static final NoFreeTier INSTANCE = new NoFreeTier();

        private NoFreeTier() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NoFreeTier);
        }

        public int hashCode() {
            return -1279117388;
        }

        public String toString() {
            return "NoFreeTier";
        }
    }

    public static final class NoQuota implements KeyCheckResult {
        public static final int $stable = 0;
        private final Long retryAfterMs;
        private final RateLimitScope scope;

        /* JADX WARN: Multi-variable type inference failed */
        public NoQuota() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ NoQuota copy$default(NoQuota noQuota, RateLimitScope rateLimitScope, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                rateLimitScope = noQuota.scope;
            }
            if ((i & 2) != 0) {
                l = noQuota.retryAfterMs;
            }
            return noQuota.copy(rateLimitScope, l);
        }

        public final RateLimitScope component1() {
            return this.scope;
        }

        public final Long component2() {
            return this.retryAfterMs;
        }

        public final NoQuota copy(RateLimitScope rateLimitScope, Long l) {
            AbstractC0155Dy.u(rateLimitScope, "scope");
            return new NoQuota(rateLimitScope, l);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NoQuota)) {
                return false;
            }
            NoQuota noQuota = (NoQuota) obj;
            return this.scope == noQuota.scope && AbstractC0155Dy.n(this.retryAfterMs, noQuota.retryAfterMs);
        }

        public final Long getRetryAfterMs() {
            return this.retryAfterMs;
        }

        public final RateLimitScope getScope() {
            return this.scope;
        }

        public int hashCode() {
            int iHashCode = this.scope.hashCode() * 31;
            Long l = this.retryAfterMs;
            return iHashCode + (l == null ? 0 : l.hashCode());
        }

        public String toString() {
            return "NoQuota(scope=" + this.scope + ", retryAfterMs=" + this.retryAfterMs + ")";
        }

        public NoQuota(RateLimitScope rateLimitScope, Long l) {
            AbstractC0155Dy.u(rateLimitScope, "scope");
            this.scope = rateLimitScope;
            this.retryAfterMs = l;
        }

        public /* synthetic */ NoQuota(RateLimitScope rateLimitScope, Long l, int i, AbstractC0949cl abstractC0949cl) {
            this((i & 1) != 0 ? RateLimitScope.UNKNOWN : rateLimitScope, (i & 2) != 0 ? null : l);
        }
    }

    public static final class ServerBusy implements KeyCheckResult {
        public static final int $stable = 0;
        public static final ServerBusy INSTANCE = new ServerBusy();

        private ServerBusy() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ServerBusy);
        }

        public int hashCode() {
            return 1568730177;
        }

        public String toString() {
            return "ServerBusy";
        }
    }

    public static final class Valid implements KeyCheckResult {
        public static final int $stable = 0;
        public static final Valid INSTANCE = new Valid();

        private Valid() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Valid);
        }

        public int hashCode() {
            return -2118331273;
        }

        public String toString() {
            return "Valid";
        }
    }
}
