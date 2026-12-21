package androidx.recyclerview.widget;

import a.C0355Lq;
import a.C0679Yd;
import a.C1704mU;
import a.G8;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1704mU f3045a;
    public ArrayList b;
    public long c;
    public long d;
    public long e;
    public long f;

    public static void b(g gVar) {
        int i = gVar.mFlags;
        if (!gVar.isInvalid() && (i & 4) == 0) {
            gVar.getOldPosition();
            gVar.getAbsoluteAdapterPosition();
        }
    }

    public abstract boolean a(g gVar, g gVar2, C0355Lq c0355Lq, C0355Lq c0355Lq2);

    public final void c(g gVar) {
        C1704mU c1704mU = this.f3045a;
        if (c1704mU != null) {
            boolean z = true;
            gVar.setIsRecyclable(true);
            if (gVar.mShadowedHolder != null && gVar.mShadowingHolder == null) {
                gVar.mShadowedHolder = null;
            }
            gVar.mShadowingHolder = null;
            if (gVar.shouldBeKeptAsChild()) {
                return;
            }
            View view = gVar.itemView;
            RecyclerView recyclerView = c1704mU.f2183a;
            recyclerView.b0();
            G8 g8 = recyclerView.f;
            C1704mU c1704mU2 = (C1704mU) g8.b;
            int iIndexOfChild = c1704mU2.f2183a.indexOfChild(view);
            if (iIndexOfChild == -1) {
                g8.H(view);
            } else {
                C0679Yd c0679Yd = (C0679Yd) g8.c;
                if (c0679Yd.d(iIndexOfChild)) {
                    c0679Yd.f(iIndexOfChild);
                    g8.H(view);
                    c1704mU2.c(iIndexOfChild);
                } else {
                    z = false;
                }
            }
            if (z) {
                g gVarG = RecyclerView.G(view);
                f fVar = recyclerView.c;
                fVar.l(gVarG);
                fVar.i(gVarG);
            }
            recyclerView.c0(!z);
            if (z || !gVar.isTmpDetached()) {
                return;
            }
            recyclerView.removeDetachedView(gVar.itemView, false);
        }
    }

    public abstract void d(g gVar);

    public abstract void e();

    public abstract boolean f();
}
