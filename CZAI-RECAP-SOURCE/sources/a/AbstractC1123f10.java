package a;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: renamed from: a.f10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1123f10 extends AbstractC1015dc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Shader f1794a;
    public long b = C1047e20.c;

    @Override // a.AbstractC1015dc
    public final void a(float f, long j, Z5 z5) {
        Shader shaderB = this.f1794a;
        if (shaderB == null || !C1047e20.a(this.b, j)) {
            if (C1047e20.e(j)) {
                shaderB = null;
                this.f1794a = null;
                this.b = C1047e20.c;
            } else {
                shaderB = b(j);
                this.f1794a = shaderB;
                this.b = j;
            }
        }
        long jE = AbstractC2504wk.e(((Paint) z5.b).getColor());
        long j2 = C0576Ue.b;
        if (!C0576Ue.d(jE, j2)) {
            z5.h(j2);
        }
        if (!AbstractC0155Dy.n((Shader) z5.c, shaderB)) {
            z5.l(shaderB);
        }
        if (((Paint) z5.b).getAlpha() / 255.0f == f) {
            return;
        }
        z5.f(f);
    }

    public abstract Shader b(long j);
}
