package a;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class UL {
    public static String d;
    public static TL g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1221a;
    public final NotificationManager b;
    public static final Object c = new Object();
    public static HashSet e = new HashSet();
    public static final Object f = new Object();

    public UL(Context context) {
        this.f1221a = context;
        this.b = (NotificationManager) context.getSystemService("notification");
    }
}
