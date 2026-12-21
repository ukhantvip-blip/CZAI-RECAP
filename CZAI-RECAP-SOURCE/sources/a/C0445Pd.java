package a;

/* JADX INFO: renamed from: a.Pd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0445Pd extends AbstractC0419Od {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f942a;

    public C0445Pd(char c) {
        this.f942a = c;
    }

    @Override // a.AbstractC0419Od
    public final boolean b(char c) {
        return c == this.f942a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CharMatcher.is('");
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        char c = this.f942a;
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        sb.append(String.copyValueOf(cArr));
        sb.append("')");
        return sb.toString();
    }
}
