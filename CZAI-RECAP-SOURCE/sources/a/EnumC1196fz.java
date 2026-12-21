package a;

import com.recapai.app.ui.theme.CrownDrawing;
import java.io.Serializable;

/* JADX INFO: renamed from: a.fz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1196fz {
    VOID(Void.class, null),
    INT(Integer.class, 0),
    LONG(Long.class, 0L),
    FLOAT(Float.class, Float.valueOf(CrownDrawing.CENTER_Y_DP)),
    DOUBLE(Double.class, Double.valueOf(0.0d)),
    BOOLEAN(Boolean.class, Boolean.FALSE),
    STRING(String.class, ""),
    BYTE_STRING(C0341Lc.class, C0341Lc.c),
    ENUM(Integer.class, null),
    MESSAGE(Object.class, null);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1842a;

    EnumC1196fz(Class cls, Serializable serializable) {
        this.f1842a = serializable;
    }
}
