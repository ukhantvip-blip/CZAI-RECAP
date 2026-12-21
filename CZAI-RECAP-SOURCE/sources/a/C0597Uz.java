package a;

import android.view.KeyEvent;

/* JADX INFO: renamed from: a.Uz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0597Uz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyEvent f1255a;

    public /* synthetic */ C0597Uz(KeyEvent keyEvent) {
        this.f1255a = keyEvent;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0597Uz) {
            return AbstractC0155Dy.n(this.f1255a, ((C0597Uz) obj).f1255a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1255a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f1255a + ')';
    }
}
