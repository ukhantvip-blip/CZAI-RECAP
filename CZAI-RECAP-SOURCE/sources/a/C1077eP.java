package a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: a.eP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1077eP extends I40 implements Parcelable, HI, InterfaceC2528x30 {
    public static final Parcelable.Creator<C1077eP> CREATOR = new C2289u1(12);
    public C2372v30 b;

    public C1077eP(int i) {
        this.b = new C2372v30(i);
    }

    @Override // a.InterfaceC2528x30
    public final InterfaceC2684z30 a() {
        return H3.W;
    }

    public final int d() {
        return ((C2372v30) AbstractC2138s30.s(this.b, this)).c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // a.H40
    public final J40 e() {
        return this.b;
    }

    public final void f(int i) {
        AbstractC1593l30 abstractC1593l30J;
        C2372v30 c2372v30 = (C2372v30) AbstractC2138s30.i(this.b);
        if (c2372v30.c != i) {
            C2372v30 c2372v31 = this.b;
            synchronized (AbstractC2138s30.b) {
                abstractC1593l30J = AbstractC2138s30.j();
                ((C2372v30) AbstractC2138s30.n(c2372v31, this, abstractC1593l30J, c2372v30)).c = i;
            }
            AbstractC2138s30.m(abstractC1593l30J, this);
        }
    }

    @Override // a.H40
    public final void g(J40 j40) {
        AbstractC0155Dy.s(j40, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.b = (C2372v30) j40;
    }

    @Override // a.H40
    public final J40 i(J40 j40, J40 j41, J40 j42) {
        if (((C2372v30) j41).c == ((C2372v30) j42).c) {
            return j41;
        }
        return null;
    }

    public final String toString() {
        return "MutableIntState(value=" + ((C2372v30) AbstractC2138s30.i(this.b)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(d());
    }
}
