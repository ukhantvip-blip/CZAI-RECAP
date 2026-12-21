package com.recapai.app.data.media;

import com.recapai.app.domain.model.DurationSource;
import com.recapai.app.domain.model.ResolvedDuration;

/* JADX INFO: loaded from: classes.dex */
public final class VideoMetadataReaderKt {
    public static final String VIDEO_DURATION_UNKNOWN_MESSAGE = "ဒီ video ရဲ့ အရှည်ကို ဖတ်လို့ မရပါ — CapCut/Gallery နဲ့ တစ်ခါ export လုပ်ပြီး ပြန်ထည့်ပါ";

    public static final ResolvedDuration resolveDurationMs(long j, Long l, Long l2, Long l3, Long l4) {
        if (j > 0) {
            return new ResolvedDuration(j, DurationSource.RETRIEVER);
        }
        long jMax = Math.max(l != null ? l.longValue() : 0L, l3 != null ? l3.longValue() : 0L);
        if (jMax > 0) {
            return new ResolvedDuration(jMax, DurationSource.TRACK);
        }
        if (l2 == null || l2.longValue() <= 0) {
            return (l4 == null || l4.longValue() <= 0) ? new ResolvedDuration(0L, DurationSource.NONE) : new ResolvedDuration(l4.longValue(), DurationSource.PTS);
        }
        return new ResolvedDuration(l2.longValue(), DurationSource.PTS);
    }

    public static /* synthetic */ ResolvedDuration resolveDurationMs$default(long j, Long l, Long l2, Long l3, Long l4, int i, Object obj) {
        if ((i & 16) != 0) {
            l4 = null;
        }
        return resolveDurationMs(j, l, l2, l3, l4);
    }

    public static final int resolveRotation(int i, int i2) {
        return i != 0 ? i : i2;
    }
}
