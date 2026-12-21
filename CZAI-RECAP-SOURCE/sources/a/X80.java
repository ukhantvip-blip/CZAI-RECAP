package a;

import com.recapai.app.nara.NaraRam;

/* JADX INFO: loaded from: classes.dex */
public final class X80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1377a;

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static String b(long j) {
        if (a(j, 0L)) {
            return "Unspecified";
        }
        if (a(j, NaraRam.DISABLED_BELOW_TOTAL_BYTES)) {
            return "Sp";
        }
        return a(j, 8589934592L) ? "Em" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof X80) {
            return this.f1377a == ((X80) obj).f1377a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1377a);
    }

    public final String toString() {
        return b(this.f1377a);
    }
}
