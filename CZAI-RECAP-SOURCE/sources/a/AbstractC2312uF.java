package a;

import com.recapai.app.domain.render.SubtitleStyle;
import java.util.Map;

/* JADX INFO: renamed from: a.uF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2312uF extends AbstractC2401vQ implements InterfaceC2313uG {
    public boolean f;
    public boolean g;
    public final C2390vF h = new C2390vF(this, 0);

    public static void H0(ZK zk) {
        C1685mB c1685mB;
        ZK zk2 = zk.k;
        androidx.compose.ui.node.a aVar = zk2 != null ? zk2.j : null;
        androidx.compose.ui.node.a aVar2 = zk.j;
        if (!AbstractC0155Dy.n(aVar, aVar2)) {
            aVar2.B.o.w.g();
            return;
        }
        M3 m3B = aVar2.B.o.B();
        if (m3B == null || (c1685mB = ((C1997qB) m3B).w) == null) {
            return;
        }
        c1685mB.g();
    }

    public abstract int C0(C0385Mv c0385Mv);

    public abstract AbstractC2312uF D0();

    public abstract boolean E0();

    public abstract InterfaceC2235tG F0();

    public abstract long G0();

    public abstract void I0();

    @Override // a.InterfaceC2313uG
    public final InterfaceC2235tG Y(int i, int i2, Map map, InterfaceC0721Zt interfaceC0721Zt) {
        if ((i & SubtitleStyle.BG_COLOR_ARGB) == 0 && ((-16777216) & i2) == 0) {
            return new C2234tF(i, i2, map, interfaceC0721Zt, this);
        }
        throw new IllegalStateException(AbstractC0329Kq.g("Size(", i, " x ", i2, ") is out of range. Each dimension must be between 0 and 16777215.").toString());
    }

    @Override // a.AbstractC2401vQ
    public final int h0(C0385Mv c0385Mv) {
        int iC0;
        if (!E0() || (iC0 = C0(c0385Mv)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        long j = this.e;
        int i = C0725Zx.c;
        return iC0 + ((int) (j & 4294967295L));
    }

    @Override // a.InterfaceC0077Ay
    public boolean s() {
        return false;
    }
}
