package a;

import java.util.Arrays;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: renamed from: a.Si, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0528Si {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f1125a;

    static {
        try {
            f1125a = AbstractC2366v00.h0(AbstractC2366v00.a0(Arrays.asList(new M5()).iterator()));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
