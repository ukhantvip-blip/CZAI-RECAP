package a;

import com.recapai.app.ui.theme.CrownDrawing;
import java.io.Serializable;

/* JADX INFO: renamed from: a.ez, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1118ez {
    VOID(Void.class, null),
    INT(Integer.class, 0),
    LONG(Long.class, 0L),
    FLOAT(Float.class, Float.valueOf(CrownDrawing.CENTER_Y_DP)),
    DOUBLE(Double.class, Double.valueOf(0.0d)),
    BOOLEAN(Boolean.class, Boolean.FALSE),
    STRING(String.class, ""),
    BYTE_STRING(AbstractC0366Mc.class, AbstractC0366Mc.b),
    ENUM(Integer.class, null),
    MESSAGE(Object.class, null);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1792a;

    EnumC1118ez(Class cls, Serializable serializable) {
        this.f1792a = serializable;
    }
}
