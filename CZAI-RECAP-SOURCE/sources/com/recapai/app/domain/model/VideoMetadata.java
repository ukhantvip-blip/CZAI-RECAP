package com.recapai.app.domain.model;

import a.AbstractC0155Dy;
import a.AbstractC0329Kq;
import a.AbstractC0949cl;
import a.AbstractC2146s70;
import a.LM;
import a.TO;

/* JADX INFO: loaded from: classes.dex */
public final class VideoMetadata {
    public static final int $stable = 0;
    private final long durationMs;
    private final DurationSource durationSource;
    private final String format;
    private final Float fps;
    private final boolean hasAudio;
    private final int height;
    private final int rotation;
    private final long sizeBytes;
    private final int width;

    public VideoMetadata(long j, int i, int i2, Float f, boolean z, String str, long j2, int i3, DurationSource durationSource) {
        AbstractC0155Dy.u(str, "format");
        AbstractC0155Dy.u(durationSource, "durationSource");
        this.durationMs = j;
        this.width = i;
        this.height = i2;
        this.fps = f;
        this.hasAudio = z;
        this.format = str;
        this.sizeBytes = j2;
        this.rotation = i3;
        this.durationSource = durationSource;
    }

    public final long component1() {
        return this.durationMs;
    }

    public final int component2() {
        return this.width;
    }

    public final int component3() {
        return this.height;
    }

    public final Float component4() {
        return this.fps;
    }

    public final boolean component5() {
        return this.hasAudio;
    }

    public final String component6() {
        return this.format;
    }

    public final long component7() {
        return this.sizeBytes;
    }

    public final int component8() {
        return this.rotation;
    }

    public final DurationSource component9() {
        return this.durationSource;
    }

    public final VideoMetadata copy(long j, int i, int i2, Float f, boolean z, String str, long j2, int i3, DurationSource durationSource) {
        AbstractC0155Dy.u(str, "format");
        AbstractC0155Dy.u(durationSource, "durationSource");
        return new VideoMetadata(j, i, i2, f, z, str, j2, i3, durationSource);
    }

    public final TO displayDims() {
        int i = this.rotation;
        return (i == 90 || i == 270) ? new TO(Integer.valueOf(this.height), Integer.valueOf(this.width)) : new TO(Integer.valueOf(this.width), Integer.valueOf(this.height));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoMetadata)) {
            return false;
        }
        VideoMetadata videoMetadata = (VideoMetadata) obj;
        return this.durationMs == videoMetadata.durationMs && this.width == videoMetadata.width && this.height == videoMetadata.height && AbstractC0155Dy.n(this.fps, videoMetadata.fps) && this.hasAudio == videoMetadata.hasAudio && AbstractC0155Dy.n(this.format, videoMetadata.format) && this.sizeBytes == videoMetadata.sizeBytes && this.rotation == videoMetadata.rotation && this.durationSource == videoMetadata.durationSource;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final DurationSource getDurationSource() {
        return this.durationSource;
    }

    public final String getFormat() {
        return this.format;
    }

    public final Float getFps() {
        return this.fps;
    }

    public final boolean getHasAudio() {
        return this.hasAudio;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getRotation() {
        return this.rotation;
    }

    public final long getSizeBytes() {
        return this.sizeBytes;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iB = AbstractC0329Kq.b(this.height, AbstractC0329Kq.b(this.width, Long.hashCode(this.durationMs) * 31, 31), 31);
        Float f = this.fps;
        return this.durationSource.hashCode() + AbstractC0329Kq.b(this.rotation, LM.b(AbstractC2146s70.d(AbstractC2146s70.e((iB + (f == null ? 0 : f.hashCode())) * 31, 31, this.hasAudio), 31, this.format), 31, this.sizeBytes), 31);
    }

    public String toString() {
        long j = this.durationMs;
        int i = this.width;
        int i2 = this.height;
        Float f = this.fps;
        boolean z = this.hasAudio;
        String str = this.format;
        long j2 = this.sizeBytes;
        int i3 = this.rotation;
        DurationSource durationSource = this.durationSource;
        StringBuilder sb = new StringBuilder("VideoMetadata(durationMs=");
        sb.append(j);
        sb.append(", width=");
        sb.append(i);
        sb.append(", height=");
        sb.append(i2);
        sb.append(", fps=");
        sb.append(f);
        sb.append(", hasAudio=");
        sb.append(z);
        sb.append(", format=");
        sb.append(str);
        LM.A(sb, ", sizeBytes=", j2, ", rotation=");
        sb.append(i3);
        sb.append(", durationSource=");
        sb.append(durationSource);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ VideoMetadata(long j, int i, int i2, Float f, boolean z, String str, long j2, int i3, DurationSource durationSource, int i4, AbstractC0949cl abstractC0949cl) {
        this(j, i, i2, f, z, str, (i4 & 64) != 0 ? 0L : j2, (i4 & 128) != 0 ? 0 : i3, (i4 & 256) != 0 ? DurationSource.NONE : durationSource);
    }
}
