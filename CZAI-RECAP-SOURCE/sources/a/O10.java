package a;

import androidx.media3.common.SimpleBasePlayer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O10 implements H50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f849a;
    public final /* synthetic */ SimpleBasePlayer.State b;

    public /* synthetic */ O10(SimpleBasePlayer.State state, int i) {
        this.f849a = i;
        this.b = state;
    }

    @Override // a.H50
    public final Object get() {
        switch (this.f849a) {
            case 0:
                return SimpleBasePlayer.lambda$setVideoSurface$17(this.b);
            case 1:
                return SimpleBasePlayer.lambda$increaseDeviceVolume$25(this.b);
            case 2:
                return SimpleBasePlayer.lambda$decreaseDeviceVolume$26(this.b);
            case 3:
                return SimpleBasePlayer.lambda$release$13(this.b);
            case 4:
                return SimpleBasePlayer.lambda$clearVideoOutput$21(this.b);
            case 5:
                return SimpleBasePlayer.lambda$increaseDeviceVolume$24(this.b);
            case 6:
                return SimpleBasePlayer.lambda$stop$12(this.b);
            case 7:
                return SimpleBasePlayer.lambda$prepare$7(this.b);
            default:
                return SimpleBasePlayer.lambda$decreaseDeviceVolume$27(this.b);
        }
    }
}
