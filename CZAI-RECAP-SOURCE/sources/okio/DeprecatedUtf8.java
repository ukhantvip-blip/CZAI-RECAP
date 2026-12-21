package okio;

import a.AbstractC0155Dy;
import a.InterfaceC1261gm;

/* JADX INFO: renamed from: okio.-DeprecatedUtf8, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1261gm
public final class DeprecatedUtf8 {
    public static final DeprecatedUtf8 INSTANCE = new DeprecatedUtf8();

    private DeprecatedUtf8() {
    }

    @InterfaceC1261gm
    public final long size(String str) {
        AbstractC0155Dy.u(str, "string");
        return Utf8.size$default(str, 0, 0, 3, null);
    }

    @InterfaceC1261gm
    public final long size(String str, int i, int i2) {
        AbstractC0155Dy.u(str, "string");
        return Utf8.size(str, i, i2);
    }
}
