package a;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class BW extends Binder implements InterfaceC1349hw {
    public static final /* synthetic */ int f = 0;
    public final /* synthetic */ CW e;

    public BW(CW cw) {
        this.e = cw;
        attachInterface(this, InterfaceC1349hw.d);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = InterfaceC1349hw.d;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int i3 = parcel.readInt();
        Object objCreateFromParcel = parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null;
        CW cw = this.e;
        cw.getClass();
        cw.a(i3, (Bundle) objCreateFromParcel);
        return true;
    }
}
