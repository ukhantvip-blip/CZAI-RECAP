package androidx.core.app;

import a.Gc0;
import a.Hc0;
import a.Ic0;
import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(Gc0 gc0) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        Ic0 ic0H = remoteActionCompat.f2944a;
        if (gc0.e(1)) {
            ic0H = gc0.h();
        }
        remoteActionCompat.f2944a = (IconCompat) ic0H;
        CharSequence charSequence = remoteActionCompat.b;
        if (gc0.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((Hc0) gc0).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (gc0.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((Hc0) gc0).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) gc0.g(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        if (gc0.e(5)) {
            z = ((Hc0) gc0).e.readInt() != 0;
        }
        remoteActionCompat.e = z;
        boolean z2 = remoteActionCompat.f;
        if (gc0.e(6)) {
            z2 = ((Hc0) gc0).e.readInt() != 0;
        }
        remoteActionCompat.f = z2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, Gc0 gc0) {
        gc0.getClass();
        IconCompat iconCompat = remoteActionCompat.f2944a;
        gc0.i(1);
        gc0.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        gc0.i(2);
        Parcel parcel = ((Hc0) gc0).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        gc0.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        gc0.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        gc0.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        gc0.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
