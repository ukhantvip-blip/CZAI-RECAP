package androidx.media3.exoplayer.text;

import a.AbstractC0386Mw;
import androidx.media3.extractor.text.CuesWithTiming;

/* JADX INFO: loaded from: classes.dex */
interface CuesResolver {
    boolean addCues(CuesWithTiming cuesWithTiming, long j);

    void clear();

    void discardCuesBeforeTimeUs(long j);

    AbstractC0386Mw getCuesAtTimeUs(long j);

    long getNextCueChangeTimeUs(long j);

    long getPreviousCueChangeTimeUs(long j);
}
