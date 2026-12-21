package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements ListenerSet.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2986a;
    public final /* synthetic */ int b;

    public /* synthetic */ h(int i, int i2) {
        this.f2986a = i2;
        this.b = i;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2986a) {
            case 0:
                ((Player.Listener) obj).onAudioSessionIdChanged(this.b);
                break;
            default:
                ((Player.Listener) obj).onRepeatModeChanged(this.b);
                break;
        }
    }
}
