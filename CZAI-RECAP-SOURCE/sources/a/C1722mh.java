package a;

/* JADX INFO: renamed from: a.mh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1722mh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2196a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1722mh(Object obj, int i) {
        this.f2196a = i;
        this.b = obj;
    }

    public final void a() {
        switch (this.f2196a) {
            case 0:
                ((C1800nh) this.b).z--;
                break;
            default:
                ((M30) this.b).j--;
                break;
        }
    }

    public final void b() {
        switch (this.f2196a) {
            case 0:
                ((C1800nh) this.b).z++;
                break;
            default:
                ((M30) this.b).j++;
                break;
        }
    }
}
