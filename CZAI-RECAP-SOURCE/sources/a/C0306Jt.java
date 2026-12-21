package a;

import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.mkv.MatroskaExtractor;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.mp4.Mp4Extractor;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.ts.TsExtractor;

/* JADX INFO: renamed from: a.Jt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0306Jt implements ExtractorsFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f629a;
    public final /* synthetic */ SubtitleParser.Factory b;

    public /* synthetic */ C0306Jt(SubtitleParser.Factory factory, int i) {
        this.f629a = i;
        this.b = factory;
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        switch (this.f629a) {
            case 0:
                return FragmentedMp4Extractor.lambda$newFactory$0(this.b);
            case 1:
                return MatroskaExtractor.lambda$newFactory$0(this.b);
            case 2:
                return Mp4Extractor.lambda$newFactory$0(this.b);
            default:
                return TsExtractor.lambda$newFactory$0(this.b);
        }
    }
}
