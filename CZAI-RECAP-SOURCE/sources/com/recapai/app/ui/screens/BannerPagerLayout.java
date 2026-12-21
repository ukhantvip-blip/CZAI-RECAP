package com.recapai.app.ui.screens;

import a.AbstractC0329Kq;

/* JADX INFO: loaded from: classes2.dex */
public final class BannerPagerLayout {
    public static final int $stable = 0;
    private final float contentPaddingEndDp;
    private final float contentPaddingStartDp;
    private final float pageSpacingDp;
    private final boolean showDots;

    public BannerPagerLayout(float f, float f2, float f3, boolean z) {
        this.contentPaddingStartDp = f;
        this.contentPaddingEndDp = f2;
        this.pageSpacingDp = f3;
        this.showDots = z;
    }

    public static /* synthetic */ BannerPagerLayout copy$default(BannerPagerLayout bannerPagerLayout, float f, float f2, float f3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            f = bannerPagerLayout.contentPaddingStartDp;
        }
        if ((i & 2) != 0) {
            f2 = bannerPagerLayout.contentPaddingEndDp;
        }
        if ((i & 4) != 0) {
            f3 = bannerPagerLayout.pageSpacingDp;
        }
        if ((i & 8) != 0) {
            z = bannerPagerLayout.showDots;
        }
        return bannerPagerLayout.copy(f, f2, f3, z);
    }

    public final float component1() {
        return this.contentPaddingStartDp;
    }

    public final float component2() {
        return this.contentPaddingEndDp;
    }

    public final float component3() {
        return this.pageSpacingDp;
    }

    public final boolean component4() {
        return this.showDots;
    }

    public final BannerPagerLayout copy(float f, float f2, float f3, boolean z) {
        return new BannerPagerLayout(f, f2, f3, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BannerPagerLayout)) {
            return false;
        }
        BannerPagerLayout bannerPagerLayout = (BannerPagerLayout) obj;
        return Float.compare(this.contentPaddingStartDp, bannerPagerLayout.contentPaddingStartDp) == 0 && Float.compare(this.contentPaddingEndDp, bannerPagerLayout.contentPaddingEndDp) == 0 && Float.compare(this.pageSpacingDp, bannerPagerLayout.pageSpacingDp) == 0 && this.showDots == bannerPagerLayout.showDots;
    }

    public final float getContentPaddingEndDp() {
        return this.contentPaddingEndDp;
    }

    public final float getContentPaddingStartDp() {
        return this.contentPaddingStartDp;
    }

    public final float getPageSpacingDp() {
        return this.pageSpacingDp;
    }

    public final boolean getShowDots() {
        return this.showDots;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showDots) + AbstractC0329Kq.a(this.pageSpacingDp, AbstractC0329Kq.a(this.contentPaddingEndDp, Float.hashCode(this.contentPaddingStartDp) * 31, 31), 31);
    }

    public String toString() {
        return "BannerPagerLayout(contentPaddingStartDp=" + this.contentPaddingStartDp + ", contentPaddingEndDp=" + this.contentPaddingEndDp + ", pageSpacingDp=" + this.pageSpacingDp + ", showDots=" + this.showDots + ")";
    }
}
