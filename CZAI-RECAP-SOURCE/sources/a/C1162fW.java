package a;

/* JADX INFO: renamed from: a.fW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1162fW {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1816a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;

    public C1162fW(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        this.f1816a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = j9;
        this.j = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1162fW)) {
            return false;
        }
        C1162fW c1162fW = (C1162fW) obj;
        return this.f1816a == c1162fW.f1816a && this.b == c1162fW.b && this.c == c1162fW.c && this.d == c1162fW.d && this.e == c1162fW.e && this.f == c1162fW.f && this.g == c1162fW.g && this.h == c1162fW.h && this.i == c1162fW.i && this.j == c1162fW.j;
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + LM.b(LM.b(LM.b(LM.b(LM.b(LM.b(LM.b(LM.b(Long.hashCode(this.f1816a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Breakdown(bitrateBps=");
        sb.append(this.f1816a);
        sb.append(", durationSec=");
        sb.append(this.b);
        sb.append(", videoEstBytes=");
        sb.append(this.c);
        sb.append(", audioEstBytes=");
        sb.append(this.d);
        sb.append(", partsBytes=");
        sb.append(this.e);
        sb.append(", syncedBytes=");
        sb.append(this.f);
        sb.append(", finalBytes=");
        sb.append(this.g);
        sb.append(", narrationBytes=");
        sb.append(this.h);
        sb.append(", wavBytes=");
        sb.append(this.i);
        sb.append(", needBytes=");
        return LM.j(this.j, ")", sb);
    }
}
