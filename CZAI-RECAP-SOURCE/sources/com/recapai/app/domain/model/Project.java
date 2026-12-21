package com.recapai.app.domain.model;

import a.AbstractC0155Dy;
import a.AbstractC2146s70;
import a.LM;
import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes.dex */
public final class Project {
    public static final int $stable = 0;
    private final long createdAt;
    private final long durationMs;
    private final String id;
    private final String name;
    private final String originalUri;

    public Project(String str, String str2, String str3, long j, long j2) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, "name");
        AbstractC0155Dy.u(str3, "originalUri");
        this.id = str;
        this.name = str2;
        this.originalUri = str3;
        this.durationMs = j;
        this.createdAt = j2;
    }

    public static /* synthetic */ Project copy$default(Project project, String str, String str2, String str3, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = project.id;
        }
        if ((i & 2) != 0) {
            str2 = project.name;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = project.originalUri;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            j = project.durationMs;
        }
        long j3 = j;
        if ((i & 16) != 0) {
            j2 = project.createdAt;
        }
        return project.copy(str, str4, str5, j3, j2);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.originalUri;
    }

    public final long component4() {
        return this.durationMs;
    }

    public final long component5() {
        return this.createdAt;
    }

    public final Project copy(String str, String str2, String str3, long j, long j2) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, "name");
        AbstractC0155Dy.u(str3, "originalUri");
        return new Project(str, str2, str3, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Project)) {
            return false;
        }
        Project project = (Project) obj;
        return AbstractC0155Dy.n(this.id, project.id) && AbstractC0155Dy.n(this.name, project.name) && AbstractC0155Dy.n(this.originalUri, project.originalUri) && this.durationMs == project.durationMs && this.createdAt == project.createdAt;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOriginalUri() {
        return this.originalUri;
    }

    public int hashCode() {
        return Long.hashCode(this.createdAt) + LM.b(AbstractC2146s70.d(AbstractC2146s70.d(this.id.hashCode() * 31, 31, this.name), 31, this.originalUri), 31, this.durationMs);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.originalUri;
        long j = this.durationMs;
        long j2 = this.createdAt;
        StringBuilder sbN = AbstractC2146s70.n("Project(id=", str, ", name=", str2, ", originalUri=");
        sbN.append(str3);
        sbN.append(", durationMs=");
        sbN.append(j);
        sbN.append(", createdAt=");
        sbN.append(j2);
        sbN.append(")");
        return sbN.toString();
    }
}
