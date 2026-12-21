package a;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* JADX INFO: renamed from: a.rQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2089rQ {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f2444a;
    public IconCompat b;
    public String c;
    public String d;
    public boolean e;
    public boolean f;

    public static C2089rQ a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("icon");
        CharSequence charSequence = bundle.getCharSequence("name");
        IconCompat iconCompatA = bundle2 != null ? IconCompat.a(bundle2) : null;
        String string = bundle.getString("uri");
        String string2 = bundle.getString("key");
        boolean z = bundle.getBoolean("isBot");
        boolean z2 = bundle.getBoolean("isImportant");
        C2089rQ c2089rQ = new C2089rQ();
        c2089rQ.f2444a = charSequence;
        c2089rQ.b = iconCompatA;
        c2089rQ.c = string;
        c2089rQ.d = string2;
        c2089rQ.e = z;
        c2089rQ.f = z2;
        return c2089rQ;
    }

    public final Bundle b() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("name", this.f2444a);
        IconCompat iconCompat = this.b;
        if (iconCompat != null) {
            bundle = new Bundle();
            switch (iconCompat.f2946a) {
                case -1:
                    bundle.putParcelable("obj", (Parcelable) iconCompat.b);
                    break;
                case 0:
                default:
                    throw new IllegalArgumentException("Invalid icon");
                case 1:
                case 5:
                    bundle.putParcelable("obj", (Bitmap) iconCompat.b);
                    break;
                case 2:
                case 4:
                case 6:
                    bundle.putString("obj", (String) iconCompat.b);
                    break;
                case 3:
                    bundle.putByteArray("obj", (byte[]) iconCompat.b);
                    break;
            }
            bundle.putInt("type", iconCompat.f2946a);
            bundle.putInt("int1", iconCompat.e);
            bundle.putInt("int2", iconCompat.f);
            bundle.putString("string1", iconCompat.j);
            ColorStateList colorStateList = iconCompat.g;
            if (colorStateList != null) {
                bundle.putParcelable("tint_list", colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.h;
            if (mode != IconCompat.k) {
                bundle.putString("tint_mode", mode.name());
            }
        } else {
            bundle = null;
        }
        bundle2.putBundle("icon", bundle);
        bundle2.putString("uri", this.c);
        bundle2.putString("key", this.d);
        bundle2.putBoolean("isBot", this.e);
        bundle2.putBoolean("isImportant", this.f);
        return bundle2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C2089rQ)) {
            return false;
        }
        C2089rQ c2089rQ = (C2089rQ) obj;
        String str = this.d;
        String str2 = c2089rQ.d;
        if (str == null && str2 == null) {
            return Objects.equals(Objects.toString(this.f2444a), Objects.toString(c2089rQ.f2444a)) && Objects.equals(this.c, c2089rQ.c) && Boolean.valueOf(this.e).equals(Boolean.valueOf(c2089rQ.e)) && Boolean.valueOf(this.f).equals(Boolean.valueOf(c2089rQ.f));
        }
        return Objects.equals(str, str2);
    }

    public final int hashCode() {
        String str = this.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(this.f2444a, this.c, Boolean.valueOf(this.e), Boolean.valueOf(this.f));
    }
}
