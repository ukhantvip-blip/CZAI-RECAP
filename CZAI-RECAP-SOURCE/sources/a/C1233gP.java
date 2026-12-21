package a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: a.gP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1233gP implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1864a;

    public /* synthetic */ C1233gP(int i) {
        this.f1864a = i;
    }

    public static C1311hP a(Parcel parcel, ClassLoader classLoader) {
        H3 h3;
        if (classLoader == null) {
            classLoader = C1233gP.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i = parcel.readInt();
        if (i == 0) {
            h3 = H3.E;
        } else if (i == 1) {
            h3 = H3.W;
        } else {
            if (i != 2) {
                throw new IllegalStateException(AbstractC2146s70.h(i, "Unsupported MutableState policy ", " was restored"));
            }
            h3 = H3.L;
        }
        return new C1311hP(value, h3);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f1864a) {
            case 0:
                return a(parcel, classLoader);
            case 1:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbstractC0885c.b;
                }
                throw new IllegalStateException("superState must be null");
            default:
                return new BU(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f1864a) {
            case 0:
                return new C1311hP[i];
            case 1:
                return new AbstractC0885c[i];
            default:
                return new BU[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f1864a) {
            case 0:
                return a(parcel, null);
            case 1:
                if (parcel.readParcelable(null) == null) {
                    return AbstractC0885c.b;
                }
                throw new IllegalStateException("superState must be null");
            default:
                return new BU(parcel, null);
        }
    }
}
