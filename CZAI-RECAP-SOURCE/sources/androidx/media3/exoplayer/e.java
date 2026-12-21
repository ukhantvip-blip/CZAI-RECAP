package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements ListenerSet.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2983a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ e(boolean z, int i) {
        this.f2983a = i;
        this.b = z;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2983a) {
            case 0:
                ((Player.Listener) obj).onSkipSilenceEnabledChanged(this.b);
                break;
            case 1:
                ((Player.Listener) obj).onShuffleModeEnabledChanged(this.b);
                break;
            default:
                ((Player.Listener) obj).onSkipSilenceEnabledChanged(this.b);
                break;
        }
    }
}
