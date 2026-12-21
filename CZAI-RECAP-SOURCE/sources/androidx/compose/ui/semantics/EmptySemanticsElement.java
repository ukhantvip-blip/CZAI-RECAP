package androidx.compose.ui.semantics;

import a.C1419ip;
import a.FH;
import a.NH;

/* JADX INFO: loaded from: classes.dex */
public final class EmptySemanticsElement extends NH {
    public static final EmptySemanticsElement b = new EmptySemanticsElement();

    private EmptySemanticsElement() {
    }

    @Override // a.NH
    public final FH c() {
        return new C1419ip();
    }

    @Override // a.NH
    public final /* bridge */ /* synthetic */ void e(FH fh) {
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // a.NH
    public final int hashCode() {
        return System.identityHashCode(this);
    }
}
