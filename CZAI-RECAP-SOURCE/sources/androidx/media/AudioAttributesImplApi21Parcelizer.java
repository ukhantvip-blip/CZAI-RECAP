package androidx.media;

import a.Gc0;
import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(Gc0 gc0) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f2948a = (AudioAttributes) gc0.g(audioAttributesImplApi21.f2948a, 1);
        audioAttributesImplApi21.b = gc0.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, Gc0 gc0) {
        gc0.getClass();
        gc0.k(audioAttributesImplApi21.f2948a, 1);
        gc0.j(audioAttributesImplApi21.b, 2);
    }
}
