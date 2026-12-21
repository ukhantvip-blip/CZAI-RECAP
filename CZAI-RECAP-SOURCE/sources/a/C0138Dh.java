package a;

import android.os.Handler;
import android.os.Message;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.offline.DownloadManager;
import androidx.media3.exoplayer.source.ConcatenatingMediaSource;
import androidx.media3.exoplayer.source.ConcatenatingMediaSource2;
import androidx.media3.ui.PlayerNotificationManager;

/* JADX INFO: renamed from: a.Dh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0138Dh implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f311a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0138Dh(Object obj, int i) {
        this.f311a = i;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f311a) {
            case 0:
                return ((ConcatenatingMediaSource) this.b).handleMessage(message);
            case 1:
                return ((ConcatenatingMediaSource2) this.b).handleMessage(message);
            case 2:
                return ((DownloadManager) this.b).handleMainMessage(message);
            case 3:
                return ((ListenerSet) this.b).handleMessage(message);
            default:
                return ((PlayerNotificationManager) this.b).handleMessage(message);
        }
    }
}
