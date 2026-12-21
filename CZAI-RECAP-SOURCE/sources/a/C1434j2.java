package a;

import android.text.TextUtils;

/* JADX INFO: renamed from: a.j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1434j2 implements InterfaceC0586Uo {
    public static final C1434j2 B;
    public static final C1434j2 C;
    public static final C1434j2 D;
    public static final C1434j2 E;
    public static final C1434j2 F;
    public static final C1434j2 G;
    public static final C1434j2 H;
    public static final C1434j2 I;
    public static final C1434j2 K;
    public static final C1434j2 L;
    public static final C1434j2 c;
    public static final C1434j2 d;
    public static final C1434j2 e;
    public static final C1434j2 f;
    public static final C1434j2 g;
    public static final C1434j2 h;
    public static final C1434j2 j;
    public static final C1434j2 k;
    public static final C1434j2 l;
    public static final C1434j2 m;
    public static final C1434j2 n;
    public static final C1434j2 p;
    public static final C1434j2 q;
    public static final C1434j2 r;
    public static final C1434j2 s;
    public static final C1434j2 t;
    public static final C1434j2 v;
    public static final C1434j2 w;
    public static final C1434j2 x;
    public static final C1434j2 y;
    public static final C1434j2 z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1988a;
    public final String b;

    static {
        int i = 0;
        c = new C1434j2("TINK", i);
        d = new C1434j2("CRUNCHY", i);
        e = new C1434j2("LEGACY", i);
        f = new C1434j2("NO_PREFIX", i);
        int i2 = 1;
        g = new C1434j2("TINK", i2);
        h = new C1434j2("CRUNCHY", i2);
        j = new C1434j2("NO_PREFIX", i2);
        int i3 = 2;
        k = new C1434j2("TINK", i3);
        l = new C1434j2("CRUNCHY", i3);
        m = new C1434j2("NO_PREFIX", i3);
        int i4 = 3;
        n = new C1434j2("TINK", i4);
        p = new C1434j2("CRUNCHY", i4);
        q = new C1434j2("NO_PREFIX", i4);
        int i5 = 4;
        r = new C1434j2("TINK", i5);
        s = new C1434j2("CRUNCHY", i5);
        t = new C1434j2("NO_PREFIX", i5);
        int i6 = 5;
        v = new C1434j2("SHA1", i6);
        w = new C1434j2("SHA224", i6);
        x = new C1434j2("SHA256", i6);
        y = new C1434j2("SHA384", i6);
        z = new C1434j2("SHA512", i6);
        int i7 = 6;
        B = new C1434j2("TINK", i7);
        C = new C1434j2("CRUNCHY", i7);
        D = new C1434j2("LEGACY", i7);
        E = new C1434j2("NO_PREFIX", i7);
        int i8 = 7;
        F = new C1434j2("ENABLED", i8);
        G = new C1434j2("DISABLED", i8);
        H = new C1434j2("DESTROYED", i8);
        int i9 = 8;
        I = new C1434j2("TINK", i9);
        K = new C1434j2("CRUNCHY", i9);
        L = new C1434j2("NO_PREFIX", i9);
    }

    public /* synthetic */ C1434j2(String str, int i) {
        this.f1988a = i;
        this.b = str;
    }

    @Override // a.InterfaceC0586Uo
    public Object a() {
        return this;
    }

    @Override // a.InterfaceC0586Uo
    public boolean h(CharSequence charSequence, int i, int i2, C0778ab0 c0778ab0) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.b)) {
            return true;
        }
        c0778ab0.c = (c0778ab0.c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.f1988a) {
            case 0:
                return this.b;
            case 1:
                return this.b;
            case 2:
                return this.b;
            case 3:
                return this.b;
            case 4:
                return this.b;
            case 5:
                return this.b;
            case 6:
                return this.b;
            case 7:
                return this.b;
            case 8:
                return this.b;
            case 9:
            default:
                return super.toString();
            case 10:
                return "<" + this.b + '>';
        }
    }
}
