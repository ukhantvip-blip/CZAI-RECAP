package a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: a.dP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1000dP extends I40 implements Parcelable, EI, InterfaceC2528x30 {
    public static final Parcelable.Creator<C1000dP> CREATOR = new C2289u1(11);
    public C2294u30 b;

    public C1000dP(float f) {
        this.b = new C2294u30(f);
    }

    @Override // a.InterfaceC2528x30
    public final InterfaceC2684z30 a() {
        return H3.W;
    }

    public final float d() {
        return ((C2294u30) AbstractC2138s30.s(this.b, this)).c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // a.H40
    public final J40 e() {
        return this.b;
    }

    public final void f(float f) {
        AbstractC1593l30 abstractC1593l30J;
        C2294u30 c2294u30 = (C2294u30) AbstractC2138s30.i(this.b);
        if (c2294u30.c == f) {
            return;
        }
        C2294u30 c2294u31 = this.b;
        synchronized (AbstractC2138s30.b) {
            abstractC1593l30J = AbstractC2138s30.j();
            ((C2294u30) AbstractC2138s30.n(c2294u31, this, abstractC1593l30J, c2294u30)).c = f;
        }
        AbstractC2138s30.m(abstractC1593l30J, this);
    }

    @Override // a.H40
    public final void g(J40 j40) {
        AbstractC0155Dy.s(j40, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.b = (C2294u30) j40;
    }

    @Override // a.H40
    public final J40 i(J40 j40, J40 j41, J40 j42) {
        if (((C2294u30) j41).c == ((C2294u30) j42).c) {
            return j41;
        }
        return null;
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((C2294u30) AbstractC2138s30.i(this.b)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(d());
    }
}
