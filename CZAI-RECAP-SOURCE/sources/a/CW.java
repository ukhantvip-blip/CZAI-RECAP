package a;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class CW implements Parcelable {
    public static final Parcelable.Creator<CW> CREATOR = new C2289u1(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC1349hw f248a;

    public void a(int i, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            try {
                if (this.f248a == null) {
                    this.f248a = new BW(this);
                }
                parcel.writeStrongBinder(this.f248a.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
