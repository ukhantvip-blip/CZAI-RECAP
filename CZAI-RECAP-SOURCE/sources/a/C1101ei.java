package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.ei, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1101ei {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0094Bp f1781a;
    public final AbstractC2120rq b;
    public final C1000dP c;
    public final C1435j20 d;

    public C1101ei(AbstractC0094Bp abstractC0094Bp, AbstractC2120rq abstractC2120rq, float f, int i) {
        f = (i & 4) != 0 ? CrownDrawing.CENTER_Y_DP : f;
        C1435j20 c1435j20 = new C1435j20(true, X6.j);
        this.f1781a = abstractC0094Bp;
        this.b = abstractC2120rq;
        this.c = AbstractC2438vw.g0(f);
        this.d = c1435j20;
    }
}
