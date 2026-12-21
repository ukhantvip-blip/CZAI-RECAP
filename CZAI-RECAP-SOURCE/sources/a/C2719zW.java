package a;

import java.io.Serializable;

/* JADX INFO: renamed from: a.zW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2719zW implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f2898a;

    public C2719zW(Throwable th) {
        AbstractC0155Dy.u(th, "exception");
        this.f2898a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2719zW) {
            if (AbstractC0155Dy.n(this.f2898a, ((C2719zW) obj).f2898a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2898a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f2898a + ')';
    }
}
