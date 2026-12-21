package a;

import com.recapai.app.nara.NaraRam;

/* JADX INFO: renamed from: a.eq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1109eq extends AbstractC0450Pi {
    public static final /* synthetic */ int e = 0;
    public long b;
    public boolean c;
    public V8 d;

    public final void I(boolean z) {
        long j = this.b - (z ? NaraRam.DISABLED_BELOW_TOTAL_BYTES : 1L);
        this.b = j;
        if (j <= 0 && this.c) {
            shutdown();
        }
    }

    public final void J(AbstractC0299Jm abstractC0299Jm) {
        V8 v8 = this.d;
        if (v8 == null) {
            v8 = new V8();
            this.d = v8;
        }
        v8.j(abstractC0299Jm);
    }

    public abstract Thread K();

    public final void L(boolean z) {
        this.b = (z ? NaraRam.DISABLED_BELOW_TOTAL_BYTES : 1L) + this.b;
        if (z) {
            return;
        }
        this.c = true;
    }

    public final boolean M() {
        return this.b >= NaraRam.DISABLED_BELOW_TOTAL_BYTES;
    }

    public abstract long N();

    public final boolean O() {
        V8 v8 = this.d;
        if (v8 == null) {
            return false;
        }
        AbstractC0299Jm abstractC0299Jm = (AbstractC0299Jm) (v8.isEmpty() ? null : v8.u());
        if (abstractC0299Jm == null) {
            return false;
        }
        abstractC0299Jm.run();
        return true;
    }

    public void P(long j, AbstractRunnableC0876bq abstractRunnableC0876bq) {
        RunnableC1338hl.j.T(j, abstractRunnableC0876bq);
    }

    public abstract void shutdown();
}
