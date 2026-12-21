package a;

import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: a.us, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2356us extends PA implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2635a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2356us(int i, Collection collection) {
        super(1);
        this.b = i;
        this.c = collection;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f2635a) {
            case 0:
                int i = this.b + 1;
                ((AbstractC2401vQ[]) this.c)[i] = (AbstractC2401vQ) obj;
                return C2258tb0.f2566a;
            default:
                return Boolean.valueOf(((List) obj).addAll(this.b, (Collection) this.c));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2356us(AbstractC2401vQ[] abstractC2401vQArr, int i) {
        super(1);
        this.c = abstractC2401vQArr;
        this.b = i;
    }
}
