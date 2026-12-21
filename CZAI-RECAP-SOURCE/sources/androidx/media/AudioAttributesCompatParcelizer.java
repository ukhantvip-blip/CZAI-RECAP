package androidx.media;

import a.Gc0;
import a.Ic0;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(Gc0 gc0) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        Ic0 ic0H = audioAttributesCompat.f2947a;
        if (gc0.e(1)) {
            ic0H = gc0.h();
        }
        audioAttributesCompat.f2947a = (AudioAttributesImpl) ic0H;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, Gc0 gc0) {
        gc0.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f2947a;
        gc0.i(1);
        gc0.l(audioAttributesImpl);
    }
}
