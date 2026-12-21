package androidx.compose.foundation;

import a.C0590Us;
import a.C0616Vs;
import a.DH;
import a.FH;
import a.GH;
import a.II;
import a.NH;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FocusableKt$FocusableInNonTouchModeElement$1 f2935a = new NH() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
        @Override // a.NH
        public final FH c() {
            return new C0616Vs();
        }

        @Override // a.NH
        public final /* bridge */ /* synthetic */ void e(FH fh) {
        }

        public final boolean equals(Object obj) {
            return this == obj;
        }

        @Override // a.NH
        public final int hashCode() {
            return System.identityHashCode(this);
        }
    };

    public static final GH a(GH gh, II ii, boolean z) {
        return gh.then(z ? new FocusableElement(ii).then(new NH() { // from class: androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement
            @Override // a.NH
            public final FH c() {
                return new C0590Us();
            }

            @Override // a.NH
            public final /* bridge */ /* synthetic */ void e(FH fh) {
            }

            public final boolean equals(Object obj) {
                return obj == this;
            }

            @Override // a.NH
            public final int hashCode() {
                return 1739042953;
            }
        }) : DH.b);
    }
}
