package com.recapai.app.ui.screens.support;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.AbstractC2146s70;
import a.C0576Ue;
import a.J7;
import a.LM;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class SupportWallet {
    public static final int $stable = 8;
    private final String accountName;
    private final String accountNumber;
    private final boolean hasQr;
    private final String id;
    private final long logoBackground;
    private final List<String> logoLines;
    private final long logoTextColor;
    private final String name;

    public /* synthetic */ SupportWallet(String str, String str2, List list, long j, long j2, String str3, String str4, boolean z, AbstractC0949cl abstractC0949cl) {
        this(str, str2, list, j, j2, str3, str4, z);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final List<String> component3() {
        return this.logoLines;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name */
    public final long m335component40d7_KjU() {
        return this.logoBackground;
    }

    /* JADX INFO: renamed from: component5-0d7_KjU, reason: not valid java name */
    public final long m336component50d7_KjU() {
        return this.logoTextColor;
    }

    public final String component6() {
        return this.accountName;
    }

    public final String component7() {
        return this.accountNumber;
    }

    public final boolean component8() {
        return this.hasQr;
    }

    /* JADX INFO: renamed from: copy-jA1GFJw, reason: not valid java name */
    public final SupportWallet m337copyjA1GFJw(String str, String str2, List<String> list, long j, long j2, String str3, String str4, boolean z) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, "name");
        AbstractC0155Dy.u(list, "logoLines");
        AbstractC0155Dy.u(str3, "accountName");
        AbstractC0155Dy.u(str4, "accountNumber");
        return new SupportWallet(str, str2, list, j, j2, str3, str4, z, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportWallet)) {
            return false;
        }
        SupportWallet supportWallet = (SupportWallet) obj;
        return AbstractC0155Dy.n(this.id, supportWallet.id) && AbstractC0155Dy.n(this.name, supportWallet.name) && AbstractC0155Dy.n(this.logoLines, supportWallet.logoLines) && C0576Ue.d(this.logoBackground, supportWallet.logoBackground) && C0576Ue.d(this.logoTextColor, supportWallet.logoTextColor) && AbstractC0155Dy.n(this.accountName, supportWallet.accountName) && AbstractC0155Dy.n(this.accountNumber, supportWallet.accountNumber) && this.hasQr == supportWallet.hasQr;
    }

    public final String getAccountName() {
        return this.accountName;
    }

    public final String getAccountNumber() {
        return this.accountNumber;
    }

    public final boolean getHasQr() {
        return this.hasQr;
    }

    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: getLogoBackground-0d7_KjU, reason: not valid java name */
    public final long m338getLogoBackground0d7_KjU() {
        return this.logoBackground;
    }

    public final List<String> getLogoLines() {
        return this.logoLines;
    }

    /* JADX INFO: renamed from: getLogoTextColor-0d7_KjU, reason: not valid java name */
    public final long m339getLogoTextColor0d7_KjU() {
        return this.logoTextColor;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iC = LM.c(this.logoLines, AbstractC2146s70.d(this.id.hashCode() * 31, 31, this.name), 31);
        long j = this.logoBackground;
        int i = C0576Ue.h;
        return Boolean.hashCode(this.hasQr) + AbstractC2146s70.d(AbstractC2146s70.d(LM.b(LM.b(iC, 31, j), 31, this.logoTextColor), 31, this.accountName), 31, this.accountNumber);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        List<String> list = this.logoLines;
        String strJ = C0576Ue.j(this.logoBackground);
        String strJ2 = C0576Ue.j(this.logoTextColor);
        String str3 = this.accountName;
        String str4 = this.accountNumber;
        boolean z = this.hasQr;
        StringBuilder sbN = AbstractC2146s70.n("SupportWallet(id=", str, ", name=", str2, ", logoLines=");
        sbN.append(list);
        sbN.append(", logoBackground=");
        sbN.append(strJ);
        sbN.append(", logoTextColor=");
        J7.B(sbN, strJ2, ", accountName=", str3, ", accountNumber=");
        sbN.append(str4);
        sbN.append(", hasQr=");
        sbN.append(z);
        sbN.append(")");
        return sbN.toString();
    }

    private SupportWallet(String str, String str2, List<String> list, long j, long j2, String str3, String str4, boolean z) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, "name");
        AbstractC0155Dy.u(list, "logoLines");
        AbstractC0155Dy.u(str3, "accountName");
        AbstractC0155Dy.u(str4, "accountNumber");
        this.id = str;
        this.name = str2;
        this.logoLines = list;
        this.logoBackground = j;
        this.logoTextColor = j2;
        this.accountName = str3;
        this.accountNumber = str4;
        this.hasQr = z;
    }

    public /* synthetic */ SupportWallet(String str, String str2, List list, long j, long j2, String str3, String str4, boolean z, int i, AbstractC0949cl abstractC0949cl) {
        this(str, str2, list, j, j2, str3, str4, (i & 128) != 0 ? false : z, null);
    }
}
