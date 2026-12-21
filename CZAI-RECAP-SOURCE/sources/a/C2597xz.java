package a;

import java.math.BigDecimal;

/* JADX INFO: renamed from: a.xz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2597xz extends Number {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2812a;

    public C2597xz(String str) {
        this.f2812a = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f2812a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2597xz) {
            return this.f2812a.equals(((C2597xz) obj).f2812a);
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f2812a);
    }

    public final int hashCode() {
        return this.f2812a.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        String str = this.f2812a;
        try {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(str);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(str).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        String str = this.f2812a;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return new BigDecimal(str).longValue();
        }
    }

    public final String toString() {
        return this.f2812a;
    }
}
