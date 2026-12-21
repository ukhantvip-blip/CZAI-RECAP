package a;

/* JADX INFO: loaded from: classes.dex */
public final class O7 implements InterfaceC2608y40 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ta0 f856a;
    public final C1311hP b;
    public T7 c;
    public long d;
    public long e;
    public boolean f;

    public /* synthetic */ O7(Ta0 ta0, Object obj, T7 t7, int i) {
        this(ta0, obj, (i & 4) != 0 ? null : t7, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public final Object b() {
        return this.f856a.b.invoke(this.c);
    }

    @Override // a.InterfaceC2608y40
    public final Object getValue() {
        return this.b.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.b.getValue() + ", velocity=" + b() + ", isRunning=" + this.f + ", lastFrameTimeNanos=" + this.d + ", finishedTimeNanos=" + this.e + ')';
    }

    public O7(Ta0 ta0, Object obj, T7 t7, long j, long j2, boolean z) {
        T7 t7W;
        this.f856a = ta0;
        this.b = AbstractC0673Xx.O(obj, H3.W);
        if (t7 != null) {
            t7W = AbstractC1768nG.w(t7);
        } else {
            t7W = (T7) ta0.f1178a.invoke(obj);
            t7W.d();
        }
        this.c = t7W;
        this.d = j;
        this.e = j2;
        this.f = z;
    }
}
