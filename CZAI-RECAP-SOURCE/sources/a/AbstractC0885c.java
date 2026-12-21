package a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: a.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0885c implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Parcelable f1634a;
    public static final C0807b b = new C0807b();
    public static final Parcelable.Creator<AbstractC0885c> CREATOR = new C1233gP(1);

    public AbstractC0885c() {
        this.f1634a = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f1634a, i);
    }

    public AbstractC0885c(Parcelable parcelable) {
        if (parcelable != null) {
            this.f1634a = parcelable == b ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbstractC0885c(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f1634a = parcelable == null ? b : parcelable;
    }
}
