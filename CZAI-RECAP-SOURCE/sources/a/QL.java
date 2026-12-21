package a;

import android.app.Notification;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class QL {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f985a;
    public final int b;
    public final String c = null;
    public final Notification d;

    public QL(String str, int i, Notification notification) {
        this.f985a = str;
        this.b = i;
        this.d = notification;
    }

    public final void a(InterfaceC1193fw interfaceC1193fw) {
        String str = this.f985a;
        int i = this.b;
        String str2 = this.c;
        C1037dw c1037dw = (C1037dw) interfaceC1193fw;
        c1037dw.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC1193fw.c);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i);
            parcelObtain.writeString(str2);
            Notification notification = this.d;
            if (notification != null) {
                parcelObtain.writeInt(1);
                notification.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            c1037dw.e.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.f985a);
        sb.append(", id:");
        sb.append(this.b);
        sb.append(", tag:");
        return AbstractC2146s70.m(sb, this.c, "]");
    }
}
