package com.recapai.app.ui.screens;

import a.AbstractC0329Kq;

/* JADX INFO: loaded from: classes2.dex */
public final class CropRect {
    public static final int $stable = 0;
    private final float height;
    private final float left;
    private final float top;
    private final float width;

    public CropRect(float f, float f2, float f3, float f4) {
        this.left = f;
        this.top = f2;
        this.width = f3;
        this.height = f4;
    }

    public static /* synthetic */ CropRect copy$default(CropRect cropRect, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = cropRect.left;
        }
        if ((i & 2) != 0) {
            f2 = cropRect.top;
        }
        if ((i & 4) != 0) {
            f3 = cropRect.width;
        }
        if ((i & 8) != 0) {
            f4 = cropRect.height;
        }
        return cropRect.copy(f, f2, f3, f4);
    }

    public final float component1() {
        return this.left;
    }

    public final float component2() {
        return this.top;
    }

    public final float component3() {
        return this.width;
    }

    public final float component4() {
        return this.height;
    }

    public final CropRect copy(float f, float f2, float f3, float f4) {
        return new CropRect(f, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CropRect)) {
            return false;
        }
        CropRect cropRect = (CropRect) obj;
        return Float.compare(this.left, cropRect.left) == 0 && Float.compare(this.top, cropRect.top) == 0 && Float.compare(this.width, cropRect.width) == 0 && Float.compare(this.height, cropRect.height) == 0;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getLeft() {
        return this.left;
    }

    public final float getTop() {
        return this.top;
    }

    public final float getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Float.hashCode(this.height) + AbstractC0329Kq.a(this.width, AbstractC0329Kq.a(this.top, Float.hashCode(this.left) * 31, 31), 31);
    }

    public String toString() {
        return "CropRect(left=" + this.left + ", top=" + this.top + ", width=" + this.width + ", height=" + this.height + ")";
    }
}
