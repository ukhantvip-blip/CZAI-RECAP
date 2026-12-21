package a;

import java.util.Map;

/* JADX INFO: renamed from: a.xD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2544xD extends PA implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2775a;
    public final /* synthetic */ VX b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2544xD(VX vx, int i) {
        super(1);
        this.f2775a = i;
        this.b = vx;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f2775a) {
            case 0:
                VX vx = this.b;
                return Boolean.valueOf(vx != null ? vx.b(obj) : true);
            default:
                return new C2622yD(this.b, (Map) obj);
        }
    }
}
