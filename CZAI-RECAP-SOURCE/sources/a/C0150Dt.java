package a;

/* JADX INFO: renamed from: a.Dt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0150Dt implements Comparable {
    public static final C0150Dt b;
    public static final C0150Dt c;
    public static final C0150Dt d;
    public static final C0150Dt e;
    public static final C0150Dt f;
    public static final C0150Dt g;
    public static final C0150Dt h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f320a;

    static {
        C0150Dt c0150Dt = new C0150Dt(100);
        C0150Dt c0150Dt2 = new C0150Dt(200);
        C0150Dt c0150Dt3 = new C0150Dt(300);
        C0150Dt c0150Dt4 = new C0150Dt(400);
        C0150Dt c0150Dt5 = new C0150Dt(500);
        C0150Dt c0150Dt6 = new C0150Dt(600);
        b = c0150Dt6;
        C0150Dt c0150Dt7 = new C0150Dt(700);
        C0150Dt c0150Dt8 = new C0150Dt(800);
        C0150Dt c0150Dt9 = new C0150Dt(900);
        c = c0150Dt3;
        d = c0150Dt4;
        e = c0150Dt5;
        f = c0150Dt6;
        g = c0150Dt7;
        h = c0150Dt8;
        AbstractC0394Ne.l0(c0150Dt, c0150Dt2, c0150Dt3, c0150Dt4, c0150Dt5, c0150Dt6, c0150Dt7, c0150Dt8, c0150Dt9);
    }

    public C0150Dt(int i) {
        this.f320a = i;
        if (1 > i || i >= 1001) {
            throw new IllegalArgumentException(LM.h(i, "Font weight can be in range [1, 1000]. Current value: ").toString());
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return AbstractC0155Dy.x(this.f320a, ((C0150Dt) obj).f320a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0150Dt) {
            return this.f320a == ((C0150Dt) obj).f320a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f320a;
    }

    public final String toString() {
        return J7.m(new StringBuilder("FontWeight(weight="), this.f320a, ')');
    }
}
