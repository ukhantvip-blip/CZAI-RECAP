package a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: a.rE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2077rE implements Parcelable {
    public static final Parcelable.Creator<C2077rE> CREATOR = new C2289u1(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2435a;
    public int b;
    public boolean c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f2435a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c ? 1 : 0);
    }
}
