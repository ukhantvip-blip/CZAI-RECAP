package androidx.core.graphics.drawable;

import a.Gc0;
import a.Hc0;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(Gc0 gc0) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f2946a = gc0.f(iconCompat.f2946a, 1);
        byte[] bArr = iconCompat.c;
        if (gc0.e(2)) {
            Parcel parcel = ((Hc0) gc0).e;
            int i = parcel.readInt();
            if (i < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.d = gc0.g(iconCompat.d, 3);
        iconCompat.e = gc0.f(iconCompat.e, 4);
        iconCompat.f = gc0.f(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) gc0.g(iconCompat.g, 6);
        String string = iconCompat.i;
        if (gc0.e(7)) {
            string = ((Hc0) gc0).e.readString();
        }
        iconCompat.i = string;
        String string2 = iconCompat.j;
        if (gc0.e(8)) {
            string2 = ((Hc0) gc0).e.readString();
        }
        iconCompat.j = string2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.f2946a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                } else {
                    byte[] bArr3 = iconCompat.c;
                    iconCompat.b = bArr3;
                    iconCompat.f2946a = 3;
                    iconCompat.e = 0;
                    iconCompat.f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.b = str;
                if (iconCompat.f2946a == 2 && iconCompat.j == null) {
                    iconCompat.j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, Gc0 gc0) {
        gc0.getClass();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.f2946a) {
            case -1:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.b;
                break;
            case 4:
            case 6:
                iconCompat.c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.f2946a;
        if (-1 != i) {
            gc0.j(i, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            gc0.i(2);
            int length = bArr.length;
            Parcel parcel = ((Hc0) gc0).e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            gc0.k(parcelable, 3);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            gc0.j(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            gc0.j(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            gc0.k(colorStateList, 6);
        }
        String str = iconCompat.i;
        if (str != null) {
            gc0.i(7);
            ((Hc0) gc0).e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            gc0.i(8);
            ((Hc0) gc0).e.writeString(str2);
        }
    }
}
