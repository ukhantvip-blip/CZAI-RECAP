package androidx.media3.extractor.mp4;

import a.C0283Iw;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.SniffFailure;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class UnsupportedBrandsSniffFailure implements SniffFailure {
    public final C0283Iw compatibleBrands;
    public final int majorBrand;

    public UnsupportedBrandsSniffFailure(int i, int[] iArr) {
        C0283Iw c0283Iw;
        this.majorBrand = i;
        if (iArr != null) {
            C0283Iw c0283Iw2 = C0283Iw.c;
            c0283Iw = iArr.length == 0 ? C0283Iw.c : new C0283Iw(Arrays.copyOf(iArr, iArr.length));
        } else {
            c0283Iw = C0283Iw.c;
        }
        this.compatibleBrands = c0283Iw;
    }
}
