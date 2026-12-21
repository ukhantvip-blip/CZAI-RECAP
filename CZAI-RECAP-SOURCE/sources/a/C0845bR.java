package a;

import java.util.List;

/* JADX INFO: renamed from: a.bR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0845bR {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1606a;
    public final long b;
    public final long c;
    public final boolean d;
    public final float e;
    public final long f;
    public final long g;
    public final boolean h;
    public final int i;
    public final long j;
    public final List k;
    public final long l;
    public C0423Oh m;

    public C0845bR(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, long j6) {
        this.f1606a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = f;
        this.f = j4;
        this.g = j5;
        this.h = z2;
        this.i = i;
        this.j = j6;
        this.l = C0761aM.b;
        C0423Oh c0423Oh = new C0423Oh();
        c0423Oh.f888a = z3;
        c0423Oh.b = z3;
        this.m = c0423Oh;
    }

    public final void a() {
        C0423Oh c0423Oh = this.m;
        c0423Oh.b = true;
        c0423Oh.f888a = true;
    }

    public final boolean b() {
        C0423Oh c0423Oh = this.m;
        return c0423Oh.b || c0423Oh.f888a;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append((Object) C0766aR.b(this.f1606a));
        sb.append(", uptimeMillis=");
        sb.append(this.b);
        sb.append(", position=");
        sb.append((Object) C0761aM.i(this.c));
        sb.append(", pressed=");
        sb.append(this.d);
        sb.append(", pressure=");
        sb.append(this.e);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f);
        sb.append(", previousPosition=");
        sb.append((Object) C0761aM.i(this.g));
        sb.append(", previousPressed=");
        sb.append(this.h);
        sb.append(", isConsumed=");
        sb.append(b());
        sb.append(", type=");
        int i = this.i;
        if (i == 1) {
            str = "Touch";
        } else if (i == 2) {
            str = "Mouse";
        } else if (i != 3) {
            str = i != 4 ? "Unknown" : "Eraser";
        } else {
            str = "Stylus";
        }
        sb.append((Object) str);
        sb.append(", historical=");
        Object obj = this.k;
        if (obj == null) {
            obj = C1186fp.f1835a;
        }
        sb.append(obj);
        sb.append(",scrollDelta=");
        sb.append((Object) C0761aM.i(this.j));
        sb.append(')');
        return sb.toString();
    }

    public C0845bR(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, int i, List list, long j6, long j7) {
        this(j, j2, j3, z, f, j4, j5, z2, false, i, j6);
        this.k = list;
        this.l = j7;
    }
}
