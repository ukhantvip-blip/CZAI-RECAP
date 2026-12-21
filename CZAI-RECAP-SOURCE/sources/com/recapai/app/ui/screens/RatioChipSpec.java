package com.recapai.app.ui.screens;

import a.AbstractC0155Dy;
import a.AbstractC0329Kq;
import a.AbstractC1324hb;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: loaded from: classes2.dex */
final class RatioChipSpec {
    private final boolean dashed;
    private final String label;
    private final int outlineH;
    private final int outlineW;

    public RatioChipSpec(String str, int i, int i2, boolean z) {
        AbstractC0155Dy.u(str, AnnotatedPrivateKey.LABEL);
        this.label = str;
        this.outlineW = i;
        this.outlineH = i2;
        this.dashed = z;
    }

    public static /* synthetic */ RatioChipSpec copy$default(RatioChipSpec ratioChipSpec, String str, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = ratioChipSpec.label;
        }
        if ((i3 & 2) != 0) {
            i = ratioChipSpec.outlineW;
        }
        if ((i3 & 4) != 0) {
            i2 = ratioChipSpec.outlineH;
        }
        if ((i3 & 8) != 0) {
            z = ratioChipSpec.dashed;
        }
        return ratioChipSpec.copy(str, i, i2, z);
    }

    public final String component1() {
        return this.label;
    }

    public final int component2() {
        return this.outlineW;
    }

    public final int component3() {
        return this.outlineH;
    }

    public final boolean component4() {
        return this.dashed;
    }

    public final RatioChipSpec copy(String str, int i, int i2, boolean z) {
        AbstractC0155Dy.u(str, AnnotatedPrivateKey.LABEL);
        return new RatioChipSpec(str, i, i2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RatioChipSpec)) {
            return false;
        }
        RatioChipSpec ratioChipSpec = (RatioChipSpec) obj;
        return AbstractC0155Dy.n(this.label, ratioChipSpec.label) && this.outlineW == ratioChipSpec.outlineW && this.outlineH == ratioChipSpec.outlineH && this.dashed == ratioChipSpec.dashed;
    }

    public final boolean getDashed() {
        return this.dashed;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getOutlineH() {
        return this.outlineH;
    }

    public final int getOutlineW() {
        return this.outlineW;
    }

    public int hashCode() {
        return Boolean.hashCode(this.dashed) + AbstractC0329Kq.b(this.outlineH, AbstractC0329Kq.b(this.outlineW, this.label.hashCode() * 31, 31), 31);
    }

    public String toString() {
        String str = this.label;
        int i = this.outlineW;
        int i2 = this.outlineH;
        boolean z = this.dashed;
        StringBuilder sbM = AbstractC1324hb.m("RatioChipSpec(label=", i, str, ", outlineW=", ", outlineH=");
        sbM.append(i2);
        sbM.append(", dashed=");
        sbM.append(z);
        sbM.append(")");
        return sbM.toString();
    }
}
