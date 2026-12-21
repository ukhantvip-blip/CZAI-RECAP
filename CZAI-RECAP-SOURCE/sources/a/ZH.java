package a;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public final class ZH {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ZH f1493a = new ZH();

    public final boolean a(MotionEvent motionEvent, int i) {
        float rawX = motionEvent.getRawX(i);
        if (!Float.isInfinite(rawX) && !Float.isNaN(rawX)) {
            float rawY = motionEvent.getRawY(i);
            if (!Float.isInfinite(rawY) && !Float.isNaN(rawY)) {
                return true;
            }
        }
        return false;
    }
}
