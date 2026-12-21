package androidx.media3.common.text;

import a.AbstractC0386Mw;
import a.C0309Jw;
import a.C1124f2;
import a.C2746zs;
import a.WU;
import android.os.Bundle;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CueGroup {

    @UnstableApi
    public static final CueGroup EMPTY_TIME_ZERO;
    private static final String FIELD_CUES;
    private static final String FIELD_PRESENTATION_TIME_US;
    public final AbstractC0386Mw cues;

    @UnstableApi
    public final long presentationTimeUs;

    static {
        C2746zs c2746zs = AbstractC0386Mw.b;
        EMPTY_TIME_ZERO = new CueGroup(WU.e, 0L);
        FIELD_CUES = Util.intToStringMaxRadix(0);
        FIELD_PRESENTATION_TIME_US = Util.intToStringMaxRadix(1);
    }

    @UnstableApi
    public CueGroup(List<Cue> list, long j) {
        this.cues = AbstractC0386Mw.p(list);
        this.presentationTimeUs = j;
    }

    private static AbstractC0386Mw filterOutBitmapCues(List<Cue> list) {
        C0309Jw c0309JwO = AbstractC0386Mw.o();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).bitmap == null) {
                c0309JwO.a(list.get(i));
            }
        }
        return c0309JwO.h();
    }

    @UnstableApi
    public static CueGroup fromBundle(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(FIELD_CUES);
        return new CueGroup(parcelableArrayList == null ? WU.e : BundleCollectionUtil.fromBundleList(new C1124f2(13), parcelableArrayList), bundle.getLong(FIELD_PRESENTATION_TIME_US));
    }

    @UnstableApi
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(FIELD_CUES, BundleCollectionUtil.toBundleArrayList(filterOutBitmapCues(this.cues), new C1124f2(14)));
        bundle.putLong(FIELD_PRESENTATION_TIME_US, this.presentationTimeUs);
        return bundle;
    }
}
