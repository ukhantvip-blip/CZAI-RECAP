package com.recapai.app.data.media;

import a.AbstractC0155Dy;
import a.AbstractC0329Kq;
import a.AbstractC0368Me;
import a.AbstractC0523Sd;
import a.AbstractC0949cl;
import a.AbstractC1060e9;
import a.AbstractC1324hb;
import a.AbstractC1421ir;
import a.AbstractC2146s70;
import a.AbstractC2205sx;
import a.AbstractC2298u50;
import a.C2033qg;
import a.InterfaceC0172Ep;
import a.InterfaceC0721Zt;
import a.J7;
import a.LM;
import a.TO;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.view.Surface;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.DtsUtil;
import androidx.media3.extractor.MpegAudioUtil;
import com.recapai.app.data.ApiTranslationConfig;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Mp3SilenceTrimmer {
    public static final int KEEP_LEAD_MS = 50;
    public static final int KEEP_LEAD_MS_OFF = 20;
    public static final int KEEP_TAIL_MS = 200;
    public static final int KEEP_TAIL_MS_OFF = 20;
    public static final int MAX_EDGE_KEEP_MS = 300;
    private static final int SAMPLE_RATE = 24000;
    private static final double THRESHOLD_DB = -50.0d;
    private static final int WINDOW_MS = 10;
    public static final Mp3SilenceTrimmer INSTANCE = new Mp3SilenceTrimmer();
    private static final double THRESHOLD_LINEAR = Math.pow(10.0d, -2.5d);
    private static final int[] BITRATES_MPEG1_L3 = {0, AudioExtractorKt.GROQ_MIN_BITRATE_BPS, MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND, 48000, 56000, RefAudioCompressorKt.REF_COMPRESS_BITRATE_BPS, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, AudioExtractorKt.ASSEMBLYAI_AUDIO_BITRATE_BPS, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, 256000, 320000, 0};
    private static final int[] BITRATES_MPEG2_L3 = {0, 8000, 16000, 24000, AudioExtractorKt.GROQ_MIN_BITRATE_BPS, MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND, 48000, 56000, RefAudioCompressorKt.REF_COMPRESS_BITRATE_BPS, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, AudioExtractorKt.ASSEMBLYAI_AUDIO_BITRATE_BPS, 144000, 160000, 0};
    private static final int[][] SAMPLE_RATES = {new int[]{11025, 12000, 8000, 0}, new int[]{0, 0, 0, 0}, new int[]{22050, 24000, 16000, 0}, new int[]{44100, 48000, AudioExtractorKt.GROQ_MIN_BITRATE_BPS, 0}};
    public static final int $stable = 8;

    public interface DecodedClip {

        public static final class Failed implements DecodedClip {
            public static final int $stable = 0;
            private final String reason;

            public Failed(String str) {
                AbstractC0155Dy.u(str, "reason");
                this.reason = str;
            }

            public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failed.reason;
                }
                return failed.copy(str);
            }

            public final String component1() {
                return this.reason;
            }

            public final Failed copy(String str) {
                AbstractC0155Dy.u(str, "reason");
                return new Failed(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Failed) && AbstractC0155Dy.n(this.reason, ((Failed) obj).reason);
            }

            public final String getReason() {
                return this.reason;
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return LM.o("Failed(reason=", this.reason, ")");
            }
        }

        public static final class Ready implements DecodedClip {
            public static final int $stable = 8;
            private final int encoderDelay;
            private final ParsedMp3 parsed;
            private final short[] pcm;

            public Ready(short[] sArr, ParsedMp3 parsedMp3, int i) {
                AbstractC0155Dy.u(sArr, "pcm");
                AbstractC0155Dy.u(parsedMp3, "parsed");
                this.pcm = sArr;
                this.parsed = parsedMp3;
                this.encoderDelay = i;
            }

            public static /* synthetic */ Ready copy$default(Ready ready, short[] sArr, ParsedMp3 parsedMp3, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    sArr = ready.pcm;
                }
                if ((i2 & 2) != 0) {
                    parsedMp3 = ready.parsed;
                }
                if ((i2 & 4) != 0) {
                    i = ready.encoderDelay;
                }
                return ready.copy(sArr, parsedMp3, i);
            }

            public final short[] component1() {
                return this.pcm;
            }

            public final ParsedMp3 component2() {
                return this.parsed;
            }

            public final int component3() {
                return this.encoderDelay;
            }

            public final Ready copy(short[] sArr, ParsedMp3 parsedMp3, int i) {
                AbstractC0155Dy.u(sArr, "pcm");
                AbstractC0155Dy.u(parsedMp3, "parsed");
                return new Ready(sArr, parsedMp3, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Ready)) {
                    return false;
                }
                Ready ready = (Ready) obj;
                return AbstractC0155Dy.n(this.pcm, ready.pcm) && AbstractC0155Dy.n(this.parsed, ready.parsed) && this.encoderDelay == ready.encoderDelay;
            }

            public final int getEncoderDelay() {
                return this.encoderDelay;
            }

            public final ParsedMp3 getParsed() {
                return this.parsed;
            }

            public final short[] getPcm() {
                return this.pcm;
            }

            public int hashCode() {
                return Integer.hashCode(this.encoderDelay) + ((this.parsed.hashCode() + (Arrays.hashCode(this.pcm) * 31)) * 31);
            }

            public String toString() {
                String string = Arrays.toString(this.pcm);
                ParsedMp3 parsedMp3 = this.parsed;
                int i = this.encoderDelay;
                StringBuilder sb = new StringBuilder("Ready(pcm=");
                sb.append(string);
                sb.append(", parsed=");
                sb.append(parsedMp3);
                sb.append(", encoderDelay=");
                return J7.n(sb, i, ")");
            }
        }
    }

    public static final class TrimCut {
        public static final int $stable = 0;
        public static final Companion Companion = new Companion(null);
        private final int endByte;
        private final int id3Length;
        private final int keptLeadMs;
        private final int keptTailMs;
        private final long maxInternalGapMs;
        private final TrimOutcome outcome;
        private final long rawDurationMs;
        private final String reason;
        private final int resultBytes;
        private final boolean silent;
        private final int startByte;
        private final boolean untrimmed;

        public static final class Companion {
            private Companion() {
            }

            public final TrimCut untrimmedBeforeDecode(String str, int i) {
                AbstractC0155Dy.u(str, "reason");
                return new TrimCut(-1, -1, 0, true, false, TrimOutcome.UNTRIMMED, str, 0L, i, -1, -1, 0L);
            }

            public /* synthetic */ Companion(AbstractC0949cl abstractC0949cl) {
                this();
            }
        }

        public TrimCut(int i, int i2, int i3, boolean z, boolean z2, TrimOutcome trimOutcome, String str, long j, int i4, int i5, int i6, long j2) {
            AbstractC0155Dy.u(trimOutcome, "outcome");
            AbstractC0155Dy.u(str, "reason");
            this.startByte = i;
            this.endByte = i2;
            this.id3Length = i3;
            this.untrimmed = z;
            this.silent = z2;
            this.outcome = trimOutcome;
            this.reason = str;
            this.rawDurationMs = j;
            this.resultBytes = i4;
            this.keptLeadMs = i5;
            this.keptTailMs = i6;
            this.maxInternalGapMs = j2;
        }

        public final int component1() {
            return this.startByte;
        }

        public final int component10() {
            return this.keptLeadMs;
        }

        public final int component11() {
            return this.keptTailMs;
        }

        public final long component12() {
            return this.maxInternalGapMs;
        }

        public final int component2() {
            return this.endByte;
        }

        public final int component3() {
            return this.id3Length;
        }

        public final boolean component4() {
            return this.untrimmed;
        }

        public final boolean component5() {
            return this.silent;
        }

        public final TrimOutcome component6() {
            return this.outcome;
        }

        public final String component7() {
            return this.reason;
        }

        public final long component8() {
            return this.rawDurationMs;
        }

        public final int component9() {
            return this.resultBytes;
        }

        public final TrimCut copy(int i, int i2, int i3, boolean z, boolean z2, TrimOutcome trimOutcome, String str, long j, int i4, int i5, int i6, long j2) {
            AbstractC0155Dy.u(trimOutcome, "outcome");
            AbstractC0155Dy.u(str, "reason");
            return new TrimCut(i, i2, i3, z, z2, trimOutcome, str, j, i4, i5, i6, j2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TrimCut)) {
                return false;
            }
            TrimCut trimCut = (TrimCut) obj;
            return this.startByte == trimCut.startByte && this.endByte == trimCut.endByte && this.id3Length == trimCut.id3Length && this.untrimmed == trimCut.untrimmed && this.silent == trimCut.silent && this.outcome == trimCut.outcome && AbstractC0155Dy.n(this.reason, trimCut.reason) && this.rawDurationMs == trimCut.rawDurationMs && this.resultBytes == trimCut.resultBytes && this.keptLeadMs == trimCut.keptLeadMs && this.keptTailMs == trimCut.keptTailMs && this.maxInternalGapMs == trimCut.maxInternalGapMs;
        }

        public final int getEndByte() {
            return this.endByte;
        }

        public final int getId3Length() {
            return this.id3Length;
        }

        public final int getKeptLeadMs() {
            return this.keptLeadMs;
        }

        public final int getKeptTailMs() {
            return this.keptTailMs;
        }

        public final long getMaxInternalGapMs() {
            return this.maxInternalGapMs;
        }

        public final TrimOutcome getOutcome() {
            return this.outcome;
        }

        public final long getRawDurationMs() {
            return this.rawDurationMs;
        }

        public final String getReason() {
            return this.reason;
        }

        public final int getResultBytes() {
            return this.resultBytes;
        }

        public final boolean getSilent() {
            return this.silent;
        }

        public final int getStartByte() {
            return this.startByte;
        }

        public final boolean getUntrimmed() {
            return this.untrimmed;
        }

        public int hashCode() {
            return Long.hashCode(this.maxInternalGapMs) + AbstractC0329Kq.b(this.keptTailMs, AbstractC0329Kq.b(this.keptLeadMs, AbstractC0329Kq.b(this.resultBytes, LM.b(AbstractC2146s70.d((this.outcome.hashCode() + AbstractC2146s70.e(AbstractC2146s70.e(AbstractC0329Kq.b(this.id3Length, AbstractC0329Kq.b(this.endByte, Integer.hashCode(this.startByte) * 31, 31), 31), 31, this.untrimmed), 31, this.silent)) * 31, 31, this.reason), 31, this.rawDurationMs), 31), 31), 31);
        }

        public final TrimEvent toEvent(String str, int i) {
            return new TrimEvent(str, this.outcome, this.reason, i, this.rawDurationMs, this.resultBytes, this.keptLeadMs, this.keptTailMs, this.maxInternalGapMs);
        }

        public String toString() {
            int i = this.startByte;
            int i2 = this.endByte;
            int i3 = this.id3Length;
            boolean z = this.untrimmed;
            boolean z2 = this.silent;
            TrimOutcome trimOutcome = this.outcome;
            String str = this.reason;
            long j = this.rawDurationMs;
            int i4 = this.resultBytes;
            int i5 = this.keptLeadMs;
            int i6 = this.keptTailMs;
            long j2 = this.maxInternalGapMs;
            StringBuilder sbL = AbstractC1324hb.l("TrimCut(startByte=", i, ", endByte=", i2, ", id3Length=");
            sbL.append(i3);
            sbL.append(", untrimmed=");
            sbL.append(z);
            sbL.append(", silent=");
            sbL.append(z2);
            sbL.append(", outcome=");
            sbL.append(trimOutcome);
            sbL.append(", reason=");
            sbL.append(str);
            sbL.append(", rawDurationMs=");
            sbL.append(j);
            J7.A(sbL, ", resultBytes=", i4, ", keptLeadMs=", i5);
            sbL.append(", keptTailMs=");
            sbL.append(i6);
            sbL.append(", maxInternalGapMs=");
            return LM.j(j2, ")", sbL);
        }
    }

    public static final class TrimEvent {
        public static final int $stable = 0;
        private final int keptLeadMs;
        private final int keptTailMs;
        private final long maxInternalGapMs;
        private final TrimOutcome outcome;
        private final int rawBytes;
        private final long rawDurationMs;
        private final String reason;
        private final int resultBytes;
        private final String segmentId;

        public TrimEvent(String str, TrimOutcome trimOutcome, String str2, int i, long j, int i2, int i3, int i4, long j2) {
            AbstractC0155Dy.u(trimOutcome, "outcome");
            AbstractC0155Dy.u(str2, "reason");
            this.segmentId = str;
            this.outcome = trimOutcome;
            this.reason = str2;
            this.rawBytes = i;
            this.rawDurationMs = j;
            this.resultBytes = i2;
            this.keptLeadMs = i3;
            this.keptTailMs = i4;
            this.maxInternalGapMs = j2;
        }

        public final String component1() {
            return this.segmentId;
        }

        public final TrimOutcome component2() {
            return this.outcome;
        }

        public final String component3() {
            return this.reason;
        }

        public final int component4() {
            return this.rawBytes;
        }

        public final long component5() {
            return this.rawDurationMs;
        }

        public final int component6() {
            return this.resultBytes;
        }

        public final int component7() {
            return this.keptLeadMs;
        }

        public final int component8() {
            return this.keptTailMs;
        }

        public final long component9() {
            return this.maxInternalGapMs;
        }

        public final TrimEvent copy(String str, TrimOutcome trimOutcome, String str2, int i, long j, int i2, int i3, int i4, long j2) {
            AbstractC0155Dy.u(trimOutcome, "outcome");
            AbstractC0155Dy.u(str2, "reason");
            return new TrimEvent(str, trimOutcome, str2, i, j, i2, i3, i4, j2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TrimEvent)) {
                return false;
            }
            TrimEvent trimEvent = (TrimEvent) obj;
            return AbstractC0155Dy.n(this.segmentId, trimEvent.segmentId) && this.outcome == trimEvent.outcome && AbstractC0155Dy.n(this.reason, trimEvent.reason) && this.rawBytes == trimEvent.rawBytes && this.rawDurationMs == trimEvent.rawDurationMs && this.resultBytes == trimEvent.resultBytes && this.keptLeadMs == trimEvent.keptLeadMs && this.keptTailMs == trimEvent.keptTailMs && this.maxInternalGapMs == trimEvent.maxInternalGapMs;
        }

        public final int getKeptLeadMs() {
            return this.keptLeadMs;
        }

        public final int getKeptTailMs() {
            return this.keptTailMs;
        }

        public final long getMaxInternalGapMs() {
            return this.maxInternalGapMs;
        }

        public final TrimOutcome getOutcome() {
            return this.outcome;
        }

        public final int getRawBytes() {
            return this.rawBytes;
        }

        public final long getRawDurationMs() {
            return this.rawDurationMs;
        }

        public final String getReason() {
            return this.reason;
        }

        public final int getResultBytes() {
            return this.resultBytes;
        }

        public final String getSegmentId() {
            return this.segmentId;
        }

        public int hashCode() {
            String str = this.segmentId;
            return Long.hashCode(this.maxInternalGapMs) + AbstractC0329Kq.b(this.keptTailMs, AbstractC0329Kq.b(this.keptLeadMs, AbstractC0329Kq.b(this.resultBytes, LM.b(AbstractC0329Kq.b(this.rawBytes, AbstractC2146s70.d((this.outcome.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31, 31, this.reason), 31), 31, this.rawDurationMs), 31), 31), 31);
        }

        public String toString() {
            String str = this.segmentId;
            TrimOutcome trimOutcome = this.outcome;
            String str2 = this.reason;
            int i = this.rawBytes;
            long j = this.rawDurationMs;
            int i2 = this.resultBytes;
            int i3 = this.keptLeadMs;
            int i4 = this.keptTailMs;
            long j2 = this.maxInternalGapMs;
            StringBuilder sb = new StringBuilder("TrimEvent(segmentId=");
            sb.append(str);
            sb.append(", outcome=");
            sb.append(trimOutcome);
            sb.append(", reason=");
            sb.append(str2);
            sb.append(", rawBytes=");
            sb.append(i);
            sb.append(", rawDurationMs=");
            sb.append(j);
            sb.append(", resultBytes=");
            sb.append(i2);
            J7.A(sb, ", keptLeadMs=", i3, ", keptTailMs=", i4);
            sb.append(", maxInternalGapMs=");
            sb.append(j2);
            sb.append(")");
            return sb.toString();
        }
    }

    public enum TrimOutcome {
        TRIMMED,
        CAPPED,
        UNTRIMMED;

        private static final /* synthetic */ InterfaceC0172Ep $ENTRIES = AbstractC0155Dy.E(values());

        public static InterfaceC0172Ep getEntries() {
            return $ENTRIES;
        }
    }

    public static final class TrimmedWithCuts {
        public static final int $stable = 8;
        private final byte[] bytes;
        private final TrimCut cutOff;
        private final TrimCut cutOn;

        public TrimmedWithCuts(byte[] bArr, TrimCut trimCut, TrimCut trimCut2) {
            AbstractC0155Dy.u(bArr, "bytes");
            AbstractC0155Dy.u(trimCut, "cutOn");
            AbstractC0155Dy.u(trimCut2, "cutOff");
            this.bytes = bArr;
            this.cutOn = trimCut;
            this.cutOff = trimCut2;
        }

        public static /* synthetic */ TrimmedWithCuts copy$default(TrimmedWithCuts trimmedWithCuts, byte[] bArr, TrimCut trimCut, TrimCut trimCut2, int i, Object obj) {
            if ((i & 1) != 0) {
                bArr = trimmedWithCuts.bytes;
            }
            if ((i & 2) != 0) {
                trimCut = trimmedWithCuts.cutOn;
            }
            if ((i & 4) != 0) {
                trimCut2 = trimmedWithCuts.cutOff;
            }
            return trimmedWithCuts.copy(bArr, trimCut, trimCut2);
        }

        public final byte[] component1() {
            return this.bytes;
        }

        public final TrimCut component2() {
            return this.cutOn;
        }

        public final TrimCut component3() {
            return this.cutOff;
        }

        public final TrimmedWithCuts copy(byte[] bArr, TrimCut trimCut, TrimCut trimCut2) {
            AbstractC0155Dy.u(bArr, "bytes");
            AbstractC0155Dy.u(trimCut, "cutOn");
            AbstractC0155Dy.u(trimCut2, "cutOff");
            return new TrimmedWithCuts(bArr, trimCut, trimCut2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TrimmedWithCuts)) {
                return false;
            }
            TrimmedWithCuts trimmedWithCuts = (TrimmedWithCuts) obj;
            return AbstractC0155Dy.n(this.bytes, trimmedWithCuts.bytes) && AbstractC0155Dy.n(this.cutOn, trimmedWithCuts.cutOn) && AbstractC0155Dy.n(this.cutOff, trimmedWithCuts.cutOff);
        }

        public final byte[] getBytes() {
            return this.bytes;
        }

        public final TrimCut getCutOff() {
            return this.cutOff;
        }

        public final TrimCut getCutOn() {
            return this.cutOn;
        }

        public int hashCode() {
            return this.cutOff.hashCode() + ((this.cutOn.hashCode() + (Arrays.hashCode(this.bytes) * 31)) * 31);
        }

        public String toString() {
            return "TrimmedWithCuts(bytes=" + Arrays.toString(this.bytes) + ", cutOn=" + this.cutOn + ", cutOff=" + this.cutOff + ")";
        }
    }

    private Mp3SilenceTrimmer() {
    }

    private static final TrimCut cutRange$untrimmed(long j, byte[] bArr, String str, long j2) {
        return new TrimCut(-1, -1, 0, true, false, TrimOutcome.UNTRIMMED, str, j, bArr.length, -1, -1, j2);
    }

    private final DecodedClip decodeForTrim(byte[] bArr) {
        if (bArr.length < 1000) {
            return new DecodedClip.Failed("tiny-file");
        }
        ParsedMp3 frames$app_userRelease = parseFrames$app_userRelease(bArr);
        if (frames$app_userRelease.getOffsets().size() < 4) {
            return new DecodedClip.Failed("too-few-frames");
        }
        TO lameGapless$app_userRelease = parseLameGapless$app_userRelease(bArr, frames$app_userRelease.getOffsets());
        if (lameGapless$app_userRelease == null) {
            lameGapless$app_userRelease = new TO(576, 0);
        }
        int iIntValue = ((Number) lameGapless$app_userRelease.f1166a).intValue();
        short[] sArrDecodeToPcm = decodeToPcm(bArr);
        return (sArrDecodeToPcm == null || sArrDecodeToPcm.length == 0) ? new DecodedClip.Failed("decode-failed") : new DecodedClip.Ready(sArrDecodeToPcm, frames$app_userRelease, iIntValue);
    }

    private final short[] decodeToPcm(byte[] bArr) {
        MediaCodec mediaCodec;
        MediaExtractor mediaExtractor;
        MediaCodec mediaCodecCreateDecoderByType;
        MediaFormat trackFormat;
        int iDequeueInputBuffer;
        try {
            File fileCreateTempFile = File.createTempFile("trim-", ".mp3");
            try {
                AbstractC0155Dy.r(fileCreateTempFile);
                AbstractC1421ir.g0(fileCreateTempFile, bArr);
                mediaExtractor = new MediaExtractor();
                try {
                    mediaExtractor.setDataSource(fileCreateTempFile.getAbsolutePath());
                    int trackCount = mediaExtractor.getTrackCount();
                    int i = 0;
                    while (true) {
                        if (i >= trackCount) {
                            trackFormat = null;
                            i = -1;
                            break;
                        }
                        try {
                            trackFormat = mediaExtractor.getTrackFormat(i);
                            AbstractC0155Dy.t(trackFormat, "getTrackFormat(...)");
                            String string = trackFormat.getString("mime");
                            if (string != null && AbstractC2298u50.z0(string, "audio/", false)) {
                                break;
                            }
                            i++;
                        } catch (Throwable th) {
                            th = th;
                            mediaCodecCreateDecoderByType = null;
                            fileCreateTempFile = fileCreateTempFile;
                            fileCreateTempFile.delete();
                            throw th;
                        }
                    }
                    if (i < 0 || trackFormat == null) {
                        try {
                            fileCreateTempFile.delete();
                        } catch (Throwable unused) {
                        }
                        try {
                            mediaExtractor.release();
                            return null;
                        } catch (Throwable unused2) {
                            return null;
                        }
                    }
                    mediaExtractor.selectTrack(i);
                    String string2 = trackFormat.getString("mime");
                    if (string2 == null) {
                        try {
                            fileCreateTempFile.delete();
                        } catch (Throwable unused3) {
                        }
                        try {
                            mediaExtractor.release();
                        } catch (Throwable unused4) {
                        }
                        return null;
                    }
                    mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string2);
                    try {
                        mediaCodecCreateDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                        mediaCodecCreateDecoderByType.start();
                        ArrayList arrayList = new ArrayList();
                        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                        boolean z = false;
                        boolean z2 = false;
                        while (true) {
                            if (!z) {
                                if (z2 || (iDequeueInputBuffer = mediaCodecCreateDecoderByType.dequeueInputBuffer(10000L)) < 0) {
                                    fileCreateTempFile = fileCreateTempFile;
                                } else {
                                    ByteBuffer inputBuffer = mediaCodecCreateDecoderByType.getInputBuffer(iDequeueInputBuffer);
                                    if (inputBuffer != null) {
                                        int sampleData = mediaExtractor.readSampleData(inputBuffer, 0);
                                        if (sampleData < 0) {
                                            fileCreateTempFile = fileCreateTempFile;
                                            try {
                                                mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                                z2 = true;
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        } else {
                                            fileCreateTempFile = fileCreateTempFile;
                                            mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, mediaExtractor.getSampleTime(), 0);
                                            mediaExtractor.advance();
                                        }
                                    }
                                    th = th2;
                                }
                                int iDequeueOutputBuffer = mediaCodecCreateDecoderByType.dequeueOutputBuffer(bufferInfo, 10000L);
                                if (iDequeueOutputBuffer < 0) {
                                    if (iDequeueOutputBuffer == -1 && z2) {
                                        break;
                                    }
                                } else {
                                    ByteBuffer outputBuffer = mediaCodecCreateDecoderByType.getOutputBuffer(iDequeueOutputBuffer);
                                    if (outputBuffer != null) {
                                        if ((bufferInfo.flags & 4) != 0) {
                                            z = true;
                                        }
                                        int i2 = bufferInfo.size;
                                        if (i2 > 0) {
                                            int i3 = i2 / 2;
                                            for (int i4 = 0; i4 < i3; i4++) {
                                                arrayList.add(Short.valueOf((short) ((outputBuffer.get() & 255) | (outputBuffer.get() << 8))));
                                            }
                                        }
                                        mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                    } else {
                                        continue;
                                    }
                                    fileCreateTempFile = fileCreateTempFile;
                                }
                                if (arrayList.size() > 14400000) {
                                    break;
                                }
                                fileCreateTempFile = fileCreateTempFile;
                            }
                            fileCreateTempFile = fileCreateTempFile;
                            break;
                        }
                        short[] sArrU1 = AbstractC0368Me.u1(arrayList);
                        try {
                            fileCreateTempFile.delete();
                        } catch (Throwable unused5) {
                        }
                        try {
                            mediaCodecCreateDecoderByType.stop();
                        } catch (Throwable unused6) {
                        }
                        try {
                            mediaCodecCreateDecoderByType.release();
                        } catch (Throwable unused7) {
                        }
                        try {
                            mediaExtractor.release();
                        } catch (Throwable unused8) {
                        }
                        return sArrU1;
                    } catch (Throwable th3) {
                        th = th3;
                        fileCreateTempFile = fileCreateTempFile;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    mediaCodecCreateDecoderByType = null;
                }
            } catch (Throwable th5) {
                th = th5;
                mediaExtractor = null;
            }
            try {
                fileCreateTempFile.delete();
            } catch (Throwable unused9) {
            }
            try {
                throw th;
            } catch (Throwable unused10) {
                mediaCodec = mediaCodecCreateDecoderByType;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused11) {
                    }
                }
                if (mediaCodec != null) {
                    try {
                        mediaCodec.release();
                    } catch (Throwable unused12) {
                    }
                }
                if (mediaExtractor == null) {
                    return null;
                }
                try {
                    mediaExtractor.release();
                    return null;
                } catch (Throwable unused13) {
                    return null;
                }
            }
        } catch (Throwable unused14) {
            mediaCodec = null;
            mediaExtractor = null;
        }
    }

    private final int findZeroCrossing(short[] sArr, int i, boolean z, int i2) {
        int iZ = AbstractC2205sx.z(i, 0, sArr.length - 1);
        if (iZ > 0 && iZ < sArr.length - 1) {
            short s = sArr[iZ - 1];
            short s2 = sArr[iZ];
            if ((s <= 0 && s2 >= 0) || (s >= 0 && s2 <= 0)) {
                return iZ;
            }
        }
        int i3 = (i2 * 5) / 1000;
        if (z) {
            int iMin = Math.min(i3 + iZ, sArr.length - 1);
            int i4 = iZ;
            while (i4 < iMin) {
                short s3 = sArr[i4];
                i4++;
                short s4 = sArr[i4];
                if ((s3 <= 0 && s4 >= 0) || (s3 >= 0 && s4 <= 0)) {
                    return i4;
                }
            }
        } else {
            int iMax = Math.max(iZ - i3, 1);
            if (iMax <= iZ) {
                int i5 = iZ;
                while (true) {
                    short s5 = sArr[i5 - 1];
                    short s6 = sArr[i5];
                    if ((s5 <= 0 && s6 >= 0) || (s5 >= 0 && s6 <= 0)) {
                        break;
                    }
                    if (i5 != iMax) {
                        i5--;
                    }
                }
                return i5;
            }
        }
        return iZ;
    }

    public static /* synthetic */ int findZeroCrossing$default(Mp3SilenceTrimmer mp3SilenceTrimmer, short[] sArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            i2 = 24000;
        }
        return mp3SilenceTrimmer.findZeroCrossing(sArr, i, z, i2);
    }

    public static /* synthetic */ byte[] sliceWithCut$app_userRelease$default(Mp3SilenceTrimmer mp3SilenceTrimmer, byte[] bArr, TrimCut trimCut, String str, InterfaceC0721Zt interfaceC0721Zt, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            interfaceC0721Zt = null;
        }
        return mp3SilenceTrimmer.sliceWithCut$app_userRelease(bArr, trimCut, str, interfaceC0721Zt);
    }

    public static /* synthetic */ byte[] trim$default(Mp3SilenceTrimmer mp3SilenceTrimmer, byte[] bArr, long j, int i, int i2, String str, InterfaceC0721Zt interfaceC0721Zt, int i3, Object obj) {
        return mp3SilenceTrimmer.trim(bArr, (2 & 2) != 0 ? 0L : j, (2 & 4) != 0 ? 50 : i, (2 & 8) != 0 ? 200 : i2, (2 & 16) != 0 ? null : str, (2 & 32) == 0 ? interfaceC0721Zt : null);
    }

    private final byte[] trimInternal(byte[] bArr, long j, int i, int i2, String str, InterfaceC0721Zt interfaceC0721Zt) {
        DecodedClip decodedClipDecodeForTrim = decodeForTrim(bArr);
        if (decodedClipDecodeForTrim instanceof DecodedClip.Failed) {
            if (interfaceC0721Zt != null) {
                interfaceC0721Zt.invoke(new TrimEvent(str, TrimOutcome.UNTRIMMED, ((DecodedClip.Failed) decodedClipDecodeForTrim).getReason(), bArr.length, 0L, bArr.length, -1, -1, 0L));
            }
            return bArr;
        }
        if (!(decodedClipDecodeForTrim instanceof DecodedClip.Ready)) {
            throw new C2033qg();
        }
        DecodedClip.Ready ready = (DecodedClip.Ready) decodedClipDecodeForTrim;
        return trimWithDecodedPcm$app_userRelease(bArr, ready.getPcm(), ready.getParsed(), ready.getEncoderDelay(), j, i, i2, str, interfaceC0721Zt);
    }

    public static /* synthetic */ TrimmedWithCuts trimWithCutPoints$app_userRelease$default(Mp3SilenceTrimmer mp3SilenceTrimmer, byte[] bArr, long j, int i, int i2, String str, InterfaceC0721Zt interfaceC0721Zt, int i3, Object obj) {
        return mp3SilenceTrimmer.trimWithCutPoints$app_userRelease(bArr, (2 & 2) != 0 ? 0L : j, (2 & 4) != 0 ? 50 : i, (2 & 8) != 0 ? 200 : i2, (2 & 16) != 0 ? null : str, (2 & 32) == 0 ? interfaceC0721Zt : null);
    }

    public final TrimCut cutRange$app_userRelease(byte[] bArr, short[] sArr, ParsedMp3 parsedMp3, int i, long j, int i2, int i3) {
        boolean z;
        boolean z2;
        int i4;
        String str;
        AbstractC0155Dy.u(bArr, "mp3Bytes");
        AbstractC0155Dy.u(sArr, "pcm");
        AbstractC0155Dy.u(parsedMp3, "parsed");
        List<Integer> offsets = parsedMp3.getOffsets();
        int samplesPerFrame = parsedMp3.getSamplesPerFrame();
        int sampleRateHz = parsedMp3.getSampleRateHz();
        int i5 = (sampleRateHz * 10) / 1000;
        int length = ((sArr.length + i5) - 1) / i5;
        int iMin = Math.min(i2, 300);
        int iMin2 = Math.min(i3, 300);
        int i6 = (iMin * sampleRateHz) / 1000;
        int i7 = (iMin2 * sampleRateHz) / 1000;
        long j2 = sampleRateHz;
        long length2 = (((long) sArr.length) * 1000) / j2;
        boolean[] zArr = new boolean[length];
        int i8 = -1;
        int i9 = 0;
        int i10 = -1;
        while (i9 < length) {
            int i11 = i9 * i5;
            int i12 = length;
            List<Integer> list = offsets;
            int iMin3 = Math.min(i11 + i5, sArr.length);
            double d = 0.0d;
            int i13 = i11;
            while (i13 < iMin3) {
                long j3 = j2;
                double d2 = ((double) sArr[i13]) / 32768.0d;
                d = (d2 * d2) + d;
                i13++;
                j2 = j3;
            }
            long j4 = j2;
            if (Math.sqrt(d / ((double) (iMin3 - i11))) >= THRESHOLD_LINEAR) {
                zArr[i9] = true;
                if (i10 < 0) {
                    i10 = i9;
                }
                i8 = i9;
            }
            i9++;
            length = i12;
            offsets = list;
            j2 = j4;
        }
        List<Integer> list2 = offsets;
        long j5 = j2;
        if (i10 < 0) {
            return cutRange$untrimmed(length2, bArr, "no-speech", 0L);
        }
        long j6 = 0;
        int i14 = 0;
        for (int i15 = i10 + 1; i15 < i8; i15++) {
            if (zArr[i15]) {
                i14 = 0;
            } else {
                i14++;
                long j7 = i14 * 10;
                if (j7 > j6) {
                    j6 = j7;
                }
            }
        }
        int iMax = Math.max(0, (i10 * i5) - i6);
        int iMin4 = Math.min(sArr.length, ((i8 + 1) * i5) + i7);
        int iFindZeroCrossing = findZeroCrossing(sArr, iMax, true, sampleRateHz);
        int iFindZeroCrossing2 = findZeroCrossing(sArr, iMin4, false, sampleRateHz);
        if (iFindZeroCrossing2 > iFindZeroCrossing) {
            iMin4 = iFindZeroCrossing2;
            iMax = iFindZeroCrossing;
            z = false;
        } else {
            if (iMin4 <= iMax) {
                return cutRange$untrimmed(length2, bArr, "degenerate", j6);
            }
            z = true;
        }
        if (iMin4 - iMax < ((int) ((j * j5) / ((long) 1000)))) {
            return cutRange$untrimmed(length2, bArr, "floor", j6);
        }
        int i16 = (bArr.length > 10 && bArr[0] == 73 && bArr[1] == 68 && bArr[2] == 51) ? (((bArr[6] & 127) << 21) | ((bArr[7] & 127) << 14) | ((bArr[8] & 127) << 7) | (bArr[9] & 127)) + 10 : 0;
        if (i16 > bArr.length) {
            throw new IndexOutOfBoundsException(LM.g(i16, bArr.length, "ID3 size ", " exceeds file size "));
        }
        int iFrameIndexForSample = frameIndexForSample(iMax, i, samplesPerFrame);
        int iMin5 = Math.min(list2.size() - 1, frameIndexForSample(iMin4, i, samplesPerFrame));
        if (iMin5 > iFrameIndexForSample) {
            z2 = false;
        } else {
            if (list2.size() < 2) {
                return cutRange$untrimmed(length2, bArr, "degenerate", j6);
            }
            z2 = false;
            iFrameIndexForSample = AbstractC2205sx.z(iFrameIndexForSample, 0, list2.size() - 2);
            int iMax2 = Math.max(iMin5, iFrameIndexForSample + 1);
            iMin5 = list2.size() - 1;
            if (iMax2 <= iMin5) {
                iMin5 = iMax2;
            }
            if (iMin5 <= iFrameIndexForSample) {
                return cutRange$untrimmed(length2, bArr, "degenerate", j6);
            }
            z = true;
        }
        int iMax3 = Math.max(i16, list2.get(iFrameIndexForSample).intValue());
        boolean z3 = true;
        int i17 = iMin5 + 1;
        int iIntValue = i17 < list2.size() ? list2.get(i17).intValue() : bArr.length;
        if (iIntValue > iMax3 && (i4 = (iIntValue - iMax3) + i16) != 0) {
            if (i4 == bArr.length) {
                return new TrimCut(-1, -1, i16, true, true, TrimOutcome.TRIMMED, "noop", length2, bArr.length, iMin, iMin2, j6);
            }
            double d3 = i4;
            if (d3 >= ((double) bArr.length) * 0.5d && i4 >= 1000) {
                z3 = z2;
            }
            TrimOutcome trimOutcome = (z || z3) ? TrimOutcome.CAPPED : TrimOutcome.TRIMMED;
            if (z) {
                str = "degenerate-recovered";
            } else if (d3 < ((double) bArr.length) * 0.5d) {
                str = "over-half";
            } else {
                str = i4 < 1000 ? "small-result" : "ok";
            }
            return new TrimCut(iMax3, iIntValue, i16, false, false, trimOutcome, str, length2, i4, iMin, iMin2, j6);
        }
        return cutRange$untrimmed(length2, bArr, "degenerate", j6);
    }

    public final int frameIndexForSample(int i, int i2, int i3) {
        return Math.max(0, (i - i2) / i3);
    }

    public final TO keepsFor(boolean z) {
        return z ? new TO(50, 200) : new TO(20, 20);
    }

    public final ParsedMp3 parseFrames$app_userRelease(byte[] bArr) {
        int i;
        AbstractC0155Dy.u(bArr, "data");
        ArrayList arrayList = new ArrayList();
        int iSamplesPerFrameForVersion = 576;
        int i2 = 24000;
        int i3 = 0;
        if (bArr.length > 10 && bArr[0] == 73 && bArr[1] == 68 && bArr[2] == 51) {
            i3 = (((bArr[6] & 127) << 21) | ((bArr[7] & 127) << 14) | ((bArr[8] & 127) << 7) | (bArr[9] & 127)) + 10;
        }
        while (i3 + 4 < bArr.length) {
            if (bArr[i3] == -1) {
                int i4 = i3 + 1;
                byte b = bArr[i4];
                if ((b & 224) == 224) {
                    int i5 = b & 255;
                    int i6 = bArr[i3 + 2] & 255;
                    int i7 = (i6 >> 4) & 15;
                    int i8 = (i6 >> 2) & 3;
                    int i9 = (i6 >> 1) & 1;
                    if (((i5 >> 1) & 3) == 1 && i7 != 0 && i7 != 15 && i8 != 3) {
                        int i10 = (i5 >> 3) & 3;
                        int i11 = i10 == 3 ? BITRATES_MPEG1_L3[i7] : BITRATES_MPEG2_L3[i7];
                        int i12 = SAMPLE_RATES[i10][i8];
                        if (i11 != 0 && i12 != 0) {
                            int iA = LM.a(i10 == 3 ? 144 : 72, i11, i12, i9);
                            if (iA > 0 && (i = iA + i3) <= bArr.length) {
                                if (arrayList.isEmpty()) {
                                    iSamplesPerFrameForVersion = samplesPerFrameForVersion(i10);
                                    i2 = i12;
                                }
                                arrayList.add(Integer.valueOf(i3));
                                i3 = i;
                            }
                        }
                    }
                    i3 = i4;
                }
            }
            i3++;
        }
        return new ParsedMp3(arrayList, iSamplesPerFrameForVersion, i2);
    }

    public final TO parseLameGapless$app_userRelease(byte[] bArr, List<Integer> list) {
        AbstractC0155Dy.u(bArr, "data");
        AbstractC0155Dy.u(list, "frames");
        if (list.isEmpty()) {
            return null;
        }
        try {
            int iIntValue = list.get(0).intValue();
            int iMin = Math.min(iIntValue + 200, bArr.length - 4);
            while (true) {
                if (iIntValue < iMin) {
                    byte b = bArr[iIntValue];
                    if ((b == 88 && bArr[iIntValue + 1] == 105 && bArr[iIntValue + 2] == 110 && bArr[iIntValue + 3] == 103) || (b == 73 && bArr[iIntValue + 1] == 110 && bArr[iIntValue + 2] == 102 && bArr[iIntValue + 3] == 111)) {
                        break;
                        break;
                    }
                    iIntValue++;
                } else {
                    iIntValue = -1;
                    break;
                }
            }
            if (iIntValue < 0) {
                return null;
            }
            int i = iIntValue + ApiTranslationConfig.BRIEF_MAX_GLOSSARY;
            if (iIntValue + 144 > bArr.length || !AbstractC2298u50.z0(new String(bArr, i, 9, AbstractC0523Sd.b), "LAME", false)) {
                return null;
            }
            int i2 = bArr[iIntValue + 141] & 255;
            byte b2 = bArr[iIntValue + 142];
            int i3 = bArr[iIntValue + 143] & 255;
            int i4 = (i2 << 4) | ((b2 & 255) >> 4);
            int i5 = i3 | ((b2 & 15) << 8);
            if (1 <= i4 && i4 < 10001 && i5 >= 0 && i5 < 10001) {
                return new TO(Integer.valueOf(i4), Integer.valueOf(i5));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public final int samplesPerFrameForVersion(int i) {
        return i == 3 ? 1152 : 576;
    }

    public final byte[] sliceWithCut$app_userRelease(byte[] bArr, TrimCut trimCut, String str, InterfaceC0721Zt interfaceC0721Zt) {
        AbstractC0155Dy.u(bArr, "mp3Bytes");
        AbstractC0155Dy.u(trimCut, "cut");
        if (trimCut.getUntrimmed()) {
            if (!trimCut.getSilent() && interfaceC0721Zt != null) {
                interfaceC0721Zt.invoke(trimCut.toEvent(str, bArr.length));
            }
            return bArr;
        }
        if (trimCut.getStartByte() < 0 || trimCut.getEndByte() <= trimCut.getStartByte() || trimCut.getEndByte() > bArr.length || trimCut.getId3Length() < 0 || trimCut.getId3Length() > bArr.length || trimCut.getStartByte() < trimCut.getId3Length()) {
            return bArr;
        }
        if (interfaceC0721Zt != null) {
            interfaceC0721Zt.invoke(trimCut.toEvent(str, bArr.length));
        }
        byte[] bArr2 = new byte[(trimCut.getEndByte() - trimCut.getStartByte()) + trimCut.getId3Length()];
        AbstractC1060e9.s0(0, bArr, 0, bArr2, trimCut.getId3Length());
        AbstractC1060e9.s0(trimCut.getId3Length(), bArr, trimCut.getStartByte(), bArr2, trimCut.getEndByte());
        return bArr2;
    }

    public final byte[] trim(byte[] bArr, long j, int i, int i2, String str, InterfaceC0721Zt interfaceC0721Zt) {
        AbstractC0155Dy.u(bArr, "mp3Bytes");
        if (bArr.length < 1000) {
            if (interfaceC0721Zt != null) {
                interfaceC0721Zt.invoke(new TrimEvent(str, TrimOutcome.UNTRIMMED, "tiny-file", bArr.length, 0L, bArr.length, -1, -1, 0L));
            }
            return bArr;
        }
        try {
            return trimInternal(bArr, j, i, i2, str, interfaceC0721Zt);
        } catch (Throwable unused) {
            if (interfaceC0721Zt == null) {
                return bArr;
            }
            interfaceC0721Zt.invoke(new TrimEvent(str, TrimOutcome.UNTRIMMED, "error", bArr.length, 0L, bArr.length, -1, -1, 0L));
            return bArr;
        }
    }

    public final TrimmedWithCuts trimWithCutPoints$app_userRelease(byte[] bArr, long j, int i, int i2, String str, InterfaceC0721Zt interfaceC0721Zt) {
        TrimmedWithCuts trimmedWithCuts;
        AbstractC0155Dy.u(bArr, "mp3Bytes");
        if (bArr.length < 1000) {
            TrimCut trimCutUntrimmedBeforeDecode = TrimCut.Companion.untrimmedBeforeDecode("tiny-file", bArr.length);
            if (interfaceC0721Zt != null) {
                interfaceC0721Zt.invoke(trimCutUntrimmedBeforeDecode.toEvent(str, bArr.length));
            }
            return new TrimmedWithCuts(bArr, trimCutUntrimmedBeforeDecode, trimCutUntrimmedBeforeDecode);
        }
        try {
            DecodedClip decodedClipDecodeForTrim = decodeForTrim(bArr);
            if (decodedClipDecodeForTrim instanceof DecodedClip.Failed) {
                TrimCut trimCutUntrimmedBeforeDecode2 = TrimCut.Companion.untrimmedBeforeDecode(((DecodedClip.Failed) decodedClipDecodeForTrim).getReason(), bArr.length);
                if (interfaceC0721Zt != null) {
                    interfaceC0721Zt.invoke(trimCutUntrimmedBeforeDecode2.toEvent(str, bArr.length));
                }
                return new TrimmedWithCuts(bArr, trimCutUntrimmedBeforeDecode2, trimCutUntrimmedBeforeDecode2);
            }
            try {
                if (!(decodedClipDecodeForTrim instanceof DecodedClip.Ready)) {
                    throw new C2033qg();
                }
                TrimCut trimCutCutRange$app_userRelease = cutRange$app_userRelease(bArr, ((DecodedClip.Ready) decodedClipDecodeForTrim).getPcm(), ((DecodedClip.Ready) decodedClipDecodeForTrim).getParsed(), ((DecodedClip.Ready) decodedClipDecodeForTrim).getEncoderDelay(), j, 50, 200);
                TrimCut trimCutCutRange$app_userRelease2 = cutRange$app_userRelease(bArr, ((DecodedClip.Ready) decodedClipDecodeForTrim).getPcm(), ((DecodedClip.Ready) decodedClipDecodeForTrim).getParsed(), ((DecodedClip.Ready) decodedClipDecodeForTrim).getEncoderDelay(), j, 20, 20);
                if (i == 50 && i2 == 200) {
                    trimCutCutRange$app_userRelease2 = trimCutCutRange$app_userRelease;
                } else if (i != 20 || i2 != 20) {
                    trimCutCutRange$app_userRelease2 = cutRange$app_userRelease(bArr, ((DecodedClip.Ready) decodedClipDecodeForTrim).getPcm(), ((DecodedClip.Ready) decodedClipDecodeForTrim).getParsed(), ((DecodedClip.Ready) decodedClipDecodeForTrim).getEncoderDelay(), j, i, i2);
                }
                trimmedWithCuts = new TrimmedWithCuts(sliceWithCut$app_userRelease(bArr, trimCutCutRange$app_userRelease2, str, interfaceC0721Zt), trimCutCutRange$app_userRelease, trimCutCutRange$app_userRelease2);
                return trimmedWithCuts;
            } catch (Throwable unused) {
                TrimCut trimCutUntrimmedBeforeDecode3 = TrimCut.Companion.untrimmedBeforeDecode("error", bArr.length);
                if (interfaceC0721Zt != null) {
                    interfaceC0721Zt.invoke(trimCutUntrimmedBeforeDecode3.toEvent(str, bArr.length));
                }
                trimmedWithCuts = new TrimmedWithCuts(bArr, trimCutUntrimmedBeforeDecode3, trimCutUntrimmedBeforeDecode3);
            }
        } catch (Throwable unused2) {
        }
    }

    public final byte[] trimWithDecodedPcm$app_userRelease(byte[] bArr, short[] sArr, ParsedMp3 parsedMp3, int i, long j, int i2, int i3, String str, InterfaceC0721Zt interfaceC0721Zt) {
        AbstractC0155Dy.u(bArr, "mp3Bytes");
        AbstractC0155Dy.u(sArr, "pcm");
        AbstractC0155Dy.u(parsedMp3, "parsed");
        return sliceWithCut$app_userRelease(bArr, cutRange$app_userRelease(bArr, sArr, parsedMp3, i, j, i2, i3), str, interfaceC0721Zt);
    }

    public static final class ParsedMp3 {
        public static final int $stable = 8;
        private final List<Integer> offsets;
        private final int sampleRateHz;
        private final int samplesPerFrame;

        public ParsedMp3(List<Integer> list, int i, int i2) {
            AbstractC0155Dy.u(list, "offsets");
            this.offsets = list;
            this.samplesPerFrame = i;
            this.sampleRateHz = i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ParsedMp3 copy$default(ParsedMp3 parsedMp3, List list, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                list = parsedMp3.offsets;
            }
            if ((i3 & 2) != 0) {
                i = parsedMp3.samplesPerFrame;
            }
            if ((i3 & 4) != 0) {
                i2 = parsedMp3.sampleRateHz;
            }
            return parsedMp3.copy(list, i, i2);
        }

        public final List<Integer> component1() {
            return this.offsets;
        }

        public final int component2() {
            return this.samplesPerFrame;
        }

        public final int component3() {
            return this.sampleRateHz;
        }

        public final ParsedMp3 copy(List<Integer> list, int i, int i2) {
            AbstractC0155Dy.u(list, "offsets");
            return new ParsedMp3(list, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParsedMp3)) {
                return false;
            }
            ParsedMp3 parsedMp3 = (ParsedMp3) obj;
            return AbstractC0155Dy.n(this.offsets, parsedMp3.offsets) && this.samplesPerFrame == parsedMp3.samplesPerFrame && this.sampleRateHz == parsedMp3.sampleRateHz;
        }

        public final List<Integer> getOffsets() {
            return this.offsets;
        }

        public final int getSampleRateHz() {
            return this.sampleRateHz;
        }

        public final int getSamplesPerFrame() {
            return this.samplesPerFrame;
        }

        public int hashCode() {
            return Integer.hashCode(this.sampleRateHz) + AbstractC0329Kq.b(this.samplesPerFrame, this.offsets.hashCode() * 31, 31);
        }

        public String toString() {
            List<Integer> list = this.offsets;
            int i = this.samplesPerFrame;
            int i2 = this.sampleRateHz;
            StringBuilder sb = new StringBuilder("ParsedMp3(offsets=");
            sb.append(list);
            sb.append(", samplesPerFrame=");
            sb.append(i);
            sb.append(", sampleRateHz=");
            return J7.n(sb, i2, ")");
        }

        public /* synthetic */ ParsedMp3(List list, int i, int i2, int i3, AbstractC0949cl abstractC0949cl) {
            this(list, i, (i3 & 4) != 0 ? 24000 : i2);
        }
    }
}
