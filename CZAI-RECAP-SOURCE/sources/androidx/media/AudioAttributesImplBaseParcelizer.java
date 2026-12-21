package androidx.media;

import a.Gc0;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(Gc0 gc0) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f2949a = gc0.f(audioAttributesImplBase.f2949a, 1);
        audioAttributesImplBase.b = gc0.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = gc0.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = gc0.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, Gc0 gc0) {
        gc0.getClass();
        gc0.j(audioAttributesImplBase.f2949a, 1);
        gc0.j(audioAttributesImplBase.b, 2);
        gc0.j(audioAttributesImplBase.c, 3);
        gc0.j(audioAttributesImplBase.d, 4);
    }
}
