package a;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: renamed from: a.jL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1461jL {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f2006a;
    public IconCompat b;
    public final AbstractC1239gV[] c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final boolean g;
    public final int h;
    public final CharSequence i;
    public final PendingIntent j;
    public final boolean k;

    public C1461jL(int i, String str, PendingIntent pendingIntent) {
        this(i != 0 ? IconCompat.c(null, "", i) : null, str, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
    }

    public final IconCompat a() {
        int i;
        if (this.b == null && (i = this.h) != 0) {
            this.b = IconCompat.c(null, "", i);
        }
        return this.b;
    }

    public C1461jL(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, AbstractC1239gV[] abstractC1239gVArr, AbstractC1239gV[] abstractC1239gVArr2, boolean z, int i, boolean z2, boolean z3, boolean z4) {
        this.e = true;
        this.b = iconCompat;
        if (iconCompat != null) {
            int i2 = iconCompat.f2946a;
            if ((i2 == -1 ? AbstractC1581kw.c(iconCompat.b) : i2) == 2) {
                this.h = iconCompat.d();
            }
        }
        this.i = C2007qL.b(charSequence);
        this.j = pendingIntent;
        this.f2006a = bundle == null ? new Bundle() : bundle;
        this.c = abstractC1239gVArr;
        this.d = z;
        this.f = i;
        this.e = z2;
        this.g = z3;
        this.k = z4;
    }
}
