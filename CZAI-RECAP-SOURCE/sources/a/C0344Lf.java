package a;

import com.recapai.app.data.combine.CombineClipsWorkRunner;

/* JADX INFO: renamed from: a.Lf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0344Lf implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f725a;
    public final /* synthetic */ CombineClipsWorkRunner b;

    public /* synthetic */ C0344Lf(CombineClipsWorkRunner combineClipsWorkRunner, int i) {
        this.f725a = i;
        this.b = combineClipsWorkRunner;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f725a) {
            case 0:
                return CombineClipsWorkRunner.prefs_delegate$lambda$0(this.b);
            default:
                return Boolean.valueOf(CombineClipsWorkRunner.execute$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(this.b));
        }
    }
}
