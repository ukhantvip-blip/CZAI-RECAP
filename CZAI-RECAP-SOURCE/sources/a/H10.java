package a;

import androidx.media3.common.SimpleBasePlayer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H10 implements H50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f486a;
    public final /* synthetic */ SimpleBasePlayer.State b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ H10(SimpleBasePlayer.State state, boolean z, int i) {
        this.f486a = i;
        this.b = state;
        this.c = z;
    }

    @Override // a.H50
    public final Object get() {
        switch (this.f486a) {
            case 0:
                return SimpleBasePlayer.lambda$setPlayWhenReady$1(this.b, this.c);
            case 1:
                return SimpleBasePlayer.lambda$setShuffleModeEnabled$9(this.b, this.c);
            case 2:
                return SimpleBasePlayer.lambda$setDeviceMuted$28(this.b, this.c);
            default:
                return SimpleBasePlayer.lambda$setDeviceMuted$29(this.b, this.c);
        }
    }
}
