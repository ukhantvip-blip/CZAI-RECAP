package a;

import androidx.media3.common.Metadata;
import androidx.media3.exoplayer.DefaultRendererCapabilitiesList;
import androidx.media3.exoplayer.metadata.MetadataOutput;
import androidx.media3.exoplayer.offline.DownloadHelper;

/* JADX INFO: renamed from: a.El, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0168El implements MetadataOutput {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f361a;

    public /* synthetic */ C0168El(int i) {
        this.f361a = i;
    }

    @Override // androidx.media3.exoplayer.metadata.MetadataOutput
    public final void onMetadata(Metadata metadata) {
        switch (this.f361a) {
            case 0:
                DefaultRendererCapabilitiesList.Factory.lambda$createRendererCapabilitiesList$1(metadata);
                break;
            default:
                DownloadHelper.lambda$getRendererCapabilities$1(metadata);
                break;
        }
    }
}
