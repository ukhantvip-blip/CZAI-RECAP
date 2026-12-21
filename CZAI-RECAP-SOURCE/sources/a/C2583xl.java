package a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: a.xl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2583xl implements Parcelable {
    public static final Parcelable.Creator<C2583xl> CREATOR = new C2289u1(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2803a;

    public C2583xl(int i) {
        this.f2803a = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2583xl) && this.f2803a == ((C2583xl) obj).f2803a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2803a);
    }

    public final String toString() {
        return J7.m(new StringBuilder("DefaultLazyKey(index="), this.f2803a, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f2803a);
    }
}
