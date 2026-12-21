package a;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import com.recapai.app.domain.render.SubtitleStyle;

/* JADX INFO: loaded from: classes.dex */
public final class Hb0 extends RippleDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f518a;
    public C0576Ue b;
    public Integer c;
    public boolean d;

    public Hb0(boolean z) {
        super(ColorStateList.valueOf(SubtitleStyle.BG_COLOR_ARGB), null, z ? new ColorDrawable(-1) : null);
        this.f518a = z;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.f518a) {
            this.d = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.d = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.d;
    }
}
