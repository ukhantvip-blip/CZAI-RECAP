package a;

/* JADX INFO: renamed from: a.Mu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0384Mu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f788a;

    public C0384Mu(int i) {
        this.f788a = i;
        if (i <= 0) {
            throw new IllegalArgumentException(AbstractC2146s70.h(i, "Provided count ", " should be larger than zero").toString());
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0384Mu) {
            if (this.f788a == ((C0384Mu) obj).f788a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return -this.f788a;
    }
}
