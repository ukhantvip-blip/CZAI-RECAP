package a;

import android.graphics.RenderEffect;

/* JADX INFO: renamed from: a.iV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1395iV {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RenderEffect f1961a;

    public final RenderEffect a() {
        RenderEffect renderEffect = this.f1961a;
        if (renderEffect != null) {
            return renderEffect;
        }
        C1790nb c1790nb = (C1790nb) this;
        RenderEffect renderEffectA = C1471jV.f2012a.a(null, c1790nb.b, c1790nb.c, c1790nb.d);
        this.f1961a = renderEffectA;
        return renderEffectA;
    }
}
