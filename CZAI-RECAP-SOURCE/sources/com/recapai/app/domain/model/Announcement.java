package com.recapai.app.domain.model;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.AbstractC2146s70;
import a.LM;
import androidx.media3.extractor.text.ttml.TtmlNode;
import org.bouncycastle.i18n.MessageBundle;

/* JADX INFO: loaded from: classes.dex */
public final class Announcement {
    public static final int $stable = 0;
    private final String body;
    private final long createdAt;
    private final Long endsAt;
    private final String id;
    private final String imageUrl;
    private final String linkUrl;
    private final boolean read;
    private final Long startsAt;
    private final String title;

    public Announcement(String str, String str2, String str3, long j, boolean z, String str4, String str5, Long l, Long l2) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, MessageBundle.TITLE_ENTRY);
        AbstractC0155Dy.u(str3, TtmlNode.TAG_BODY);
        this.id = str;
        this.title = str2;
        this.body = str3;
        this.createdAt = j;
        this.read = z;
        this.imageUrl = str4;
        this.linkUrl = str5;
        this.startsAt = l;
        this.endsAt = l2;
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.body;
    }

    public final long component4() {
        return this.createdAt;
    }

    public final boolean component5() {
        return this.read;
    }

    public final String component6() {
        return this.imageUrl;
    }

    public final String component7() {
        return this.linkUrl;
    }

    public final Long component8() {
        return this.startsAt;
    }

    public final Long component9() {
        return this.endsAt;
    }

    public final Announcement copy(String str, String str2, String str3, long j, boolean z, String str4, String str5, Long l, Long l2) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, MessageBundle.TITLE_ENTRY);
        AbstractC0155Dy.u(str3, TtmlNode.TAG_BODY);
        return new Announcement(str, str2, str3, j, z, str4, str5, l, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Announcement)) {
            return false;
        }
        Announcement announcement = (Announcement) obj;
        return AbstractC0155Dy.n(this.id, announcement.id) && AbstractC0155Dy.n(this.title, announcement.title) && AbstractC0155Dy.n(this.body, announcement.body) && this.createdAt == announcement.createdAt && this.read == announcement.read && AbstractC0155Dy.n(this.imageUrl, announcement.imageUrl) && AbstractC0155Dy.n(this.linkUrl, announcement.linkUrl) && AbstractC0155Dy.n(this.startsAt, announcement.startsAt) && AbstractC0155Dy.n(this.endsAt, announcement.endsAt);
    }

    public final String getBody() {
        return this.body;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final Long getEndsAt() {
        return this.endsAt;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public final boolean getRead() {
        return this.read;
    }

    public final Long getStartsAt() {
        return this.startsAt;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iE = AbstractC2146s70.e(LM.b(AbstractC2146s70.d(AbstractC2146s70.d(this.id.hashCode() * 31, 31, this.title), 31, this.body), 31, this.createdAt), 31, this.read);
        String str = this.imageUrl;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.linkUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.startsAt;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.endsAt;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public final boolean isLive(long j) {
        Long l;
        Long l2 = this.startsAt;
        return (l2 == null || l2.longValue() <= j) && ((l = this.endsAt) == null || l.longValue() > j);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.title;
        String str3 = this.body;
        long j = this.createdAt;
        boolean z = this.read;
        String str4 = this.imageUrl;
        String str5 = this.linkUrl;
        Long l = this.startsAt;
        Long l2 = this.endsAt;
        StringBuilder sbN = AbstractC2146s70.n("Announcement(id=", str, ", title=", str2, ", body=");
        sbN.append(str3);
        sbN.append(", createdAt=");
        sbN.append(j);
        sbN.append(", read=");
        sbN.append(z);
        sbN.append(", imageUrl=");
        sbN.append(str4);
        sbN.append(", linkUrl=");
        sbN.append(str5);
        sbN.append(", startsAt=");
        sbN.append(l);
        sbN.append(", endsAt=");
        sbN.append(l2);
        sbN.append(")");
        return sbN.toString();
    }

    public /* synthetic */ Announcement(String str, String str2, String str3, long j, boolean z, String str4, String str5, Long l, Long l2, int i, AbstractC0949cl abstractC0949cl) {
        this(str, str2, str3, j, z, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : l, (i & 256) != 0 ? null : l2);
    }
}
