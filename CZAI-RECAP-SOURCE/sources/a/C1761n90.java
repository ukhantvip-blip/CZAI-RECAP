package a;

import com.recapai.app.data.ThumbnailRepository;
import com.recapai.app.data.TranscriptionProgressState;
import com.recapai.app.data.TranscriptionRefillKt;
import com.recapai.app.data.TranscriptionRepository;
import com.recapai.app.data.media.LongTimedItem;
import com.recapai.app.data.media.LongVideoPart;
import com.recapai.app.data.media.TranscriptStitcherKt;
import com.recapai.app.data.remote.GroqSegment;
import com.recapai.app.data.remote.GroqWord;

/* JADX INFO: renamed from: a.n90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1761n90 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2221a;

    public /* synthetic */ C1761n90(int i) {
        this.f2221a = i;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f2221a) {
            case 0:
                return ThumbnailRepository.geminiRotation$lambda$2((String) obj);
            case 1:
                return TranscriptStitcherKt.stitchGroqParts$lambda$1((GroqWord) obj);
            case 2:
                return TranscriptStitcherKt.stitchGroqParts$lambda$2((GroqWord) obj);
            case 3:
                return TranscriptStitcherKt.stitchGroqParts$lambda$5((GroqWord) obj);
            case 4:
                return TranscriptStitcherKt.stitchGroqParts$lambda$6((GroqWord) obj);
            case 5:
                return TranscriptStitcherKt.stitchGroqParts$lambda$7((GroqSegment) obj);
            case 6:
                return TranscriptStitcherKt.stitchGroqParts$lambda$8((GroqSegment) obj);
            case 7:
                return TranscriptStitcherKt.stitchGroqParts$lambda$10((GroqWord) obj);
            case 8:
                return TranscriptionRefillKt.findWordGaps$lambda$0((GroqWord) obj);
            case 9:
                return TranscriptionRefillKt.mergeRefillWords$lambda$9((GroqWord) obj);
            case 10:
                return TranscriptionRefillKt.mergeRefillWords$lambda$10((GroqWord) obj);
            case 11:
                return TranscriptionRefillKt.findWordGaps$lambda$1((GroqWord) obj);
            case 12:
                return TranscriptionRefillKt.splitNoPromptLines$lambda$5((GroqWord) obj);
            case 13:
                return TranscriptionRefillKt.splitNoPromptLines$lambda$6((GroqWord) obj);
            case 14:
                return TranscriptionRefillKt.mergeRefillSegments$lambda$11((GroqSegment) obj);
            case 15:
                return TranscriptionRefillKt.mergeRefillSegments$lambda$12((GroqSegment) obj);
            case 16:
                return TranscriptionRefillKt.filterRefillWords$lambda$3((GroqWord) obj);
            case 17:
                return TranscriptionRefillKt.filterRefillWords$lambda$4((GroqWord) obj);
            case 18:
                return TranscriptionRefillKt.formatCoverageLine$lambda$14(((Double) obj).doubleValue());
            case 19:
                return TranscriptionRefillKt.formatCoverageLine$lambda$15(((Double) obj).doubleValue());
            case 20:
                return TranscriptionRepository.tryTranscribeSplitFirst$lambda$32((TranscriptionProgressState) obj);
            case 21:
                return TranscriptionRepository.buildSegmentsGroq$lambda$81((GroqWord) obj);
            case 22:
                return TranscriptionRepository.buildSegmentsGroq$lambda$85((C1899p00) obj);
            case 23:
                return TranscriptionRepository.buildSegmentsGroq$lambda$86((C1899p00) obj);
            case 24:
                return TranscriptionRepository.logLongVideoPlan$lambda$23((LongVideoPart) obj);
            case 25:
                return TranscriptionRepository.assembleLongVideoParts$lambda$59((LongTimedItem) obj);
            case 26:
                return TranscriptionRepository.assembleLongVideoParts$lambda$60((LongTimedItem) obj);
            case 27:
                return TranscriptionRepository.assembleLongVideoParts$lambda$62((GroqSegment) obj);
            case 28:
                return TranscriptionRepository.assembleLongVideoParts$lambda$63((GroqSegment) obj);
            default:
                return TranscriptionRepository.assembleLongVideoParts$lambda$65((GroqWord) obj);
        }
    }
}
