package a;

import com.recapai.app.ui.theme.CrownDrawing;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public enum if0 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(CrownDrawing.CENTER_Y_DP)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(C0341Lc.c),
    ENUM(null),
    MESSAGE(null);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1972a;

    if0(Serializable serializable) {
        this.f1972a = serializable;
    }
}
