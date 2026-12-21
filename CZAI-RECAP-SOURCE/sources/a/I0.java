package a;

import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.amr.AmrExtractor;
import androidx.media3.extractor.flac.FlacExtractor;
import androidx.media3.extractor.flv.FlvExtractor;
import androidx.media3.extractor.mkv.MatroskaExtractor;
import androidx.media3.extractor.mp3.Mp3Extractor;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.mp4.Mp4Extractor;
import androidx.media3.extractor.ogg.OggExtractor;
import androidx.media3.extractor.ts.Ac3Extractor;
import androidx.media3.extractor.ts.Ac4Extractor;
import androidx.media3.extractor.ts.AdtsExtractor;
import androidx.media3.extractor.ts.PsExtractor;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.extractor.wav.WavExtractor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I0 implements ExtractorsFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f534a;

    public /* synthetic */ I0(int i) {
        this.f534a = i;
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        switch (this.f534a) {
            case 0:
                return Ac3Extractor.lambda$static$0();
            case 1:
                return Ac4Extractor.lambda$static$0();
            case 2:
                return AdtsExtractor.lambda$static$0();
            case 3:
                return AmrExtractor.lambda$static$0();
            case 4:
                return ExtractorsFactory.lambda$static$0();
            case 5:
                return FlacExtractor.lambda$static$0();
            case 6:
                return FlvExtractor.lambda$static$0();
            case 7:
                return FragmentedMp4Extractor.lambda$static$1();
            case 8:
                return MatroskaExtractor.lambda$static$1();
            case 9:
                return Mp3Extractor.lambda$static$0();
            case 10:
                return Mp4Extractor.lambda$static$1();
            case 11:
                return OggExtractor.lambda$static$0();
            case 12:
                return PsExtractor.lambda$static$0();
            case 13:
                return TsExtractor.lambda$static$1();
            default:
                return WavExtractor.lambda$static$0();
        }
    }
}
