package androidx.media;

import a.Gc0;
import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(Gc0 gc0) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f2948a = (AudioAttributes) gc0.g(audioAttributesImplApi26.f2948a, 1);
        audioAttributesImplApi26.b = gc0.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, Gc0 gc0) {
        gc0.getClass();
        gc0.k(audioAttributesImplApi26.f2948a, 1);
        gc0.j(audioAttributesImplApi26.b, 2);
    }
}
