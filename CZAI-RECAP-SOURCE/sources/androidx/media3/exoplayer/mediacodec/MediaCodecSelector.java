package androidx.media3.exoplayer.mediacodec;

import a.C2469wG;
import androidx.media3.common.util.UnstableApi;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface MediaCodecSelector {
    public static final MediaCodecSelector DEFAULT = new C2469wG();

    List<MediaCodecInfo> getDecoderInfos(String str, boolean z, boolean z2);
}
