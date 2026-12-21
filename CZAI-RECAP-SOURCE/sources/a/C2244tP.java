package a;

import java.text.BreakIterator;
import java.util.Locale;

/* JADX INFO: renamed from: a.tP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2244tP {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2555a = 0;
    public int b;
    public int c;
    public CharSequence d;
    public Object e;

    public /* synthetic */ C2244tP() {
    }

    public void a(int i) {
        int i2 = this.b;
        int i3 = this.c;
        if (i > i3 || i2 > i) {
            throw new IllegalArgumentException(J7.m(AbstractC1324hb.l("Invalid offset: ", i, ". Valid range is [", i2, " , "), i3, ']').toString());
        }
    }

    public int b() {
        C0239He c0239He = (C0239He) this.e;
        if (c0239He == null) {
            return ((String) this.d).length();
        }
        return (c0239He.b - c0239He.d()) + (((String) this.d).length() - (this.c - this.b));
    }

    public boolean c(int i) {
        return i <= this.c && this.b + 1 <= i && Character.isLetterOrDigit(Character.codePointBefore(this.d, i));
    }

    public boolean d(int i) {
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        return Sc0.a(Character.codePointBefore(this.d, i));
    }

    public boolean e(int i) {
        return i < this.c && this.b <= i && Character.isLetterOrDigit(Character.codePointAt(this.d, i));
    }

    public boolean f(int i) {
        if (i >= this.c || this.b > i) {
            return false;
        }
        return Sc0.a(Character.codePointAt(this.d, i));
    }

    public void g(int i, int i2, String str) {
        if (i > i2) {
            throw new IllegalArgumentException(LM.g(i, i2, "start index must be less than or equal to end index: ", " > ").toString());
        }
        if (i < 0) {
            throw new IllegalArgumentException(LM.h(i, "start must be non-negative, but was ").toString());
        }
        C0239He c0239He = (C0239He) this.e;
        if (c0239He == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i, 64);
            int iMin2 = Math.min(((String) this.d).length() - i2, 64);
            String str2 = (String) this.d;
            int i3 = i - iMin;
            AbstractC0155Dy.s(str2, "null cannot be cast to non-null type java.lang.String");
            str2.getChars(i3, i, cArr, 0);
            String str3 = (String) this.d;
            int i4 = iMax - iMin2;
            int i5 = iMin2 + i2;
            AbstractC0155Dy.s(str3, "null cannot be cast to non-null type java.lang.String");
            str3.getChars(i2, i5, cArr, i4);
            str.getChars(0, str.length(), cArr, iMin);
            int length = str.length() + iMin;
            C0239He c0239He2 = new C0239He(2);
            c0239He2.b = iMax;
            c0239He2.e = cArr;
            c0239He2.c = length;
            c0239He2.d = i4;
            this.e = c0239He2;
            this.b = i3;
            this.c = i5;
            return;
        }
        int i6 = this.b;
        int i7 = i - i6;
        int i8 = i2 - i6;
        if (i7 < 0 || i8 > c0239He.b - c0239He.d()) {
            this.d = toString();
            this.e = null;
            this.b = -1;
            this.c = -1;
            g(i, i2, str);
            return;
        }
        int length2 = str.length() - (i8 - i7);
        if (length2 > c0239He.d()) {
            int iD = length2 - c0239He.d();
            int i9 = c0239He.b;
            do {
                i9 *= 2;
            } while (i9 - c0239He.b < iD);
            char[] cArr2 = new char[i9];
            AbstractC1060e9.t0((char[]) c0239He.e, cArr2, 0, 0, c0239He.c);
            int i10 = c0239He.b;
            int i11 = c0239He.d;
            int i12 = i10 - i11;
            int i13 = i9 - i12;
            AbstractC1060e9.t0((char[]) c0239He.e, cArr2, i13, i11, i12 + i11);
            c0239He.e = cArr2;
            c0239He.b = i9;
            c0239He.d = i13;
        }
        int i14 = c0239He.c;
        if (i7 < i14 && i8 <= i14) {
            int i15 = i14 - i8;
            char[] cArr3 = (char[]) c0239He.e;
            AbstractC1060e9.t0(cArr3, cArr3, c0239He.d - i15, i8, i14);
            c0239He.c = i7;
            c0239He.d -= i15;
        } else if (i7 >= i14 || i8 < i14) {
            int iD2 = c0239He.d() + i7;
            int iD3 = c0239He.d() + i8;
            int i16 = c0239He.d;
            char[] cArr4 = (char[]) c0239He.e;
            AbstractC1060e9.t0(cArr4, cArr4, c0239He.c, i16, iD2);
            c0239He.c += iD2 - i16;
            c0239He.d = iD3;
        } else {
            c0239He.d = c0239He.d() + i8;
            c0239He.c = i7;
        }
        str.getChars(0, str.length(), (char[]) c0239He.e, c0239He.c);
        c0239He.c = str.length() + c0239He.c;
    }

    public String toString() {
        switch (this.f2555a) {
            case 0:
                C0239He c0239He = (C0239He) this.e;
                if (c0239He == null) {
                    return (String) this.d;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(this.d, 0, this.b);
                sb.append((char[]) c0239He.e, 0, c0239He.c);
                char[] cArr = (char[]) c0239He.e;
                int i = c0239He.d;
                sb.append(cArr, i, c0239He.b - i);
                String str = (String) this.d;
                sb.append((CharSequence) str, this.c, str.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C2244tP(CharSequence charSequence, int i, Locale locale) {
        this.d = charSequence;
        if (charSequence.length() < 0) {
            throw new IllegalArgumentException("input start index is outside the CharSequence".toString());
        }
        if (i < 0 || i > charSequence.length()) {
            throw new IllegalArgumentException("input end index is outside the CharSequence".toString());
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.e = wordInstance;
        this.b = Math.max(0, -50);
        this.c = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new C0497Rd(charSequence, i));
    }
}
