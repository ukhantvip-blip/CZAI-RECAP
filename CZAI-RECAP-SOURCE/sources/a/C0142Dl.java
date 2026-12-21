package a;

import androidx.media3.common.text.CueGroup;
import androidx.media3.exoplayer.DefaultRendererCapabilitiesList;
import androidx.media3.exoplayer.offline.DownloadHelper;
import androidx.media3.exoplayer.text.TextOutput;

/* JADX INFO: renamed from: a.Dl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0142Dl implements TextOutput {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f315a;

    public /* synthetic */ C0142Dl(int i) {
        this.f315a = i;
    }

    @Override // androidx.media3.exoplayer.text.TextOutput
    public final void onCues(CueGroup cueGroup) {
        switch (this.f315a) {
            case 0:
                DefaultRendererCapabilitiesList.Factory.lambda$createRendererCapabilitiesList$0(cueGroup);
                break;
            default:
                DownloadHelper.lambda$getRendererCapabilities$0(cueGroup);
                break;
        }
    }
}
