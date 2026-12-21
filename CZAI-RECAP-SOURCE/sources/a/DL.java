package a;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class DL {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f295a;
    public final long b;
    public final C2089rQ c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public DL(CharSequence charSequence, long j, C2089rQ c2089rQ) {
        this.f295a = charSequence;
        this.b = j;
        this.c = c2089rQ;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            DL dl = (DL) arrayList.get(i);
            dl.getClass();
            Bundle bundle = new Bundle();
            CharSequence charSequence = dl.f295a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", dl.b);
            C2089rQ c2089rQ = dl.c;
            if (c2089rQ != null) {
                bundle.putCharSequence("sender", c2089rQ.f2444a);
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("sender_person", CL.a(AbstractC2012qQ.b(c2089rQ)));
                } else {
                    bundle.putBundle("person", c2089rQ.b());
                }
            }
            String str = dl.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = dl.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            Bundle bundle2 = dl.d;
            if (bundle2 != null) {
                bundle.putBundle("extras", bundle2);
            }
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public static ArrayList b(Parcelable[] parcelableArr) {
        C2089rQ c2089rQA;
        ArrayList arrayList = new ArrayList(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable instanceof Bundle) {
                Bundle bundle = (Bundle) parcelable;
                DL dl = null;
                try {
                    if (bundle.containsKey("text") && bundle.containsKey("time")) {
                        if (bundle.containsKey("person")) {
                            c2089rQA = C2089rQ.a(bundle.getBundle("person"));
                        } else if (bundle.containsKey("sender_person") && Build.VERSION.SDK_INT >= 28) {
                            c2089rQA = AbstractC2012qQ.a(S0.c(bundle.getParcelable("sender_person")));
                        } else if (bundle.containsKey("sender")) {
                            CharSequence charSequence = bundle.getCharSequence("sender");
                            C2089rQ c2089rQ = new C2089rQ();
                            c2089rQ.f2444a = charSequence;
                            c2089rQ.b = null;
                            c2089rQ.c = null;
                            c2089rQ.d = null;
                            c2089rQ.e = false;
                            c2089rQ.f = false;
                            c2089rQA = c2089rQ;
                        } else {
                            c2089rQA = null;
                        }
                        DL dl2 = new DL(bundle.getCharSequence("text"), bundle.getLong("time"), c2089rQA);
                        if (bundle.containsKey("type") && bundle.containsKey("uri")) {
                            String string = bundle.getString("type");
                            Uri uri = (Uri) bundle.getParcelable("uri");
                            dl2.e = string;
                            dl2.f = uri;
                        }
                        if (bundle.containsKey("extras")) {
                            dl2.d.putAll(bundle.getBundle("extras"));
                        }
                        dl = dl2;
                    }
                } catch (ClassCastException unused) {
                }
                if (dl != null) {
                    arrayList.add(dl);
                }
            }
        }
        return arrayList;
    }

    public final Notification.MessagingStyle.Message c() {
        Notification.MessagingStyle.Message messageA;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        CharSequence charSequence = this.f295a;
        C2089rQ c2089rQ = this.c;
        if (i >= 28) {
            messageA = CL.b(charSequence, j, c2089rQ != null ? AbstractC2012qQ.b(c2089rQ) : null);
        } else {
            messageA = BL.a(charSequence, j, c2089rQ != null ? c2089rQ.f2444a : null);
        }
        String str = this.e;
        if (str != null) {
            BL.b(messageA, str, this.f);
        }
        return messageA;
    }
}
