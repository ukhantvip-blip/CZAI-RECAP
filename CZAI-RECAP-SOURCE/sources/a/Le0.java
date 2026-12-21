package a;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Le0 {
    public static final Ne0 b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ne0 f724a;

    static {
        Fe0 de0;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            de0 = new Ee0();
        } else {
            de0 = i >= 29 ? new De0() : new Ce0();
        }
        b = de0.b().f830a.a().f830a.b().f830a.c();
    }

    public Le0(Ne0 ne0) {
        this.f724a = ne0;
    }

    public Ne0 a() {
        return this.f724a;
    }

    public Ne0 b() {
        return this.f724a;
    }

    public Ne0 c() {
        return this.f724a;
    }

    public void d(View view) {
    }

    public C0428Om e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Le0)) {
            return false;
        }
        Le0 le0 = (Le0) obj;
        return n() == le0.n() && m() == le0.m() && Objects.equals(k(), le0.k()) && Objects.equals(i(), le0.i()) && Objects.equals(e(), le0.e());
    }

    public C0284Ix f(int i) {
        return C0284Ix.e;
    }

    public C0284Ix g(int i) {
        if ((i & 8) == 0) {
            return C0284Ix.e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public C0284Ix h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(n()), Boolean.valueOf(m()), k(), i(), e());
    }

    public C0284Ix i() {
        return C0284Ix.e;
    }

    public C0284Ix j() {
        return k();
    }

    public C0284Ix k() {
        return C0284Ix.e;
    }

    public C0284Ix l() {
        return k();
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public boolean o(int i) {
        return true;
    }

    public void p(C0284Ix[] c0284IxArr) {
    }

    public void q(Ne0 ne0) {
    }

    public void r(C0284Ix c0284Ix) {
    }
}
