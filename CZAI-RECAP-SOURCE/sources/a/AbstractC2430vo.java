package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.vo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2430vo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2191sj f2692a = new C2191sj(0.4f, CrownDrawing.CENTER_Y_DP, 0.2f);
    public static final C2191sj b = new C2191sj(CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, 0.2f);
    public static final C2191sj c = new C2191sj(0.4f, CrownDrawing.CENTER_Y_DP, 1.0f);
    public static final C2274to d = new InterfaceC2196so() { // from class: a.to

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f2580a = 1;

        @Override // a.InterfaceC2196so
        public final float a(float f) {
            float f2;
            float f3;
            switch (this.f2580a) {
                case 0:
                    if (f < 0.36363637f) {
                        return 7.5625f * f * f;
                    }
                    if (f < 0.72727275f) {
                        float f4 = f - 0.54545456f;
                        f2 = 7.5625f * f4 * f4;
                        f3 = 0.75f;
                    } else if (f < 0.90909094f) {
                        float f5 = f - 0.8181818f;
                        f2 = 7.5625f * f5 * f5;
                        f3 = 0.9375f;
                    } else {
                        float f6 = f - 0.95454544f;
                        f2 = 7.5625f * f6 * f6;
                        f3 = 0.984375f;
                    }
                    return f2 + f3;
                default:
                    return f;
            }
        }
    };
}
