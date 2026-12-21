package a;

import com.recapai.app.ui.theme.CrownDrawing;
import java.util.ArrayList;

/* JADX INFO: renamed from: a.lI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1614lI extends PA implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2120a;
    public final /* synthetic */ C2267th b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1614lI(C2267th c2267th, int i) {
        super(0);
        this.f2120a = i;
        this.b = c2267th;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        Object obj;
        XO xo;
        Object obj2;
        XO xo2;
        switch (this.f2120a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b.c;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj3 = arrayList.get(0);
                    float fC = ((WO) obj3).f1334a.c();
                    int iK0 = AbstractC0394Ne.k0(arrayList);
                    int i = 1;
                    if (1 <= iK0) {
                        while (true) {
                            Object obj4 = arrayList.get(i);
                            float fC2 = ((WO) obj4).f1334a.c();
                            if (Float.compare(fC, fC2) < 0) {
                                obj3 = obj4;
                                fC = fC2;
                            }
                            if (i == iK0) {
                                break;
                            }
                            i++;
                        }
                    }
                    obj = obj3;
                }
                WO wo = (WO) obj;
                return Float.valueOf((wo == null || (xo = wo.f1334a) == null) ? CrownDrawing.CENTER_Y_DP : xo.c());
            default:
                ArrayList arrayList2 = (ArrayList) this.b.c;
                if (arrayList2.isEmpty()) {
                    obj2 = null;
                } else {
                    Object obj5 = arrayList2.get(0);
                    float fA = ((WO) obj5).f1334a.a();
                    int iK1 = AbstractC0394Ne.k0(arrayList2);
                    int i2 = 1;
                    if (1 <= iK1) {
                        while (true) {
                            Object obj6 = arrayList2.get(i2);
                            float fA2 = ((WO) obj6).f1334a.a();
                            if (Float.compare(fA, fA2) < 0) {
                                obj5 = obj6;
                                fA = fA2;
                            }
                            if (i2 == iK1) {
                                break;
                            }
                            i2++;
                        }
                    }
                    obj2 = obj5;
                }
                WO wo2 = (WO) obj2;
                return Float.valueOf((wo2 == null || (xo2 = wo2.f1334a) == null) ? CrownDrawing.CENTER_Y_DP : xo2.a());
        }
    }
}
