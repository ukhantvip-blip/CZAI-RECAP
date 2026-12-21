package a;

import android.view.DisplayCutout;
import java.util.Objects;

/* JADX INFO: renamed from: a.Om, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0428Om {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayCutout f893a;

    public C0428Om(DisplayCutout displayCutout) {
        this.f893a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0428Om.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f893a, ((C0428Om) obj).f893a);
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f893a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f893a + "}";
    }
}
