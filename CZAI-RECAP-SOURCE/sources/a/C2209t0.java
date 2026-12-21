package a;

import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: a.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2209t0 extends PA implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2529a;
    public final /* synthetic */ Collection b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2209t0(int i, Collection collection) {
        super(1);
        this.f2529a = i;
        this.b = collection;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f2529a) {
            case 0:
                return Boolean.valueOf(this.b.contains(obj));
            case 1:
                return Boolean.valueOf(this.b.contains(obj));
            default:
                return Boolean.valueOf(((List) obj).retainAll(this.b));
        }
    }
}
