package a;

/* JADX INFO: renamed from: a.Xo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0664Xo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1409a;

    public static String a(int i) {
        if (i == 0) {
            return "EmojiSupportMatch.Default";
        }
        if (i == 1) {
            return "EmojiSupportMatch.None";
        }
        return "Invalid(value=" + i + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0664Xo) {
            return this.f1409a == ((C0664Xo) obj).f1409a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1409a);
    }

    public final String toString() {
        return a(this.f1409a);
    }
}
