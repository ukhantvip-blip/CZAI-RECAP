package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.AbstractC0329Kq;
import a.AbstractC0949cl;
import a.AbstractC2146s70;
import a.J7;
import a.LM;

/* JADX INFO: loaded from: classes.dex */
public final class VoxServerLive {
    public static final int $stable = 0;
    private final Integer currentLine;
    private final int fullIndex;
    private final int index;
    private final String lastError;
    private final boolean lastErrorWasConnection;
    private final Long lastReplyAtMs;
    private final Long lineStartedAtMs;
    private final int linesDone;
    private final Boolean preflightConnected;
    private final String preflightError;
    private final Long preflightLatencyMs;
    private final Boolean preflightRefUploaded;
    private final String shortName;
    private final long totalMsSum;

    public VoxServerLive(int i, String str, int i2, Integer num, Long l, int i3, long j, Long l2, String str2, boolean z, Boolean bool, Long l3, Boolean bool2, String str3) {
        AbstractC0155Dy.u(str, "shortName");
        this.index = i;
        this.shortName = str;
        this.fullIndex = i2;
        this.currentLine = num;
        this.lineStartedAtMs = l;
        this.linesDone = i3;
        this.totalMsSum = j;
        this.lastReplyAtMs = l2;
        this.lastError = str2;
        this.lastErrorWasConnection = z;
        this.preflightConnected = bool;
        this.preflightLatencyMs = l3;
        this.preflightRefUploaded = bool2;
        this.preflightError = str3;
    }

    public final int component1() {
        return this.index;
    }

    public final boolean component10() {
        return this.lastErrorWasConnection;
    }

    public final Boolean component11() {
        return this.preflightConnected;
    }

    public final Long component12() {
        return this.preflightLatencyMs;
    }

    public final Boolean component13() {
        return this.preflightRefUploaded;
    }

    public final String component14() {
        return this.preflightError;
    }

    public final String component2() {
        return this.shortName;
    }

    public final int component3() {
        return this.fullIndex;
    }

    public final Integer component4() {
        return this.currentLine;
    }

    public final Long component5() {
        return this.lineStartedAtMs;
    }

    public final int component6() {
        return this.linesDone;
    }

    public final long component7() {
        return this.totalMsSum;
    }

    public final Long component8() {
        return this.lastReplyAtMs;
    }

    public final String component9() {
        return this.lastError;
    }

