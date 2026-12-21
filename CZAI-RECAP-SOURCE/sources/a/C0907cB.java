package a;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.cB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0907cB {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f1649a;
    public final TextPaint b;
    public final int c;
    public float d = Float.NaN;
    public float e = Float.NaN;
    public BoringLayout.Metrics f;
    public boolean g;

    public C0907cB(CharSequence charSequence, TextPaint textPaint, int i) {
        this.f1649a = charSequence;
        this.b = textPaint;
        this.c = i;
    }

    public final BoringLayout.Metrics a() {
        if (!this.g) {
            TextDirectionHeuristic textDirectionHeuristicA = H80.a(this.c);
            int i = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.f1649a;
            TextPaint textPaint = this.b;
            this.f = i >= 33 ? AbstractC2491wb.b(charSequence, textPaint, textDirectionHeuristicA) : AbstractC2569xb.b(charSequence, textPaint, textDirectionHeuristicA);
            this.g = true;
        }
        return this.f;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    public final float b() {
        if (!Float.isNaN(this.d)) {
            return this.d;
        }
        BoringLayout.Metrics metricsA = a();
        Float fValueOf = metricsA != null ? Float.valueOf(metricsA.width) : null;
        TextPaint textPaint = this.b;
        CharSequence charSequence = this.f1649a;
        if (fValueOf == null) {
            fValueOf = Float.valueOf((float) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), textPaint)));
        }
        if (fValueOf.floatValue() != CrownDrawing.CENTER_Y_DP) {
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (spanned.nextSpanTransition(-1, spanned.length(), MD.class) != spanned.length() || spanned.nextSpanTransition(-1, spanned.length(), LD.class) != spanned.length()) {
                    fValueOf = Float.valueOf(fValueOf.floatValue() + 0.5f);
                } else if (textPaint.getLetterSpacing() != CrownDrawing.CENTER_Y_DP) {
                    fValueOf = Float.valueOf(fValueOf.floatValue() + 0.5f);
                }
            } else if (textPaint.getLetterSpacing() != CrownDrawing.CENTER_Y_DP) {
                fValueOf = Float.valueOf(fValueOf.floatValue() + 0.5f);
            }
        }
        float fFloatValue = fValueOf.floatValue();
        this.d = fFloatValue;
        return fFloatValue;
    }
}
