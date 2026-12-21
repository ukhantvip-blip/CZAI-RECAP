package a;

/* JADX INFO: loaded from: classes.dex */
public final class OS extends PA implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f874a;
    public final /* synthetic */ float b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OS(float f, int i) {
        super(0);
        this.f874a = i;
        this.b = f;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f874a) {
            case 0:
                break;
        }
        return Float.valueOf(this.b);
    }
}