    public final VoxServerLive copy(int i, String str, int i2, Integer num, Long l, int i3, long j, Long l2, String str2, boolean z, Boolean bool, Long l3, Boolean bool2, String str3) {
        AbstractC0155Dy.u(str, "shortName");
        return new VoxServerLive(i, str, i2, num, l, i3, j, l2, str2, z, bool, l3, bool2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoxServerLive)) {
            return false;
        }
        VoxServerLive voxServerLive = (VoxServerLive) obj;
        return this.index == voxServerLive.index && AbstractC0155Dy.n(this.shortName, voxServerLive.shortName) && this.fullIndex == voxServerLive.fullIndex && AbstractC0155Dy.n(this.currentLine, voxServerLive.currentLine) && AbstractC0155Dy.n(this.lineStartedAtMs, voxServerLive.lineStartedAtMs) && this.linesDone == voxServerLive.linesDone && this.totalMsSum == voxServerLive.totalMsSum && AbstractC0155Dy.n(this.lastReplyAtMs, voxServerLive.lastReplyAtMs) && AbstractC0155Dy.n(this.lastError, voxServerLive.lastError) && this.lastErrorWasConnection == voxServerLive.lastErrorWasConnection && AbstractC0155Dy.n(this.preflightConnected, voxServerLive.preflightConnected) && AbstractC0155Dy.n(this.preflightLatencyMs, voxServerLive.preflightLatencyMs) && AbstractC0155Dy.n(this.preflightRefUploaded, voxServerLive.preflightRefUploaded) && AbstractC0155Dy.n(this.preflightError, voxServerLive.preflightError);
    }

    public final Integer getCurrentLine() {
        return this.currentLine;
    }

    public final int getFullIndex() {
        return this.fullIndex;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getLastError() {
        return this.lastError;
    }

    public final boolean getLastErrorWasConnection() {
        return this.lastErrorWasConnection;
    }

    public final Long getLastReplyAtMs() {
        return this.lastReplyAtMs;
    }

    public final Long getLineStartedAtMs() {
        return this.lineStartedAtMs;
    }

    public final int getLinesDone() {
        return this.linesDone;
    }

    public final Boolean getPreflightConnected() {
        return this.preflightConnected;
    }

    public final String getPreflightError() {
        return this.preflightError;
    }

    public final Long getPreflightLatencyMs() {
        return this.preflightLatencyMs;
    }

    public final Boolean getPreflightRefUploaded() {
        return this.preflightRefUploaded;
    }

    public final String getShortName() {
        return this.shortName;
    }

    public final long getTotalMsSum() {
        return this.totalMsSum;
    }

    public int hashCode() {
        int iB = AbstractC0329Kq.b(this.fullIndex, AbstractC2146s70.d(Integer.hashCode(this.index) * 31, 31, this.shortName), 31);
        Integer num = this.currentLine;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.lineStartedAtMs;
        int iB2 = LM.b(AbstractC0329Kq.b(this.linesDone, (iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31), 31, this.totalMsSum);
        Long l2 = this.lastReplyAtMs;
        int iHashCode2 = (iB2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.lastError;
        int iE = AbstractC2146s70.e((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.lastErrorWasConnection);
        Boolean bool = this.preflightConnected;
        int iHashCode3 = (iE + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l3 = this.preflightLatencyMs;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Boolean bool2 = this.preflightRefUploaded;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.preflightError;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        int i = this.index;
        String str = this.shortName;
        int i2 = this.fullIndex;
        Integer num = this.currentLine;
        Long l = this.lineStartedAtMs;
        int i3 = this.linesDone;
        long j = this.totalMsSum;
        Long l2 = this.lastReplyAtMs;
        String str2 = this.lastError;
        boolean z = this.lastErrorWasConnection;
        Boolean bool = this.preflightConnected;
        Long l3 = this.preflightLatencyMs;
        Boolean bool2 = this.preflightRefUploaded;
        String str3 = this.preflightError;
        StringBuilder sbQ = J7.q("VoxServerLive(index=", i, ", shortName=", str, ", fullIndex=");
        sbQ.append(i2);
        sbQ.append(", currentLine=");
        sbQ.append(num);
        sbQ.append(", lineStartedAtMs=");
        sbQ.append(l);
        sbQ.append(", linesDone=");
        sbQ.append(i3);
        sbQ.append(", totalMsSum=");
        sbQ.append(j);
        sbQ.append(", lastReplyAtMs=");
        sbQ.append(l2);
        sbQ.append(", lastError=");
        sbQ.append(str2);
        sbQ.append(", lastErrorWasConnection=");
        sbQ.append(z);
        sbQ.append(", preflightConnected=");
        sbQ.append(bool);
        sbQ.append(", preflightLatencyMs=");
        sbQ.append(l3);
        sbQ.append(", preflightRefUploaded=");
        sbQ.append(bool2);
        sbQ.append(", preflightError=");
        sbQ.append(str3);
        sbQ.append(")");
        return sbQ.toString();
    }

    public /* synthetic */ VoxServerLive(int i, String str, int i2, Integer num, Long l, int i3, long j, Long l2, String str2, boolean z, Boolean bool, Long l3, Boolean bool2, String str3, int i4, AbstractC0949cl abstractC0949cl) {
        this(i, str, (i4 & 4) != 0 ? i : i2, (i4 & 8) != 0 ? null : num, (i4 & 16) != 0 ? null : l, (i4 & 32) != 0 ? 0 : i3, (i4 & 64) != 0 ? 0L : j, (i4 & 128) != 0 ? null : l2, (i4 & 256) != 0 ? null : str2, (i4 & 512) != 0 ? false : z, (i4 & 1024) != 0 ? null : bool, (i4 & 2048) != 0 ? null : l3, (i4 & 4096) != 0 ? null : bool2, (i4 & 8192) != 0 ? null : str3);
    }
}
