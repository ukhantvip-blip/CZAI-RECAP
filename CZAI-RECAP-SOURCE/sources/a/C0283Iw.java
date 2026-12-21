package a;

import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: renamed from: a.Iw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0283Iw implements Serializable {
    public static final C0283Iw c = new C0283Iw(new int[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f582a;
    public final int b;

    public C0283Iw(int[] iArr) {
        int length = iArr.length;
        this.f582a = iArr;
        this.b = length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0283Iw)) {
            return false;
        }
        C0283Iw c0283Iw = (C0283Iw) obj;
        int i = c0283Iw.b;
        int i2 = this.b;
        if (i2 != i) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            AbstractC2127rx.q(i3, i2);
            int i4 = this.f582a[i3];
            AbstractC2127rx.q(i3, c0283Iw.b);
            if (i4 != c0283Iw.f582a[i3]) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.b; i2++) {
            i = (i * 31) + this.f582a[i2];
        }
        return i;
    }

    public final String toString() {
        int i = this.b;
        if (i == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder(i * 5);
        sb.append('[');
        int[] iArr = this.f582a;
        sb.append(iArr[0]);
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(", ");
            sb.append(iArr[i2]);
        }
        sb.append(']');
        return sb.toString();
    }
}
