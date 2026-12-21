package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.AbstractC0329Kq;
import a.AbstractC0394Ne;
import a.AbstractC0949cl;
import a.AbstractC2146s70;
import a.LM;
import com.recapai.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class TranscriptionProgressState {
    public static final int $stable = 8;
    private final float extractFraction;
    private final boolean extractTranscoded;
    private final Integer failedPart;
    private final boolean longKnown;
    private final List<LongVideoPartProgress> longParts;
    private final int longTotalParts;
    private final float progressFloor;
    private final String projectId;
    private final boolean splitFirst;
    private final TranscriptionStage stage;
    private final String waitingLabel;
    private final Long waitingUntilMs;

    public TranscriptionProgressState(String str, TranscriptionStage transcriptionStage, float f, int i, List<LongVideoPartProgress> list, String str2, Long l, Integer num, boolean z, boolean z2, boolean z3, float f2) {
        AbstractC0155Dy.u(str, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(transcriptionStage, "stage");
        AbstractC0155Dy.u(list, "longParts");
        this.projectId = str;
        this.stage = transcriptionStage;
        this.extractFraction = f;
        this.longTotalParts = i;
        this.longParts = list;
        this.waitingLabel = str2;
        this.waitingUntilMs = l;
        this.failedPart = num;
        this.longKnown = z;
        this.extractTranscoded = z2;
        this.splitFirst = z3;
        this.progressFloor = f2;
    }

    public final String component1() {
        return this.projectId;
    }

    public final boolean component10() {
        return this.extractTranscoded;
    }

    public final boolean component11() {
        return this.splitFirst;
    }

    public final float component12() {
        return this.progressFloor;
    }

    public final TranscriptionStage component2() {
        return this.stage;
    }

    public final float component3() {
        return this.extractFraction;
    }

    public final int component4() {
        return this.longTotalParts;
    }

    public final List<LongVideoPartProgress> component5() {
        return this.longParts;
    }

    public final String component6() {
        return this.waitingLabel;
    }

    public final Long component7() {
        return this.waitingUntilMs;
    }

    public final Integer component8() {
        return this.failedPart;
    }

    public final boolean component9() {
        return this.longKnown;
    }

    public final TranscriptionProgressState copy(String str, TranscriptionStage transcriptionStage, float f, int i, List<LongVideoPartProgress> list, String str2, Long l, Integer num, boolean z, boolean z2, boolean z3, float f2) {
        AbstractC0155Dy.u(str, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(transcriptionStage, "stage");
        AbstractC0155Dy.u(list, "longParts");
        return new TranscriptionProgressState(str, transcriptionStage, f, i, list, str2, l, num, z, z2, z3, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TranscriptionProgressState)) {
            return false;
        }
        TranscriptionProgressState transcriptionProgressState = (TranscriptionProgressState) obj;
        return AbstractC0155Dy.n(this.projectId, transcriptionProgressState.projectId) && this.stage == transcriptionProgressState.stage && Float.compare(this.extractFraction, transcriptionProgressState.extractFraction) == 0 && this.longTotalParts == transcriptionProgressState.longTotalParts && AbstractC0155Dy.n(this.longParts, transcriptionProgressState.longParts) && AbstractC0155Dy.n(this.waitingLabel, transcriptionProgressState.waitingLabel) && AbstractC0155Dy.n(this.waitingUntilMs, transcriptionProgressState.waitingUntilMs) && AbstractC0155Dy.n(this.failedPart, transcriptionProgressState.failedPart) && this.longKnown == transcriptionProgressState.longKnown && this.extractTranscoded == transcriptionProgressState.extractTranscoded && this.splitFirst == transcriptionProgressState.splitFirst && Float.compare(this.progressFloor, transcriptionProgressState.progressFloor) == 0;
    }

    public final int getCurrentPartNumber() {
        Object next;
        int i;
        Iterator<T> it = this.longParts.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((LongVideoPartProgress) next).getStatus() == LongVideoPartStatus.DONE);
        LongVideoPartProgress longVideoPartProgress = (LongVideoPartProgress) next;
        Integer numValueOf = longVideoPartProgress != null ? Integer.valueOf(longVideoPartProgress.getIndex()) : null;
        if (numValueOf != null) {
            return 1 + numValueOf.intValue();
        }
        if (!this.longParts.isEmpty() && (i = this.longTotalParts) >= 1) {
            return i;
        }
        return 1;
    }

    public final int getDoneCount() {
        List<LongVideoPartProgress> list = this.longParts;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((LongVideoPartProgress) it.next()).getStatus() == LongVideoPartStatus.DONE && (i = i + 1) < 0) {
                    AbstractC0394Ne.p0();
                    throw null;
                }
            }
        }
        return i;
    }

    public final float getExtractFraction() {
        return this.extractFraction;
    }

    public final boolean getExtractTranscoded() {
        return this.extractTranscoded;
    }

    public final Integer getFailedPart() {
        return this.failedPart;
    }

    public final int getLinesSoFar() {
        List<LongVideoPartProgress> list = this.longParts;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((LongVideoPartProgress) obj).getStatus() == LongVideoPartStatus.DONE) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int lines = 0;
        while (it.hasNext()) {
            lines += ((LongVideoPartProgress) it.next()).getLines();
        }
        return lines;
    }

    public final boolean getLongKnown() {
        return this.longKnown;
    }

    public final List<LongVideoPartProgress> getLongParts() {
        return this.longParts;
    }

    public final int getLongTotalParts() {
        return this.longTotalParts;
    }

    public final float getProgressFloor() {
        return this.progressFloor;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final int getSendingCount() {
        List<LongVideoPartProgress> list = this.longParts;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((LongVideoPartProgress) it.next()).getStatus() == LongVideoPartStatus.SENDING && (i = i + 1) < 0) {
                    AbstractC0394Ne.p0();
                    throw null;
                }
            }
        }
        return i;
    }

    public final boolean getSplitFirst() {
        return this.splitFirst;
    }

    public final TranscriptionStage getStage() {
        return this.stage;
    }

    public final int getWaitingGroqCount() {
        List<LongVideoPartProgress> list = this.longParts;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((LongVideoPartProgress) it.next()).getStatus() == LongVideoPartStatus.WAITING_GROQ && (i = i + 1) < 0) {
                    AbstractC0394Ne.p0();
                    throw null;
                }
            }
        }
        return i;
    }

    public final String getWaitingLabel() {
        return this.waitingLabel;
    }

    public final Long getWaitingUntilMs() {
        return this.waitingUntilMs;
    }

    public int hashCode() {
        int iC = LM.c(this.longParts, AbstractC0329Kq.b(this.longTotalParts, AbstractC0329Kq.a(this.extractFraction, (this.stage.hashCode() + (this.projectId.hashCode() * 31)) * 31, 31), 31), 31);
        String str = this.waitingLabel;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.waitingUntilMs;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.failedPart;
        return Float.hashCode(this.progressFloor) + AbstractC2146s70.e(AbstractC2146s70.e(AbstractC2146s70.e((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31, 31, this.longKnown), 31, this.extractTranscoded), 31, this.splitFirst);
    }

    public final boolean isLong() {
        return this.longTotalParts > 1 || this.longKnown;
    }

    public String toString() {
        return "TranscriptionProgressState(projectId=" + this.projectId + ", stage=" + this.stage + ", extractFraction=" + this.extractFraction + ", longTotalParts=" + this.longTotalParts + ", longParts=" + this.longParts + ", waitingLabel=" + this.waitingLabel + ", waitingUntilMs=" + this.waitingUntilMs + ", failedPart=" + this.failedPart + ", longKnown=" + this.longKnown + ", extractTranscoded=" + this.extractTranscoded + ", splitFirst=" + this.splitFirst + ", progressFloor=" + this.progressFloor + ")";
    }

    public /* synthetic */ TranscriptionProgressState(String str, TranscriptionStage transcriptionStage, float f, int i, List list, String str2, Long l, Integer num, boolean z, boolean z2, boolean z3, float f2, int i2, AbstractC0949cl abstractC0949cl) {
        this(str, transcriptionStage, f, i, list, str2, l, num, (i2 & 256) != 0 ? false : z, (i2 & 512) != 0 ? false : z2, (i2 & 1024) != 0 ? false : z3, (i2 & 2048) != 0 ? 0.0f : f2);
    }
}
