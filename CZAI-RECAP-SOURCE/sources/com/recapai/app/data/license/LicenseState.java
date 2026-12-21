package com.recapai.app.data.license;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.AbstractC1324hb;
import a.AbstractC2146s70;

/* JADX INFO: loaded from: classes.dex */
public abstract class LicenseState {
    public static final int $stable = 0;

    public static final class Active extends LicenseState {
        public static final int $stable = 0;
        private final boolean updateAvailable;
        private final String updateUrl;

        /* JADX WARN: Multi-variable type inference failed */
        public Active() {
            this(false, null, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Active copy$default(Active active, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = active.updateAvailable;
            }
            if ((i & 2) != 0) {
                str = active.updateUrl;
            }
            return active.copy(z, str);
        }

        public final boolean component1() {
            return this.updateAvailable;
        }

        public final String component2() {
            return this.updateUrl;
        }

        public final Active copy(boolean z, String str) {
            return new Active(z, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Active)) {
                return false;
            }
            Active active = (Active) obj;
            return this.updateAvailable == active.updateAvailable && AbstractC0155Dy.n(this.updateUrl, active.updateUrl);
        }

        public final boolean getUpdateAvailable() {
            return this.updateAvailable;
        }

        public final String getUpdateUrl() {
            return this.updateUrl;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.updateAvailable) * 31;
            String str = this.updateUrl;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Active(updateAvailable=" + this.updateAvailable + ", updateUrl=" + this.updateUrl + ")";
        }

        public /* synthetic */ Active(boolean z, String str, int i, AbstractC0949cl abstractC0949cl) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str);
        }

        public Active(boolean z, String str) {
            super(null);
            this.updateAvailable = z;
            this.updateUrl = str;
        }
    }

    public static final class Expiring extends LicenseState {
        public static final int $stable = 0;
        private final int daysLeft;
        private final boolean updateAvailable;
        private final String updateUrl;

        public /* synthetic */ Expiring(int i, boolean z, String str, int i2, AbstractC0949cl abstractC0949cl) {
            this(i, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : str);
        }

        public static /* synthetic */ Expiring copy$default(Expiring expiring, int i, boolean z, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = expiring.daysLeft;
            }
            if ((i2 & 2) != 0) {
                z = expiring.updateAvailable;
            }
            if ((i2 & 4) != 0) {
                str = expiring.updateUrl;
            }
            return expiring.copy(i, z, str);
        }

        public final int component1() {
            return this.daysLeft;
        }

        public final boolean component2() {
            return this.updateAvailable;
        }

        public final String component3() {
            return this.updateUrl;
        }

        public final Expiring copy(int i, boolean z, String str) {
            return new Expiring(i, z, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Expiring)) {
                return false;
            }
            Expiring expiring = (Expiring) obj;
            return this.daysLeft == expiring.daysLeft && this.updateAvailable == expiring.updateAvailable && AbstractC0155Dy.n(this.updateUrl, expiring.updateUrl);
        }

        public final int getDaysLeft() {
            return this.daysLeft;
        }

        public final boolean getUpdateAvailable() {
            return this.updateAvailable;
        }

        public final String getUpdateUrl() {
            return this.updateUrl;
        }

        public int hashCode() {
            int iE = AbstractC2146s70.e(Integer.hashCode(this.daysLeft) * 31, 31, this.updateAvailable);
            String str = this.updateUrl;
            return iE + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            int i = this.daysLeft;
            boolean z = this.updateAvailable;
            String str = this.updateUrl;
            StringBuilder sb = new StringBuilder("Expiring(daysLeft=");
            sb.append(i);
            sb.append(", updateAvailable=");
            sb.append(z);
            sb.append(", updateUrl=");
            return AbstractC2146s70.m(sb, str, ")");
        }

        public Expiring(int i, boolean z, String str) {
            super(null);
            this.daysLeft = i;
            this.updateAvailable = z;
            this.updateUrl = str;
        }
    }

    public static final class Locked extends LicenseState {
        public static final int $stable = 0;
        private final LockReason reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Locked(LockReason lockReason) {
            super(null);
            AbstractC0155Dy.u(lockReason, "reason");
            this.reason = lockReason;
        }

        public static /* synthetic */ Locked copy$default(Locked locked, LockReason lockReason, int i, Object obj) {
            if ((i & 1) != 0) {
                lockReason = locked.reason;
            }
            return locked.copy(lockReason);
        }

        public final LockReason component1() {
            return this.reason;
        }

        public final Locked copy(LockReason lockReason) {
            AbstractC0155Dy.u(lockReason, "reason");
            return new Locked(lockReason);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Locked) && this.reason == ((Locked) obj).reason;
        }

        public final LockReason getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Locked(reason=" + this.reason + ")";
        }
    }

    public static final class UpdateRequired extends LicenseState {
        public static final int $stable = 0;
        private final String message;
        private final String updateUrl;

        public UpdateRequired(String str, String str2) {
            super(null);
            this.message = str;
            this.updateUrl = str2;
        }

        public static /* synthetic */ UpdateRequired copy$default(UpdateRequired updateRequired, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = updateRequired.message;
            }
            if ((i & 2) != 0) {
                str2 = updateRequired.updateUrl;
            }
            return updateRequired.copy(str, str2);
        }

        public final String component1() {
            return this.message;
        }

        public final String component2() {
            return this.updateUrl;
        }

        public final UpdateRequired copy(String str, String str2) {
            return new UpdateRequired(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateRequired)) {
                return false;
            }
            UpdateRequired updateRequired = (UpdateRequired) obj;
            return AbstractC0155Dy.n(this.message, updateRequired.message) && AbstractC0155Dy.n(this.updateUrl, updateRequired.updateUrl);
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getUpdateUrl() {
            return this.updateUrl;
        }

        public int hashCode() {
            String str = this.message;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.updateUrl;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return AbstractC1324hb.g("UpdateRequired(message=", this.message, ", updateUrl=", this.updateUrl, ")");
        }
    }

    private LicenseState() {
    }

    public /* synthetic */ LicenseState(AbstractC0949cl abstractC0949cl) {
        this();
    }
}
