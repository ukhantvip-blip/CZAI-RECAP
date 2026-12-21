package a;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: loaded from: classes.dex */
public final class XZ {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FH f1395a;
    public final boolean b;
    public final androidx.compose.ui.node.a c;
    public final SZ d;
    public boolean e;
    public XZ f;
    public final int g;

    public XZ(FH fh, boolean z, androidx.compose.ui.node.a aVar, SZ sz) {
        this.f1395a = fh;
        this.b = z;
        this.c = aVar;
        this.d = sz;
        this.g = aVar.b;
    }

    public final XZ a(C1397iX c1397iX, InterfaceC0721Zt interfaceC0721Zt) {
        SZ sz = new SZ();
        sz.b = false;
        sz.c = false;
        interfaceC0721Zt.invoke(sz);
        XZ xz = new XZ(new WZ(interfaceC0721Zt), false, new androidx.compose.ui.node.a(true, this.g + (c1397iX != null ? Http2Connection.DEGRADED_PONG_TIMEOUT_NS : 2000000000)), sz);
        xz.e = true;
        xz.f = this;
        return xz;
    }

    public final void b(androidx.compose.ui.node.a aVar, ArrayList arrayList) {
        C1149fJ c1149fJS = aVar.s();
        int i = c1149fJS.c;
        if (i > 0) {
            Object[] objArr = c1149fJS.f1812a;
            int i2 = 0;
            do {
                androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) objArr[i2];
                if (aVar2.C()) {
                    if (aVar2.z.d(8)) {
                        arrayList.add(AbstractC2438vw.f(aVar2, this.b));
                    } else {
                        b(aVar2, arrayList);
                    }
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final ZK c() {
        if (this.e) {
            XZ xzI = i();
            if (xzI != null) {
                return xzI.c();
            }
            return null;
        }
        InterfaceC0557Tl interfaceC0557TlU = AbstractC2438vw.U(this.c);
        if (interfaceC0557TlU == null) {
            interfaceC0557TlU = this.f1395a;
        }
        return Cf0.a0(interfaceC0557TlU, 8);
    }

    public final void d(List list) {
        List listM = m(false);
        int size = listM.size();
        for (int i = 0; i < size; i++) {
            XZ xz = (XZ) listM.get(i);
            if (xz.j()) {
                list.add(xz);
            } else if (!xz.d.c) {
                xz.d(list);
            }
        }
    }

    public final C1470jU e() {
        ZK zkC = c();
        if (zkC != null) {
            if (!zkC.V0().n) {
                zkC = null;
            }
            if (zkC != null) {
                return AbstractC0569Tx.v(zkC).y(zkC, true);
            }
        }
        return C1470jU.e;
    }

    public final C1470jU f() {
        ZK zkC = c();
        if (zkC != null) {
            if (!zkC.V0().n) {
                zkC = null;
            }
            if (zkC != null) {
                return AbstractC0569Tx.o(zkC);
            }
        }
        return C1470jU.e;
    }

    public final List g(boolean z, boolean z2) {
        if (!z && this.d.c) {
            return C1186fp.f1835a;
        }
        if (!j()) {
            return m(z2);
        }
        ArrayList arrayList = new ArrayList();
        d(arrayList);
        return arrayList;
    }

    public final SZ h() {
        boolean zJ = j();
        SZ sz = this.d;
        if (!zJ) {
            return sz;
        }
        sz.getClass();
        SZ sz2 = new SZ();
        sz2.b = sz.b;
        sz2.c = sz.c;
        sz2.f1114a.putAll(sz.f1114a);
        l(sz2);
        return sz2;
    }

    public final XZ i() {
        androidx.compose.ui.node.a aVarQ;
        XZ xz = this.f;
        if (xz != null) {
            return xz;
        }
        androidx.compose.ui.node.a aVar = this.c;
        boolean z = this.b;
        if (!z) {
            aVarQ = null;
            break;
        }
        aVarQ = aVar.q();
        while (true) {
            if (aVarQ == null) {
                aVarQ = null;
                break;
            }
            SZ szN = aVarQ.n();
            boolean z2 = false;
            if (szN != null && szN.b) {
                z2 = true;
            }
            if (z2) {
                break;
            }
            aVarQ = aVarQ.q();
        }
        if (aVarQ == null) {
            androidx.compose.ui.node.a aVarQ2 = aVar.q();
            while (true) {
                if (aVarQ2 == null) {
                    aVarQ = null;
                    break;
                }
                if (aVarQ2.z.d(8)) {
                    aVarQ = aVarQ2;
                    break;
                }
                aVarQ2 = aVarQ2.q();
            }
        }
        if (aVarQ == null) {
            return null;
        }
        return AbstractC2438vw.f(aVarQ, z);
    }

    public final boolean j() {
        return this.b && this.d.b;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0038  */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    public final boolean k() {
        if (this.e || !g(false, true).isEmpty()) {
            return false;
        }
        androidx.compose.ui.node.a aVarQ = this.c.q();
        while (aVarQ != null) {
            SZ szN = aVarQ.n();
            if (Boolean.valueOf(szN != null && szN.b).booleanValue()) {
                if (aVarQ == null) {
                    return true;
                }
                return false;
            }
            aVarQ = aVarQ.q();
        }
        aVarQ = null;
        if (aVarQ == null) {
            return true;
        }
        return false;
    }

    public final void l(SZ sz) {
        if (this.d.c) {
            return;
        }
        List listM = m(false);
        int size = listM.size();
        for (int i = 0; i < size; i++) {
            XZ xz = (XZ) listM.get(i);
            if (!xz.j()) {
                for (Map.Entry entry : xz.d.f1114a.entrySet()) {
                    C1043e00 c1043e00 = (C1043e00) entry.getKey();
                    Object value = entry.getValue();
                    LinkedHashMap linkedHashMap = sz.f1114a;
                    Object obj = linkedHashMap.get(c1043e00);
                    AbstractC0155Dy.s(c1043e00, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                    Object objInvoke = c1043e00.b.invoke(obj, value);
                    if (objInvoke != null) {
                        linkedHashMap.put(c1043e00, objInvoke);
                    }
                }
                xz.l(sz);
            }
        }
    }

    public final List m(boolean z) {
        if (this.e) {
            return C1186fp.f1835a;
        }
        ArrayList arrayList = new ArrayList();
        b(this.c, arrayList);
        if (z) {
            C1043e00 c1043e00 = C0809b00.s;
            SZ sz = this.d;
            C1397iX c1397iX = (C1397iX) AbstractC0569Tx.C(sz, c1043e00);
            if (c1397iX != null && sz.b && (!arrayList.isEmpty())) {
                arrayList.add(a(c1397iX, new FO(c1397iX, 9)));
            }
            C1043e00 c1043e01 = C0809b00.f1578a;
            LinkedHashMap linkedHashMap = sz.f1114a;
            if (linkedHashMap.containsKey(c1043e01) && (!arrayList.isEmpty()) && sz.b) {
                Object obj = linkedHashMap.get(c1043e01);
                if (obj == null) {
                    obj = null;
                }
                List list = (List) obj;
                String str = list != null ? (String) AbstractC0368Me.K0(list) : null;
                if (str != null) {
                    arrayList.add(0, a(null, new C2139s4(str, 6)));
                }
            }
        }
        return arrayList;
    }
}
