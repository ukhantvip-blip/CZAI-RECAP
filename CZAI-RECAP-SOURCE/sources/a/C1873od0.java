package a;

import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: renamed from: a.od0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1873od0 extends PA implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2297a;
    public final /* synthetic */ C1951pd0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1873od0(C1951pd0 c1951pd0, int i) {
        super(0);
        this.f2297a = i;
        this.b = c1951pd0;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f2297a) {
            case 0:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                this.b.z.saveHierarchyState(sparseArray);
                return sparseArray;
            case 1:
                C1951pd0 c1951pd0 = this.b;
                c1951pd0.getReleaseBlock().invoke(c1951pd0.z);
                C1951pd0.f(c1951pd0);
                return C2258tb0.f2566a;
            case 2:
                C1951pd0 c1951pd1 = this.b;
                c1951pd1.getResetBlock().invoke(c1951pd1.z);
                return C2258tb0.f2566a;
            default:
                C1951pd0 c1951pd2 = this.b;
                c1951pd2.getUpdateBlock().invoke(c1951pd2.z);
                return C2258tb0.f2566a;
        }
    }
}
