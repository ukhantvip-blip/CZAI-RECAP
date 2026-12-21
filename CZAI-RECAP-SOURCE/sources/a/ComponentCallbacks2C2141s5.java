package a;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: a.s5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C2141s5 implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Configuration f2479a;
    public final /* synthetic */ C0101Bw b;

    public ComponentCallbacks2C2141s5(Configuration configuration, C0101Bw c0101Bw) {
        this.f2479a = configuration;
        this.b = c0101Bw;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.f2479a;
        int iUpdateFrom = configuration2.updateFrom(configuration);
        Iterator it = this.b.f217a.entrySet().iterator();
        while (it.hasNext()) {
            C2750zw c2750zw = (C2750zw) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (c2750zw == null || Configuration.needNewResources(iUpdateFrom, c2750zw.b)) {
                it.remove();
            }
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.b.f217a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        this.b.f217a.clear();
    }
}
