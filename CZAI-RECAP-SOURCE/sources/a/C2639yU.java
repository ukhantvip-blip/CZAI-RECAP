package a;

import android.util.SparseArray;
import java.util.Set;

/* JADX INFO: renamed from: a.yU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2639yU {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseArray f2841a;
    public int b;
    public Set c;

    public final C2561xU a(int i) {
        SparseArray sparseArray = this.f2841a;
        C2561xU c2561xU = (C2561xU) sparseArray.get(i);
        if (c2561xU != null) {
            return c2561xU;
        }
        C2561xU c2561xU2 = new C2561xU();
        sparseArray.put(i, c2561xU2);
        return c2561xU2;
    }
}
