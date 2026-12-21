package androidx.media3.common;

import a.AbstractC0386Mw;
import a.C2746zs;
import a.WU;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface AdViewProvider {
    default List<AdOverlayInfo> getAdOverlayInfos() {
        C2746zs c2746zs = AbstractC0386Mw.b;
        return WU.e;
    }

    ViewGroup getAdViewGroup();
}
