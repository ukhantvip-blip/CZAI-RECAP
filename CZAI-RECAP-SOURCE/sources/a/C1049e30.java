package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.e30, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1049e30 extends AbstractC1645li {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f1741a;
    public final /* synthetic */ C1127f30 b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1049e30(C1127f30 c1127f30, InterfaceC1567ki interfaceC1567ki) {
        super(interfaceC1567ki);
        this.b = c1127f30;
    }

    @Override // a.AbstractC1632la
    public final Object invokeSuspend(Object obj) {
        this.f1741a = obj;
        this.c |= Integer.MIN_VALUE;
        return C1127f30.b(this.b, null, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, null, this);
    }
}
