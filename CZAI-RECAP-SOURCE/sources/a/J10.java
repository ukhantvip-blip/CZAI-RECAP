package a;

import androidx.media3.common.SimpleBasePlayer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J10 implements H50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f587a;
    public final /* synthetic */ SimpleBasePlayer.State b;
    public final /* synthetic */ int c;

    public /* synthetic */ J10(SimpleBasePlayer.State state, int i, int i2) {
        this.f587a = i2;
        this.b = state;
        this.c = i;
    }

    @Override // a.H50
    public final Object get() {
        switch (this.f587a) {
            case 0:
                return SimpleBasePlayer.lambda$setDeviceVolume$22(this.b, this.c);
            case 1:
                return SimpleBasePlayer.lambda$setDeviceVolume$23(this.b, this.c);
            default:
                return SimpleBasePlayer.lambda$setRepeatMode$8(this.b, this.c);
        }
    }
}
