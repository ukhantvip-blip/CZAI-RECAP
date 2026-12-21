package a;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: a.he, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1330he {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1920a;
    public final Method b;

    public C1330he(Method method, int i) {
        this.f1920a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1330he)) {
            return false;
        }
        C1330he c1330he = (C1330he) obj;
        return this.f1920a == c1330he.f1920a && this.b.getName().equals(c1330he.b.getName());
    }

    public final int hashCode() {
        return this.b.getName().hashCode() + (this.f1920a * 31);
    }
}
