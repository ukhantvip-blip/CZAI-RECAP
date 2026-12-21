package a;

/* JADX INFO: loaded from: classes.dex */
public abstract class FH implements InterfaceC0557Tl {
    public C1489ji b;
    public int c;
    public FH e;
    public FH f;
    public XL g;
    public ZK h;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FH f396a = this;
    public int d = -1;

    public final InterfaceC0658Xi B0() {
        C1489ji c1489ji = this.b;
        if (c1489ji != null) {
            return c1489ji;
        }
        C1489ji c1489jiD = BG.d(((R4) Cf0.c0(this)).getCoroutineContext().plus(new C1506jz((InterfaceC1274gz) ((R4) Cf0.c0(this)).getCoroutineContext().get(H3.y))));
        this.b = c1489jiD;
        return c1489jiD;
    }

    public boolean C0() {
        return !(this instanceof SO);
    }

    public void D0() {
        if (!(!this.n)) {
            throw new IllegalStateException("node attached multiple times".toString());
        }
        if (this.h == null) {
            throw new IllegalStateException("attach invoked on a node without a coordinator".toString());
        }
        this.n = true;
        this.l = true;
    }

    public void E0() {
        if (!this.n) {
            throw new IllegalStateException("Cannot detach a node that is not attached".toString());
        }
        if (!(!this.l)) {
            throw new IllegalStateException("Must run runAttachLifecycle() before markAsDetached()".toString());
        }
        if (!(!this.m)) {
            throw new IllegalStateException("Must run runDetachLifecycle() before markAsDetached()".toString());
        }
        this.n = false;
        C1489ji c1489ji = this.b;
        if (c1489ji != null) {
            BG.s(c1489ji, new HD("The Modifier.Node was detached", 1));
            this.b = null;
        }
    }

    public void F0() {
    }

    public void G0() {
    }

    public void H0() {
    }

    public void I0() {
        if (!this.n) {
            throw new IllegalStateException("reset() called on an unattached node".toString());
        }
        H0();
    }

    public void J0() {
        if (!this.n) {
            throw new IllegalStateException("Must run markAsAttached() prior to runAttachLifecycle".toString());
        }
        if (!this.l) {
            throw new IllegalStateException("Must run runAttachLifecycle() only once after markAsAttached()".toString());
        }
        this.l = false;
        F0();
        this.m = true;
    }

    public void K0() {
        if (!this.n) {
            throw new IllegalStateException("node detached multiple times".toString());
        }
        if (this.h == null) {
            throw new IllegalStateException("detach invoked on a node without a coordinator".toString());
        }
        if (!this.m) {
            throw new IllegalStateException("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()".toString());
        }
        this.m = false;
        G0();
    }

    public void L0(ZK zk) {
        this.h = zk;
    }
}
