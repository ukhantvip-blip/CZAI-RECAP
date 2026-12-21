package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.Il, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0272Il implements XY {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0298Jl f575a;

    public C0272Il(C0298Jl c0298Jl) {
        this.f575a = c0298Jl;
    }

    @Override // a.XY
    public final float a(float f) {
        return Float.isNaN(f) ? CrownDrawing.CENTER_Y_DP : ((Number) this.f575a.f625a.invoke(Float.valueOf(f))).floatValue();
    }
}
