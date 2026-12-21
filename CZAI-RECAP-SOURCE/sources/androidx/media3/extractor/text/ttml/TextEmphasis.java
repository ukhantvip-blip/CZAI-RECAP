package androidx.media3.extractor.text.ttml;

import a.AbstractC0569Tx;
import a.AbstractC0672Xw;
import a.AbstractC2127rx;
import a.BG;
import a.C0674Xy;
import a.C0927cV;
import a.C0970d20;
import a.F00;
import android.text.TextUtils;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class TextEmphasis {
    public static final int MARK_SHAPE_AUTO = -1;
    public static final int POSITION_OUTSIDE = -2;
    public final int markFill;
    public final int markShape;
    public final int position;
    private static final Pattern WHITESPACE_PATTERN = Pattern.compile("\\s+");
    private static final AbstractC0672Xw SINGLE_STYLE_VALUES = AbstractC0672Xw.o(new Object[]{"auto", "none"}, 2);
    private static final AbstractC0672Xw MARK_SHAPE_VALUES = AbstractC0672Xw.o(new Object[]{TtmlNode.TEXT_EMPHASIS_MARK_DOT, TtmlNode.TEXT_EMPHASIS_MARK_SESAME, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE}, 3);
    private static final AbstractC0672Xw MARK_FILL_VALUES = AbstractC0672Xw.o(new Object[]{TtmlNode.TEXT_EMPHASIS_MARK_FILLED, TtmlNode.TEXT_EMPHASIS_MARK_OPEN}, 2);
    private static final AbstractC0672Xw POSITION_VALUES = AbstractC0672Xw.o(new Object[]{TtmlNode.ANNOTATION_POSITION_AFTER, TtmlNode.ANNOTATION_POSITION_BEFORE, TtmlNode.ANNOTATION_POSITION_OUTSIDE}, 3);

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Position {
    }

    private TextEmphasis(int i, int i2, int i3) {
        this.markShape = i;
        this.markFill = i2;
        this.position = i3;
    }

    public static TextEmphasis parse(String str) {
        AbstractC0672Xw c0970d20;
        if (str == null) {
            return null;
        }
        String strK0 = BG.K0(str.trim());
        if (strK0.isEmpty()) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(strK0, WHITESPACE_PATTERN);
        int length = strArrSplit.length;
        if (length == 0) {
            c0970d20 = C0927cV.k;
        } else if (length != 1) {
            c0970d20 = AbstractC0672Xw.o((Object[]) strArrSplit.clone(), strArrSplit.length);
        } else {
            c0970d20 = new C0970d20(strArrSplit[0]);
        }
        return parseWords(c0970d20);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:68:0x0101  */
    /* JADX WARN: Code duplicated, block: B:69:0x0103  */
    /* JADX WARN: Code duplicated, block: B:71:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0108  */
    /* JADX WARN: Code duplicated, block: B:73:0x010a  */
    private static TextEmphasis parseWords(AbstractC0672Xw abstractC0672Xw) {
        byte b;
        int i;
        int i2;
        String str;
        int iHashCode;
        String str2 = (String) AbstractC0569Tx.y(AbstractC2127rx.W(POSITION_VALUES, abstractC0672Xw), TtmlNode.ANNOTATION_POSITION_OUTSIDE);
        int iHashCode2 = str2.hashCode();
        int i3 = 2;
        byte b2 = 0;
        int i4 = -1;
        if (iHashCode2 != -1392885889) {
            if (iHashCode2 != -1106037339) {
                if (iHashCode2 == 92734940 && str2.equals(TtmlNode.ANNOTATION_POSITION_AFTER)) {
                    b = 0;
                } else {
                    b = -1;
                }
            } else if (str2.equals(TtmlNode.ANNOTATION_POSITION_OUTSIDE)) {
                b = 1;
            } else {
                b = -1;
            }
        } else if (str2.equals(TtmlNode.ANNOTATION_POSITION_BEFORE)) {
            b = 2;
        } else {
            b = -1;
        }
        if (b != 0) {
            i = b != 1 ? 1 : -2;
        } else {
            i = 2;
        }
        F00 f00W = AbstractC2127rx.W(SINGLE_STYLE_VALUES, abstractC0672Xw);
        if (!f00W.isEmpty()) {
            String str3 = (String) new C0674Xy(f00W).next();
            int iHashCode3 = str3.hashCode();
            if (iHashCode3 == 3005871) {
                str3.equals("auto");
            } else if (iHashCode3 == 3387192 && str3.equals("none")) {
                i4 = 0;
            }
            return new TextEmphasis(i4, 0, i);
        }
        F00 f00W2 = AbstractC2127rx.W(MARK_FILL_VALUES, abstractC0672Xw);
        F00 f00W3 = AbstractC2127rx.W(MARK_SHAPE_VALUES, abstractC0672Xw);
        if (f00W2.isEmpty() && f00W3.isEmpty()) {
            return new TextEmphasis(-1, 0, i);
        }
        String str4 = (String) AbstractC0569Tx.y(f00W2, TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
        int iHashCode4 = str4.hashCode();
        if (iHashCode4 != -1274499742) {
            if (iHashCode4 == 3417674 && str4.equals(TtmlNode.TEXT_EMPHASIS_MARK_OPEN)) {
                i2 = 2;
            }
            str = (String) AbstractC0569Tx.y(f00W3, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
            iHashCode = str.hashCode();
            if (iHashCode != -1360216880) {
                if (iHashCode != -905816648) {
                    if (iHashCode == 99657 || !str.equals(TtmlNode.TEXT_EMPHASIS_MARK_DOT)) {
                        b2 = -1;
                    }
                } else if (str.equals(TtmlNode.TEXT_EMPHASIS_MARK_SESAME)) {
                    b2 = 1;
                } else {
                    b2 = -1;
                }
            } else if (str.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE)) {
                b2 = 2;
            } else {
                b2 = -1;
            }
            if (b2 != 0) {
                if (b2 != 1) {
                    i3 = 1;
                } else {
                    i3 = 3;
                }
            }
            return new TextEmphasis(i3, i2, i);
        }
        str4.equals(TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
        i2 = 1;
        str = (String) AbstractC0569Tx.y(f00W3, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
        iHashCode = str.hashCode();
        if (iHashCode != -1360216880) {
            if (iHashCode != -905816648) {
                if (iHashCode == 99657) {
                    b2 = -1;
                } else {
                    b2 = -1;
                }
            } else if (str.equals(TtmlNode.TEXT_EMPHASIS_MARK_SESAME)) {
                b2 = 1;
            } else {
                b2 = -1;
            }
        } else if (str.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE)) {
            b2 = 2;
        } else {
            b2 = -1;
        }
        if (b2 != 0) {
            if (b2 != 1) {
                i3 = 1;
            } else {
                i3 = 3;
            }
        }
        return new TextEmphasis(i3, i2, i);
    }
}
