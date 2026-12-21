package androidx.versionedparcelable;

import a.C2289u1;
import a.Hc0;
import a.Ic0;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new C2289u1(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ic0 f3049a;

    public ParcelImpl(Parcel parcel) {
        this.f3049a = new Hc0(parcel).h();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new Hc0(parcel).l(this.f3049a);
    }
}
