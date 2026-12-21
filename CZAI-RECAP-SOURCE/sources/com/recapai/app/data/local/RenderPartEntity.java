package com.recapai.app.data.local;

import a.AbstractC0155Dy;
import a.AbstractC0329Kq;
import a.AbstractC1324hb;
import a.AbstractC2146s70;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.recapai.app.ui.navigation.Routes;

/* JADX INFO: loaded from: classes.dex */
public final class RenderPartEntity {
    public static final int $stable = 0;
    private final String filePath;
    private final String fingerprint;
    private final int frameCount;
    private final String id;
    private final String projectId;
    private final int segmentIndex;

    public RenderPartEntity(String str, String str2, int i, String str3, String str4, int i2) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str3, "fingerprint");
        AbstractC0155Dy.u(str4, "filePath");
        this.id = str;
        this.projectId = str2;
        this.segmentIndex = i;
        this.fingerprint = str3;
        this.filePath = str4;
        this.frameCount = i2;
    }

    public static /* synthetic */ RenderPartEntity copy$default(RenderPartEntity renderPartEntity, String str, String str2, int i, String str3, String str4, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = renderPartEntity.id;
        }
        if ((i3 & 2) != 0) {
            str2 = renderPartEntity.projectId;
        }
        String str5 = str2;
        if ((i3 & 4) != 0) {
            i = renderPartEntity.segmentIndex;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            str3 = renderPartEntity.fingerprint;
        }
        String str6 = str3;
        if ((i3 & 16) != 0) {
            str4 = renderPartEntity.filePath;
        }
        String str7 = str4;
        if ((i3 & 32) != 0) {
            i2 = renderPartEntity.frameCount;
        }
        return renderPartEntity.copy(str, str5, i4, str6, str7, i2);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.projectId;
    }

    public final int component3() {
        return this.segmentIndex;
    }

    public final String component4() {
        return this.fingerprint;
    }

    public final String component5() {
        return this.filePath;
    }

    public final int component6() {
        return this.frameCount;
    }

    public final RenderPartEntity copy(String str, String str2, int i, String str3, String str4, int i2) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str3, "fingerprint");
        AbstractC0155Dy.u(str4, "filePath");
        return new RenderPartEntity(str, str2, i, str3, str4, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RenderPartEntity)) {
            return false;
        }
        RenderPartEntity renderPartEntity = (RenderPartEntity) obj;
        return AbstractC0155Dy.n(this.id, renderPartEntity.id) && AbstractC0155Dy.n(this.projectId, renderPartEntity.projectId) && this.segmentIndex == renderPartEntity.segmentIndex && AbstractC0155Dy.n(this.fingerprint, renderPartEntity.fingerprint) && AbstractC0155Dy.n(this.filePath, renderPartEntity.filePath) && this.frameCount == renderPartEntity.frameCount;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getFingerprint() {
        return this.fingerprint;
    }

    public final int getFrameCount() {
        return this.frameCount;
    }

    public final String getId() {
        return this.id;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final int getSegmentIndex() {
        return this.segmentIndex;
    }

    public int hashCode() {
        return Integer.hashCode(this.frameCount) + AbstractC2146s70.d(AbstractC2146s70.d(AbstractC0329Kq.b(this.segmentIndex, AbstractC2146s70.d(this.id.hashCode() * 31, 31, this.projectId), 31), 31, this.fingerprint), 31, this.filePath);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.projectId;
        int i = this.segmentIndex;
        String str3 = this.fingerprint;
        String str4 = this.filePath;
        int i2 = this.frameCount;
        StringBuilder sbN = AbstractC2146s70.n("RenderPartEntity(id=", str, ", projectId=", str2, ", segmentIndex=");
        AbstractC1324hb.x(sbN, i, ", fingerprint=", str3, ", filePath=");
        sbN.append(str4);
        sbN.append(", frameCount=");
        sbN.append(i2);
        sbN.append(")");
        return sbN.toString();
    }
}
