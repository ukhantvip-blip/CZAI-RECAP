package a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: a.aw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0803aw implements InterfaceC0882bw {
    public IBinder e;

    @Override // a.InterfaceC0882bw
    public final void a(String[] strArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC0882bw.f1631a);
            parcelObtain.writeStringArray(strArr);
            this.e.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.e;
    }
}
