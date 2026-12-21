package a;

import com.recapai.app.ui.theme.CrownDrawing;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class BH extends PA implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f185a;
    public final /* synthetic */ long b;
    public final /* synthetic */ C10 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BH(float f, long j, C10 c10) {
        super(1);
        this.f185a = f;
        this.b = j;
        this.c = c10;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        C0300Jn c0300Jn = (C0300Jn) obj;
        D10 d10 = D10.f276a;
        float f = this.f185a;
        c0300Jn.f626a.put(d10, Float.valueOf(f));
        int i = (int) (this.b & 4294967295L);
        float f2 = i;
        float f3 = f / 2;
        LinkedHashMap linkedHashMap = c0300Jn.f626a;
        if (f2 > f3 && !this.c.f221a) {
            linkedHashMap.put(D10.c, Float.valueOf(f / 2.0f));
        }
        if (i != 0) {
            linkedHashMap.put(D10.b, Float.valueOf(Math.max(CrownDrawing.CENTER_Y_DP, f - f2)));
        }
        return C2258tb0.f2566a;
    }
}
