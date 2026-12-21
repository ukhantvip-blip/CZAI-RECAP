package a;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: loaded from: classes.dex */
public final class MD extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f756a;

    public MD(float f) {
        this.f756a = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        float textScaleX = textPaint.getTextScaleX() * textPaint.getTextSize();
        if (textScaleX == CrownDrawing.CENTER_Y_DP) {
            return;
        }
        textPaint.setLetterSpacing(this.f756a / textScaleX);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        float textScaleX = textPaint.getTextScaleX() * textPaint.getTextSize();
        if (textScaleX == CrownDrawing.CENTER_Y_DP) {
            return;
        }
        textPaint.setLetterSpacing(this.f756a / textScaleX);
    }
}
