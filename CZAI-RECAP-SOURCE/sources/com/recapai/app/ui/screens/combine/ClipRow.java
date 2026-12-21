package com.recapai.app.ui.screens.combine;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.AbstractC2146s70;
import a.InterfaceC2204sw;
import a.LM;
import android.net.Uri;
import com.recapai.app.data.combine.ClipProblem;
import com.recapai.app.data.combine.ClipSignature;

/* JADX INFO: loaded from: classes2.dex */
public final class ClipRow {
    public static final int $stable = 8;
    private final long durationUs;
    private final long id;
    private final String name;
    private final ClipProblem problem;
    private final String problemText;
    private final ClipProblem readProblem;
    private final ClipSignature signature;
    private final long sizeBytes;
    private final InterfaceC2204sw thumbnail;
    private final Uri uri;

    public ClipRow(long j, Uri uri, String str, long j2, long j3, InterfaceC2204sw interfaceC2204sw, ClipSignature clipSignature, ClipProblem clipProblem, ClipProblem clipProblem2, String str2) {
        AbstractC0155Dy.u(uri, "uri");
        AbstractC0155Dy.u(str, "name");
        this.id = j;
        this.uri = uri;
        this.name = str;
        this.sizeBytes = j2;
        this.durationUs = j3;
        this.thumbnail = interfaceC2204sw;
        this.signature = clipSignature;
        this.readProblem = clipProblem;
        this.problem = clipProblem2;
        this.problemText = str2;
    }

    public final long component1() {
        return this.id;
    }

    public final String component10() {
        return this.problemText;
    }

    public final Uri component2() {
        return this.uri;
    }

    public final String component3() {
        return this.name;
    }

    public final long component4() {
        return this.sizeBytes;
    }

    public final long component5() {
        return this.durationUs;
    }

    public final InterfaceC2204sw component6() {
        return this.thumbnail;
    }

    public final ClipSignature component7() {
        return this.signature;
    }

    public final ClipProblem component8() {
        return this.readProblem;
    }

    public final ClipProblem component9() {
        return this.problem;
    }

    public final ClipRow copy(long j, Uri uri, String str, long j2, long j3, InterfaceC2204sw interfaceC2204sw, ClipSignature clipSignature, ClipProblem clipProblem, ClipProblem clipProblem2, String str2) {
        AbstractC0155Dy.u(uri, "uri");
        AbstractC0155Dy.u(str, "name");
        return new ClipRow(j, uri, str, j2, j3, interfaceC2204sw, clipSignature, clipProblem, clipProblem2, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClipRow)) {
            return false;
        }
        ClipRow clipRow = (ClipRow) obj;
        return this.id == clipRow.id && AbstractC0155Dy.n(this.uri, clipRow.uri) && AbstractC0155Dy.n(this.name, clipRow.name) && this.sizeBytes == clipRow.sizeBytes && this.durationUs == clipRow.durationUs && AbstractC0155Dy.n(this.thumbnail, clipRow.thumbnail) && AbstractC0155Dy.n(this.signature, clipRow.signature) && this.readProblem == clipRow.readProblem && this.problem == clipRow.problem && AbstractC0155Dy.n(this.problemText, clipRow.problemText);
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final ClipProblem getProblem() {
        return this.problem;
    }

    public final String getProblemText() {
        return this.problemText;
    }

    public final ClipProblem getReadProblem() {
        return this.readProblem;
    }

    public final ClipSignature getSignature() {
        return this.signature;
    }

    public final long getSizeBytes() {
        return this.sizeBytes;
    }

    public final InterfaceC2204sw getThumbnail() {
        return this.thumbnail;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public int hashCode() {
        int iB = LM.b(LM.b(AbstractC2146s70.d((this.uri.hashCode() + (Long.hashCode(this.id) * 31)) * 31, 31, this.name), 31, this.sizeBytes), 31, this.durationUs);
        InterfaceC2204sw interfaceC2204sw = this.thumbnail;
        int iHashCode = (iB + (interfaceC2204sw == null ? 0 : interfaceC2204sw.hashCode())) * 31;
        ClipSignature clipSignature = this.signature;
        int iHashCode2 = (iHashCode + (clipSignature == null ? 0 : clipSignature.hashCode())) * 31;
        ClipProblem clipProblem = this.readProblem;
        int iHashCode3 = (iHashCode2 + (clipProblem == null ? 0 : clipProblem.hashCode())) * 31;
        ClipProblem clipProblem2 = this.problem;
        int iHashCode4 = (iHashCode3 + (clipProblem2 == null ? 0 : clipProblem2.hashCode())) * 31;
        String str = this.problemText;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        long j = this.id;
        Uri uri = this.uri;
        String str = this.name;
        long j2 = this.sizeBytes;
        long j3 = this.durationUs;
        InterfaceC2204sw interfaceC2204sw = this.thumbnail;
        ClipSignature clipSignature = this.signature;
        ClipProblem clipProblem = this.readProblem;
        ClipProblem clipProblem2 = this.problem;
        String str2 = this.problemText;
        StringBuilder sb = new StringBuilder("ClipRow(id=");
        sb.append(j);
        sb.append(", uri=");
        sb.append(uri);
        sb.append(", name=");
        sb.append(str);
        sb.append(", sizeBytes=");
        sb.append(j2);
        LM.A(sb, ", durationUs=", j3, ", thumbnail=");
        sb.append(interfaceC2204sw);
        sb.append(", signature=");
        sb.append(clipSignature);
        sb.append(", readProblem=");
        sb.append(clipProblem);
        sb.append(", problem=");
        sb.append(clipProblem2);
        sb.append(", problemText=");
        return AbstractC2146s70.m(sb, str2, ")");
    }

    public /* synthetic */ ClipRow(long j, Uri uri, String str, long j2, long j3, InterfaceC2204sw interfaceC2204sw, ClipSignature clipSignature, ClipProblem clipProblem, ClipProblem clipProblem2, String str2, int i, AbstractC0949cl abstractC0949cl) {
        this(j, uri, str, j2, j3, interfaceC2204sw, clipSignature, clipProblem, (i & 256) != 0 ? null : clipProblem2, (i & 512) != 0 ? null : str2);
    }
}
