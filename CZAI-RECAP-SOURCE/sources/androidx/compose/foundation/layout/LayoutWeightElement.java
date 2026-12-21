package androidx.compose.foundation.layout;

import a.DB;
import a.FH;
import a.NH;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutWeightElement extends NH {
    public final float b;
    public final boolean c;

    public LayoutWeightElement(float f, boolean z) {
        this.b = f;
        this.c = z;
    }

    @Override // a.NH
    public final FH c() {
        DB db = new DB();
        db.p = this.b;
        db.q = this.c;
        return db;
    }

    @Override // a.NH
    public final void e(FH fh) {
        DB db = (DB) fh;
        db.p = this.b;
        db.q = this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        LayoutWeightElement layoutWeightElement = obj instanceof LayoutWeightElement ? (LayoutWeightElement) obj : null;
        if (layoutWeightElement == null) {
            return false;
        }
        return this.b == layoutWeightElement.b && this.c == layoutWeightElement.c;
    }

    @Override // a.NH
    public final int hashCode() {
        return Boolean.hashCode(this.c) + (Float.hashCode(this.b) * 31);
    }
}
