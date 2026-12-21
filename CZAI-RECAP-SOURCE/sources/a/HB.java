package a;

import androidx.media3.exoplayer.DefaultLoadControl;

/* JADX INFO: loaded from: classes.dex */
public abstract class HB {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f497a = DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS;
    public static final float b = 1500;
    public static final float c = 50;

    public static final boolean a(InterfaceC2075rC interfaceC2075rC, int i) {
        return i <= interfaceC2075rC.i() && interfaceC2075rC.c() <= i;
    }
}
