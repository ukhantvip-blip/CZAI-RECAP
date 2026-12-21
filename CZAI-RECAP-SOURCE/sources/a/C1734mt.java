package a;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: renamed from: a.mt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1734mt extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2203a;
    public final Object b;

    public /* synthetic */ C1734mt(Object obj, int i) {
        this.f2203a = i;
        this.b = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f2203a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f2203a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.b);
                break;
        }
    }
}
