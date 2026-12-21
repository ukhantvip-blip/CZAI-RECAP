package androidx.media3.common.util;

import a.EE;
import android.net.Uri;
import androidx.media3.common.MediaMetadata;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface BitmapLoader {
    EE decodeBitmap(byte[] bArr);

    EE loadBitmap(Uri uri);

    default EE loadBitmapFromMetadata(MediaMetadata mediaMetadata) {
        byte[] bArr = mediaMetadata.artworkData;
        if (bArr != null) {
            return decodeBitmap(bArr);
        }
        Uri uri = mediaMetadata.artworkUri;
        if (uri != null) {
            return loadBitmap(uri);
        }
        return null;
    }

    boolean supportsMimeType(String str);
}
