package a;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class Q5 implements InterfaceC2204sw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f967a;

    public Q5(Bitmap bitmap) {
        this.f967a = bitmap;
    }

    public final int a() {
        Bitmap.Config config = this.f967a.getConfig();
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565) {
            return 2;
        }
        if (config != Bitmap.Config.ARGB_4444) {
            if (config == Bitmap.Config.RGBA_F16) {
                return 3;
            }
            if (config == Bitmap.Config.HARDWARE) {
                return 4;
            }
        }
        return 0;
    }
}
