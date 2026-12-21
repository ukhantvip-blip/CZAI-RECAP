package a;

import android.graphics.Path;
import android.graphics.PathMeasure;

/* JADX INFO: renamed from: a.i6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1366i6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f1942a;

    public C1366i6(PathMeasure pathMeasure) {
        this.f1942a = pathMeasure;
    }

    public final void a(float f, float f2, InterfaceC2400vP interfaceC2400vP) {
        if (!(interfaceC2400vP instanceof C1210g6)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        this.f1942a.getSegment(f, f2, ((C1210g6) interfaceC2400vP).f1850a, true);
    }

    public final void b(InterfaceC2400vP interfaceC2400vP) {
        Path path;
        if (interfaceC2400vP == null) {
            path = null;
        } else {
            if (!(interfaceC2400vP instanceof C1210g6)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            path = ((C1210g6) interfaceC2400vP).f1850a;
        }
        this.f1942a.setPath(path, false);
    }
}
