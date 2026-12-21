package a;

/* JADX INFO: loaded from: classes.dex */
public final class Q0 extends N0 {
    public static Q0 c;

    @Override // a.N0
    public final int[] c(int i) {
        int length = e().length();
        if (length <= 0 || i >= length) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < length && e().charAt(i) == '\n' && !j(i)) {
            i++;
        }
        if (i >= length) {
            return null;
        }
        int i2 = i + 1;
        while (i2 < length && !i(i2)) {
            i2++;
        }
        return d(i, i2);
    }

    @Override // a.N0
    public final int[] h(int i) {
        int length = e().length();
        if (length <= 0 || i <= 0) {
            return null;
        }
        if (i > length) {
            i = length;
        }
        while (i > 0 && e().charAt(i - 1) == '\n' && !i(i)) {
            i--;
        }
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        while (i2 > 0 && !j(i2)) {
            i2--;
        }
        return d(i2, i);
    }

    public final boolean i(int i) {
        return i > 0 && e().charAt(i + (-1)) != '\n' && (i == e().length() || e().charAt(i) == '\n');
    }

    public final boolean j(int i) {
        return e().charAt(i) != '\n' && (i == 0 || e().charAt(i - 1) == '\n');
    }
}
