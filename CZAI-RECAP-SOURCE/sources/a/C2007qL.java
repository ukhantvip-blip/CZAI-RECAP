package a;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.recapai.app.R;
import java.util.ArrayList;

/* JADX INFO: renamed from: a.qL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2007qL {
    public final boolean A;
    public final Notification B;
    public boolean C;
    public final ArrayList D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2389a;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public IconCompat h;
    public int i;
    public boolean k;
    public FL l;
    public CharSequence m;
    public int n;
    public int o;
    public boolean p;
    public String q;
    public boolean r;
    public boolean s;
    public String t;
    public Bundle u;
    public final String x;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public boolean j = true;
    public int v = 0;
    public int w = 0;
    public int y = 0;
    public int z = 0;

    public C2007qL(Context context, String str) {
        Notification notification = new Notification();
        this.B = notification;
        this.f2389a = context;
        this.x = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.i = 0;
        this.D = new ArrayList();
        this.A = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final Notification a() {
        Bundle bundle;
        RemoteViews remoteViewsMakeHeadsUpContentView;
        RemoteViews remoteViewsMakeBigContentView;
        OL ol = new OL(this);
        C2007qL c2007qL = ol.c;
        FL fl = c2007qL.l;
        if (fl != null) {
            fl.apply(ol);
        }
        RemoteViews remoteViewsMakeContentView = fl != null ? fl.makeContentView(ol) : null;
        Notification notificationBuild = ol.b.build();
        if (remoteViewsMakeContentView != null) {
            notificationBuild.contentView = remoteViewsMakeContentView;
        }
        if (fl != null && (remoteViewsMakeBigContentView = fl.makeBigContentView(ol)) != null) {
            notificationBuild.bigContentView = remoteViewsMakeBigContentView;
        }
        if (fl != null && (remoteViewsMakeHeadsUpContentView = c2007qL.l.makeHeadsUpContentView(ol)) != null) {
            notificationBuild.headsUpContentView = remoteViewsMakeHeadsUpContentView;
        }
        if (fl != null && (bundle = notificationBuild.extras) != null) {
            fl.addCompatExtras(bundle);
        }
        return notificationBuild;
    }

    public final void c(int i, boolean z) {
        Notification notification = this.B;
        if (z) {
            notification.flags = i | notification.flags;
        } else {
            notification.flags = (~i) & notification.flags;
        }
    }

    public final void d(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f2389a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
                }
            }
            PorterDuff.Mode mode = IconCompat.k;
            bitmap.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.b = bitmap;
            iconCompat = iconCompat2;
        }
        this.h = iconCompat;
    }

    public final void e(int i, int i2, boolean z) {
        this.n = i;
        this.o = i2;
        this.p = z;
    }

    public final void f(FL fl) {
        if (this.l != fl) {
            this.l = fl;
            if (fl != null) {
                fl.setBuilder(this);
            }
        }
    }
}
