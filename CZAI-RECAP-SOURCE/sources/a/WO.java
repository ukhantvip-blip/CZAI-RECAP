package a;

/* JADX INFO: loaded from: classes.dex */
public final class WO {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final XO f1334a;
    public final int b;
    public final int c;

    public WO(C1132f6 c1132f6, int i, int i2) {
        this.f1334a = c1132f6;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WO)) {
            return false;
        }
        WO wo = (WO) obj;
        return AbstractC0155Dy.n(this.f1334a, wo.f1334a) && this.b == wo.b && this.c == wo.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0329Kq.b(this.b, this.f1334a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb.append(this.f1334a);
        sb.append(", startIndex=");
        sb.append(this.b);
        sb.append(", endIndex=");
        return J7.m(sb, this.c, ')');
    }
}
