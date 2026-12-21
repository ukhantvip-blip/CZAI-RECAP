package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: loaded from: classes.dex */
public final class VP implements InterfaceC0295Ji {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1281a;

    public VP(float f) {
        this.f1281a = f;
        if (f < CrownDrawing.CENTER_Y_DP || f > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    @Override // a.InterfaceC0295Ji
    public final float a(long j, InterfaceC1028dm interfaceC1028dm) {
        return (this.f1281a / 100.0f) * C1047e20.c(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VP) && Float.compare(this.f1281a, ((VP) obj).f1281a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1281a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f1281a + "%)";
    }
}
