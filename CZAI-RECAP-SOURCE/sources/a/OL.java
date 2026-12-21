package a;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.recapai.app.R;
import java.util.ArrayList;
import java.util.Iterator;
import org.bouncycastle.i18n.MessageBundle;

/* JADX INFO: loaded from: classes.dex */
public final class OL implements InterfaceC1307hL {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f869a;
    public final Notification.Builder b;
    public final C2007qL c;
    public final Bundle d;

    public OL(C2007qL c2007qL) {
        int i;
        Bundle[] bundleArr;
        ArrayList arrayList;
        C1461jL c1461jLC;
        new ArrayList();
        this.d = new Bundle();
        this.c = c2007qL;
        Context context = c2007qL.f2389a;
        this.f869a = context;
        String str = c2007qL.x;
        Notification.Builder builderA = KL.a(context, str);
        this.b = builderA;
        Notification notification = c2007qL.B;
        int i2 = 2;
        int i3 = 0;
        builderA.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(c2007qL.e).setContentText(c2007qL.f).setContentInfo(null).setContentIntent(c2007qL.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(c2007qL.n, c2007qL.o, c2007qL.p);
        IconCompat iconCompat = c2007qL.h;
        IL.b(builderA, iconCompat == null ? null : AbstractC1581kw.f(iconCompat, context));
        builderA.setSubText(c2007qL.m).setUsesChronometer(c2007qL.k).setPriority(c2007qL.i);
        FL fl = c2007qL.l;
        if (fl instanceof C2396vL) {
            C2396vL c2396vL = (C2396vL) fl;
            PendingIntent pendingIntent = c2396vL.d;
            C1461jL c1461jLC2 = pendingIntent == null ? c2396vL.c(R.drawable.ic_call_decline, R.string.call_notification_hang_up_action, c2396vL.h, R.color.call_notification_decline_color, c2396vL.e) : c2396vL.c(R.drawable.ic_call_decline, R.string.call_notification_decline_action, c2396vL.h, R.color.call_notification_decline_color, pendingIntent);
            PendingIntent pendingIntent2 = c2396vL.c;
            if (pendingIntent2 == null) {
                c1461jLC = null;
            } else {
                boolean z = c2396vL.f;
                c1461jLC = c2396vL.c(z ? R.drawable.ic_call_answer_video : R.drawable.ic_call_answer, z ? R.string.call_notification_answer_video_action : R.string.call_notification_answer_action, c2396vL.g, R.color.call_notification_answer_color, pendingIntent2);
            }
            ArrayList arrayList2 = new ArrayList(3);
            arrayList2.add(c1461jLC2);
            ArrayList<C1461jL> arrayList3 = c2396vL.mBuilder.b;
            if (arrayList3 != null) {
                for (C1461jL c1461jL : arrayList3) {
                    if (c1461jL.g) {
                        arrayList2.add(c1461jL);
                    } else if (!c1461jL.f2006a.getBoolean("key_action_priority") && i2 > 1) {
                        arrayList2.add(c1461jL);
                        i2--;
                    }
                    if (c1461jLC != null && i2 == 1) {
                        arrayList2.add(c1461jLC);
                        i2--;
                    }
                }
            }
            if (c1461jLC != null && i2 >= 1) {
                arrayList2.add(c1461jLC);
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                a((C1461jL) it.next());
            }
        } else {
            Iterator it2 = c2007qL.b.iterator();
            while (it2.hasNext()) {
                a((C1461jL) it2.next());
            }
        }
        Bundle bundle = c2007qL.u;
        if (bundle != null) {
            this.d.putAll(bundle);
        }
        int i4 = Build.VERSION.SDK_INT;
        this.b.setShowWhen(c2007qL.j);
        GL.i(this.b, false);
        GL.g(this.b, c2007qL.q);
        GL.j(this.b, null);
        GL.h(this.b, false);
        HL.b(this.b, c2007qL.t);
        HL.c(this.b, c2007qL.v);
        HL.f(this.b, c2007qL.w);
        HL.d(this.b, null);
        HL.e(this.b, notification.sound, notification.audioAttributes);
        ArrayList arrayList4 = c2007qL.D;
        ArrayList<C2089rQ> arrayList5 = c2007qL.c;
        if (i4 < 28) {
            if (arrayList5 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList5.size());
                for (C2089rQ c2089rQ : arrayList5) {
                    String str2 = c2089rQ.c;
                    if (str2 == null) {
                        CharSequence charSequence = c2089rQ.f2444a;
                        str2 = charSequence != null ? "name:" + ((Object) charSequence) : "";
                    }
                    arrayList.add(str2);
                }
            }
            if (arrayList != null) {
                if (arrayList4 == null) {
                    arrayList4 = arrayList;
                } else {
                    C0983d9 c0983d9 = new C0983d9(arrayList4.size() + arrayList.size());
                    c0983d9.addAll(arrayList);
                    c0983d9.addAll(arrayList4);
                    arrayList4 = new ArrayList(c0983d9);
                }
            }
        }
        if (arrayList4 != null && !arrayList4.isEmpty()) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                HL.a(this.b, (String) it3.next());
            }
        }
        ArrayList arrayList6 = c2007qL.d;
        if (arrayList6.size() > 0) {
            if (c2007qL.u == null) {
                c2007qL.u = new Bundle();
            }
            Bundle bundle2 = c2007qL.u.getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            int i5 = 0;
            while (i5 < arrayList6.size()) {
                String string = Integer.toString(i5);
                C1461jL c1461jL2 = (C1461jL) arrayList6.get(i5);
                Bundle bundle5 = new Bundle();
                IconCompat iconCompatA = c1461jL2.a();
                bundle5.putInt("icon", iconCompatA != null ? iconCompatA.d() : i3);
                bundle5.putCharSequence(MessageBundle.TITLE_ENTRY, c1461jL2.i);
                bundle5.putParcelable("actionIntent", c1461jL2.j);
                Bundle bundle6 = c1461jL2.f2006a;
                Bundle bundle7 = bundle6 != null ? new Bundle(bundle6) : new Bundle();
                ArrayList arrayList7 = arrayList6;
                bundle7.putBoolean("android.support.allowGeneratedReplies", c1461jL2.d);
                bundle5.putBundle("extras", bundle7);
                AbstractC1239gV[] abstractC1239gVArr = c1461jL2.c;
                if (abstractC1239gVArr == null) {
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[abstractC1239gVArr.length];
                    if (abstractC1239gVArr.length > 0) {
                        AbstractC1239gV abstractC1239gV = abstractC1239gVArr[0];
                        new Bundle();
                        throw null;
                    }
                }
                bundle5.putParcelableArray("remoteInputs", bundleArr);
                bundle5.putBoolean("showsUserInterface", c1461jL2.e);
                bundle5.putInt("semanticAction", c1461jL2.f);
                bundle4.putBundle(string, bundle5);
                i5++;
                arrayList6 = arrayList7;
                i3 = 0;
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            if (c2007qL.u == null) {
                c2007qL.u = new Bundle();
            }
            c2007qL.u.putBundle("android.car.EXTENSIONS", bundle2);
            this.d.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i6 = Build.VERSION.SDK_INT;
        this.b.setExtras(c2007qL.u);
        JL.e(this.b, null);
        KL.b(this.b, c2007qL.y);
        KL.e(this.b, null);
        KL.f(this.b, null);
        KL.g(this.b, 0L);
        KL.d(this.b, 0);
        if (c2007qL.s) {
            KL.c(this.b, c2007qL.r);
        }
        if (!TextUtils.isEmpty(str)) {
            this.b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (i6 >= 28) {
            for (C2089rQ c2089rQ2 : arrayList5) {
                Notification.Builder builder = this.b;
                c2089rQ2.getClass();
                LL.a(builder, AbstractC2012qQ.b(c2089rQ2));
            }
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 29) {
            ML.a(this.b, c2007qL.A);
            ML.b(this.b, null);
        }
        if (i7 >= 31 && (i = c2007qL.z) != 0) {
            NL.b(this.b, i);
        }
        if (c2007qL.C) {
            this.c.getClass();
            this.b.setVibrate(null);
            this.b.setSound(null);
            int i8 = notification.defaults & (-4);
            notification.defaults = i8;
            this.b.setDefaults(i8);
            if (TextUtils.isEmpty(this.c.q)) {
                GL.g(this.b, "silent");
            }
            KL.d(this.b, 1);
        }
    }

    public final void a(C1461jL c1461jL) {
        IconCompat iconCompatA = c1461jL.a();
        RemoteInput[] remoteInputArr = null;
        Notification.Action.Builder builderA = IL.a(iconCompatA != null ? AbstractC1581kw.f(iconCompatA, null) : null, c1461jL.i, c1461jL.j);
        AbstractC1239gV[] abstractC1239gVArr = c1461jL.c;
        if (abstractC1239gVArr != null) {
            if (abstractC1239gVArr != null) {
                RemoteInput[] remoteInputArr2 = new RemoteInput[abstractC1239gVArr.length];
                if (abstractC1239gVArr.length > 0) {
                    AbstractC1239gV abstractC1239gV = abstractC1239gVArr[0];
                    throw null;
                }
                remoteInputArr = remoteInputArr2;
            }
            for (RemoteInput remoteInput : remoteInputArr) {
                GL.c(builderA, remoteInput);
            }
        }
        Bundle bundle = c1461jL.f2006a;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        boolean z = c1461jL.d;
        bundle2.putBoolean("android.support.allowGeneratedReplies", z);
        int i = Build.VERSION.SDK_INT;
        JL.a(builderA, z);
        int i2 = c1461jL.f;
        bundle2.putInt("android.support.action.semanticAction", i2);
        if (i >= 28) {
            LL.b(builderA, i2);
        }
        if (i >= 29) {
            ML.c(builderA, c1461jL.g);
        }
        if (i >= 31) {
            NL.a(builderA, c1461jL.k);
        }
        bundle2.putBoolean("android.support.action.showsUserInterface", c1461jL.e);
        GL.b(builderA, bundle2);
        GL.a(this.b, GL.d(builderA));
    }
}
