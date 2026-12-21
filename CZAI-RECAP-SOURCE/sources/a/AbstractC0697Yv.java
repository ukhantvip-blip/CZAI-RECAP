package a;

import android.net.http.NetworkException;
import android.window.SurfaceSyncGroup;

/* JADX INFO: renamed from: a.Yv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0697Yv {
    public static /* bridge */ /* synthetic */ NetworkException b(Object obj) {
        return (NetworkException) obj;
    }

    public static /* synthetic */ SurfaceSyncGroup c() {
        return new SurfaceSyncGroup("exo-sync-b-334901521");
    }

    public static /* bridge */ /* synthetic */ boolean k(Object obj) {
        return obj instanceof NetworkException;
    }
}
