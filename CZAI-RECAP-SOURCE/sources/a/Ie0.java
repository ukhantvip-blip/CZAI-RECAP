package a;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Ie0 extends He0 {
    public Ie0(Ne0 ne0, WindowInsets windowInsets) {
        super(ne0, windowInsets);
    }

    @Override // a.Le0
    public Ne0 a() {
        return Ne0.b(null, this.c.consumeDisplayCutout());
    }

    @Override // a.Le0
    public C0428Om e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C0428Om(displayCutout);
    }

    @Override // a.Ge0, a.Le0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ie0)) {
            return false;
        }
        Ie0 ie0 = (Ie0) obj;
        return Objects.equals(this.c, ie0.c) && Objects.equals(this.g, ie0.g);
    }

    @Override // a.Le0
    public int hashCode() {
        return this.c.hashCode();
    }
}
