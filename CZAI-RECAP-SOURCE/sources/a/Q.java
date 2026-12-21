package a;

import androidx.media3.common.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class Q {
    public static void a(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(LM.g(i, i2, "index: ", ", size: "));
        }
    }

    public static void b(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(LM.g(i, i2, "index: ", ", size: "));
        }
    }

    public static void c(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            StringBuilder sbL = AbstractC1324hb.l("fromIndex: ", i, ", toIndex: ", i2, ", size: ");
            sbL.append(i3);
            throw new IndexOutOfBoundsException(sbL.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(LM.g(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }

    public static int d(int i, int i2) {
        int i3 = i + (i >> 1);
        if (i3 - i2 < 0) {
            i3 = i2;
        }
        if (i3 - 2147483639 <= 0) {
            return i3;
        }
        if (i2 > 2147483639) {
            return Log.LOG_LEVEL_OFF;
        }
        return 2147483639;
    }
}
