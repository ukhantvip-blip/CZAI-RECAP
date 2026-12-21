package a;

/* JADX INFO: renamed from: a.Od, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0419Od implements InterfaceC2168sR {
    public int a(CharSequence charSequence, int i) {
        int length = charSequence.length();
        AbstractC2127rx.s(i, length);
        while (i < length) {
            if (b(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // a.InterfaceC2168sR
    public final boolean apply(Object obj) {
        return b(((Character) obj).charValue());
    }

    public abstract boolean b(char c);
}
