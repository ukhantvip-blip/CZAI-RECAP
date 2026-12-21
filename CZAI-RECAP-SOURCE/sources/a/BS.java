package a;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public abstract class BS {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new AS(runnable, 0));
    }
}
