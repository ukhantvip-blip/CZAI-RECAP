package a;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: a.q70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1991q70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2376a;
    public static final long b;
    public static final int c;
    public static final int d;
    public static final long e;
    public static final H3 f;
    public static final C1835o70 g;
    public static final C1835o70 h;

    static {
        String property;
        int i = F60.f385a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f2376a = property;
        b = AbstractC0673Xx.Z("kotlinx.coroutines.scheduler.resolution.ns", SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US, 1L, Long.MAX_VALUE);
        int i2 = F60.f385a;
        if (i2 < 2) {
            i2 = 2;
        }
        c = AbstractC0673Xx.a0("kotlinx.coroutines.scheduler.core.pool.size", i2, 1, 0, 8);
        d = AbstractC0673Xx.a0("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        e = TimeUnit.SECONDS.toNanos(AbstractC0673Xx.Z("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f = H3.D;
        g = new C1835o70(0);
        h = new C1835o70(1);
    }
}
