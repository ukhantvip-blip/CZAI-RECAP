package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.AbstractC0329Kq;
import a.AbstractC0949cl;
import a.AbstractC1324hb;
import a.AbstractC2146s70;
import a.J7;
import a.LM;
import java.util.List;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: loaded from: classes.dex */
public interface ApiTranslationProgress {

    public static final class AllBusyWaiting implements ApiTranslationProgress {
        public static final int $stable = 0;
        private final int waitedSeconds;

        public AllBusyWaiting(int i) {
            this.waitedSeconds = i;
        }

        public static /* synthetic */ AllBusyWaiting copy$default(AllBusyWaiting allBusyWaiting, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = allBusyWaiting.waitedSeconds;
            }
            return allBusyWaiting.copy(i);
        }

        public final int component1() {
            return this.waitedSeconds;
        }

        public final AllBusyWaiting copy(int i) {
            return new AllBusyWaiting(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AllBusyWaiting) && this.waitedSeconds == ((AllBusyWaiting) obj).waitedSeconds;
        }

        public final int getWaitedSeconds() {
            return this.waitedSeconds;
        }

        public int hashCode() {
            return Integer.hashCode(this.waitedSeconds);
        }

        public String toString() {
            return AbstractC2146s70.h(this.waitedSeconds, "AllBusyWaiting(waitedSeconds=", ")");
        }
    }

    public static final class BriefPreparing implements ApiTranslationProgress {
        public static final int $stable = 0;
        public static final BriefPreparing INSTANCE = new BriefPreparing();

        private BriefPreparing() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof BriefPreparing);
        }

        public int hashCode() {
            return -43360847;
        }

        public String toString() {
            return "BriefPreparing";
        }
    }

    public static final class BriefReading implements ApiTranslationProgress {
        public static final int $stable = 0;
        private final int totalLines;

        public BriefReading(int i) {
            this.totalLines = i;
        }

        public static /* synthetic */ BriefReading copy$default(BriefReading briefReading, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = briefReading.totalLines;
            }
            return briefReading.copy(i);
        }

        public final int component1() {
            return this.totalLines;
        }

        public final BriefReading copy(int i) {
            return new BriefReading(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof BriefReading) && this.totalLines == ((BriefReading) obj).totalLines;
        }

        public final int getTotalLines() {
            return this.totalLines;
        }

        public int hashCode() {
            return Integer.hashCode(this.totalLines);
        }

        public String toString() {
            return AbstractC2146s70.h(this.totalLines, "BriefReading(totalLines=", ")");
        }
    }

    public static final class FixBusyWaiting implements ApiTranslationProgress {
        public static final int $stable = 0;
        private final LlmProvider provider;

        public FixBusyWaiting(LlmProvider llmProvider) {
            AbstractC0155Dy.u(llmProvider, "provider");
            this.provider = llmProvider;
        }

        public static /* synthetic */ FixBusyWaiting copy$default(FixBusyWaiting fixBusyWaiting, LlmProvider llmProvider, int i, Object obj) {
            if ((i & 1) != 0) {
                llmProvider = fixBusyWaiting.provider;
            }
            return fixBusyWaiting.copy(llmProvider);
        }

        public final LlmProvider component1() {
            return this.provider;
        }

        public final FixBusyWaiting copy(LlmProvider llmProvider) {
            AbstractC0155Dy.u(llmProvider, "provider");
            return new FixBusyWaiting(llmProvider);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FixBusyWaiting) && this.provider == ((FixBusyWaiting) obj).provider;
        }

        public final LlmProvider getProvider() {
            return this.provider;
        }

        public int hashCode() {
            return this.provider.hashCode();
        }

        public String toString() {
            return "FixBusyWaiting(provider=" + this.provider + ")";
        }
    }

    public static final class FixingLines implements ApiTranslationProgress {
        public static final int $stable = 0;
        private final int count;
        private final int round;

        public FixingLines(int i, int i2) {
            this.count = i;
            this.round = i2;
        }

        public static /* synthetic */ FixingLines copy$default(FixingLines fixingLines, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = fixingLines.count;
            }
            if ((i3 & 2) != 0) {
                i2 = fixingLines.round;
            }
            return fixingLines.copy(i, i2);
        }

        public final int component1() {
            return this.count;
        }

        public final int component2() {
            return this.round;
        }

        public final FixingLines copy(int i, int i2) {
            return new FixingLines(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FixingLines)) {
                return false;
            }
            FixingLines fixingLines = (FixingLines) obj;
            return this.count == fixingLines.count && this.round == fixingLines.round;
        }

        public final int getCount() {
            return this.count;
        }

        public final int getRound() {
            return this.round;
        }

        public int hashCode() {
            return Integer.hashCode(this.round) + (Integer.hashCode(this.count) * 31);
        }

        public String toString() {
            return AbstractC0329Kq.g("FixingLines(count=", this.count, ", round=", this.round, ")");
        }

        public /* synthetic */ FixingLines(int i, int i2, int i3, AbstractC0949cl abstractC0949cl) {
            this(i, (i3 & 2) != 0 ? 1 : i2);
        }
    }

    public static final class KeySwitched implements ApiTranslationProgress {
        public static final int $stable = 0;
        private final String label;
        private final String maskedKey;
        private final String message;

        public KeySwitched(String str, String str2, String str3) {
            AbstractC0155Dy.u(str, AnnotatedPrivateKey.LABEL);
            AbstractC0155Dy.u(str3, "message");
            this.label = str;
            this.maskedKey = str2;
            this.message = str3;
        }

        public static /* synthetic */ KeySwitched copy$default(KeySwitched keySwitched, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = keySwitched.label;
            }
            if ((i & 2) != 0) {
                str2 = keySwitched.maskedKey;
            }
            if ((i & 4) != 0) {
                str3 = keySwitched.message;
            }
            return keySwitched.copy(str, str2, str3);
        }

        public final String component1() {
            return this.label;
        }

        public final String component2() {
            return this.maskedKey;
        }

        public final String component3() {
            return this.message;
        }

        public final KeySwitched copy(String str, String str2, String str3) {
            AbstractC0155Dy.u(str, AnnotatedPrivateKey.LABEL);
            AbstractC0155Dy.u(str3, "message");
            return new KeySwitched(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof KeySwitched)) {
                return false;
            }
            KeySwitched keySwitched = (KeySwitched) obj;
            return AbstractC0155Dy.n(this.label, keySwitched.label) && AbstractC0155Dy.n(this.maskedKey, keySwitched.maskedKey) && AbstractC0155Dy.n(this.message, keySwitched.message);
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getMaskedKey() {
            return this.maskedKey;
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            int iHashCode = this.label.hashCode() * 31;
            String str = this.maskedKey;
            return this.message.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
        }

        public String toString() {
            String str = this.label;
            String str2 = this.maskedKey;
            return AbstractC2146s70.m(AbstractC2146s70.n("KeySwitched(label=", str, ", maskedKey=", str2, ", message="), this.message, ")");
        }
    }

    public static final class ModelSwitched implements ApiTranslationProgress {
        public static final int $stable = 0;
        private final String fromModel;
        private final String message;
        private final AutoSwitchReason reason;
        private final String toModel;

        public ModelSwitched(String str, String str2, AutoSwitchReason autoSwitchReason, String str3) {
            AbstractC0155Dy.u(str, "fromModel");
            AbstractC0155Dy.u(str2, "toModel");
            AbstractC0155Dy.u(autoSwitchReason, "reason");
            AbstractC0155Dy.u(str3, "message");
            this.fromModel = str;
            this.toModel = str2;
            this.reason = autoSwitchReason;
            this.message = str3;
        }

        public static /* synthetic */ ModelSwitched copy$default(ModelSwitched modelSwitched, String str, String str2, AutoSwitchReason autoSwitchReason, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = modelSwitched.fromModel;
            }
            if ((i & 2) != 0) {
                str2 = modelSwitched.toModel;
            }
            if ((i & 4) != 0) {
                autoSwitchReason = modelSwitched.reason;
            }
            if ((i & 8) != 0) {
                str3 = modelSwitched.message;
            }
            return modelSwitched.copy(str, str2, autoSwitchReason, str3);
        }

        public final String component1() {
            return this.fromModel;
        }

        public final String component2() {
            return this.toModel;
        }

        public final AutoSwitchReason component3() {
            return this.reason;
        }

        public final String component4() {
            return this.message;
        }

        public final ModelSwitched copy(String str, String str2, AutoSwitchReason autoSwitchReason, String str3) {
            AbstractC0155Dy.u(str, "fromModel");
            AbstractC0155Dy.u(str2, "toModel");
            AbstractC0155Dy.u(autoSwitchReason, "reason");
            AbstractC0155Dy.u(str3, "message");
            return new ModelSwitched(str, str2, autoSwitchReason, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ModelSwitched)) {
                return false;
            }
            ModelSwitched modelSwitched = (ModelSwitched) obj;
            return AbstractC0155Dy.n(this.fromModel, modelSwitched.fromModel) && AbstractC0155Dy.n(this.toModel, modelSwitched.toModel) && this.reason == modelSwitched.reason && AbstractC0155Dy.n(this.message, modelSwitched.message);
        }

        public final String getFromModel() {
            return this.fromModel;
        }

        public final String getMessage() {
            return this.message;
        }

        public final AutoSwitchReason getReason() {
            return this.reason;
        }

        public final String getToModel() {
            return this.toModel;
        }

        public int hashCode() {
            return this.message.hashCode() + ((this.reason.hashCode() + AbstractC2146s70.d(this.fromModel.hashCode() * 31, 31, this.toModel)) * 31);
        }

        public String toString() {
            String str = this.fromModel;
            String str2 = this.toModel;
            AutoSwitchReason autoSwitchReason = this.reason;
            String str3 = this.message;
            StringBuilder sbN = AbstractC2146s70.n("ModelSwitched(fromModel=", str, ", toModel=", str2, ", reason=");
            sbN.append(autoSwitchReason);
            sbN.append(", message=");
            sbN.append(str3);
            sbN.append(")");
            return sbN.toString();
        }
    }

    public static final class OpenRouterSlow implements ApiTranslationProgress {
        public static final int $stable = 0;
        private final String model;

        public OpenRouterSlow(String str) {
            AbstractC0155Dy.u(str, "model");
            this.model = str;
        }

        public static /* synthetic */ OpenRouterSlow copy$default(OpenRouterSlow openRouterSlow, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = openRouterSlow.model;
            }
            return openRouterSlow.copy(str);
        }

        public final String component1() {
            return this.model;
        }

        public final OpenRouterSlow copy(String str) {
            AbstractC0155Dy.u(str, "model");
            return new OpenRouterSlow(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OpenRouterSlow) && AbstractC0155Dy.n(this.model, ((OpenRouterSlow) obj).model);
        }

        public final String getModel() {
            return this.model;
        }

        public int hashCode() {
            return this.model.hashCode();
        }

        public String toString() {
            return LM.o("OpenRouterSlow(model=", this.model, ")");
        }
    }

    public static final class PartStarted implements ApiTranslationProgress {
        public static final int $stable = 0;
        private final int part;
        private final int totalParts;

        public PartStarted(int i, int i2) {
            this.part = i;
            this.totalParts = i2;
        }

        public static /* synthetic */ PartStarted copy$default(PartStarted partStarted, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = partStarted.part;
            }
            if ((i3 & 2) != 0) {
                i2 = partStarted.totalParts;
            }
            return partStarted.copy(i, i2);
        }

        public final int component1() {
            return this.part;
        }

        public final int component2() {
            return this.totalParts;
        }

        public final PartStarted copy(int i, int i2) {
            return new PartStarted(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PartStarted)) {
                return false;
            }
            PartStarted partStarted = (PartStarted) obj;
            return this.part == partStarted.part && this.totalParts == partStarted.totalParts;
        }

        public final int getPart() {
            return this.part;
        }

        public final int getTotalParts() {
            return this.totalParts;
        }

        public int hashCode() {
            return Integer.hashCode(this.totalParts) + (Integer.hashCode(this.part) * 31);
        }

        public String toString() {
            return AbstractC0329Kq.g("PartStarted(part=", this.part, ", totalParts=", this.totalParts, ")");
        }
    }

    public static final class Paused implements ApiTranslationProgress {
        public static final int $stable = 0;
        public static final Paused INSTANCE = new Paused();

        private Paused() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Paused);
        }

        public int hashCode() {
            return -349943499;
        }

        public String toString() {
            return "Paused";
        }
    }

    public static final class RateLimited implements ApiTranslationProgress {
        public static final int $stable = 0;
        private final int attempt;
        private final long waitMs;

        public RateLimited(int i, long j) {
            this.attempt = i;
            this.waitMs = j;
        }

        public static /* synthetic */ RateLimited copy$default(RateLimited rateLimited, int i, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = rateLimited.attempt;
            }
            if ((i2 & 2) != 0) {
                j = rateLimited.waitMs;
            }
            return rateLimited.copy(i, j);
        }

        public final int component1() {
            return this.attempt;
        }

        public final long component2() {
            return this.waitMs;
        }

        public final RateLimited copy(int i, long j) {
            return new RateLimited(i, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RateLimited)) {
                return false;
            }
            RateLimited rateLimited = (RateLimited) obj;
            return this.attempt == rateLimited.attempt && this.waitMs == rateLimited.waitMs;
        }

        public final int getAttempt() {
            return this.attempt;
        }

        public final long getWaitMs() {
            return this.waitMs;
        }

        public int hashCode() {
            return Long.hashCode(this.waitMs) + (Integer.hashCode(this.attempt) * 31);
        }

        public String toString() {
            return "RateLimited(attempt=" + this.attempt + ", waitMs=" + this.waitMs + ")";
        }
    }

    public static final class ServerBusy implements ApiTranslationProgress {
        public static final int $stable = 0;
        private final int attempt;
        private final long waitMs;

        public ServerBusy(int i, long j) {
            this.attempt = i;
            this.waitMs = j;
        }

        public static /* synthetic */ ServerBusy copy$default(ServerBusy serverBusy, int i, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = serverBusy.attempt;
            }
            if ((i2 & 2) != 0) {
                j = serverBusy.waitMs;
            }
            return serverBusy.copy(i, j);
        }

        public final int component1() {
            return this.attempt;
        }

        public final long component2() {
            return this.waitMs;
        }

        public final ServerBusy copy(int i, long j) {
            return new ServerBusy(i, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ServerBusy)) {
                return false;
            }
            ServerBusy serverBusy = (ServerBusy) obj;
            return this.attempt == serverBusy.attempt && this.waitMs == serverBusy.waitMs;
        }

        public final int getAttempt() {
            return this.attempt;
        }

        public final long getWaitMs() {
            return this.waitMs;
        }

        public int hashCode() {
            return Long.hashCode(this.waitMs) + (Integer.hashCode(this.attempt) * 31);
        }

        public String toString() {
            return "ServerBusy(attempt=" + this.attempt + ", waitMs=" + this.waitMs + ")";
        }
    }

    public static final class TimedOut implements ApiTranslationProgress {
        public static final int $stable = 0;
        private final int attempt;
        private final int maxAttempts;
        private final long timeoutMs;
        private final long waitMs;

        public TimedOut(int i, int i2, long j, long j2) {
            this.attempt = i;
            this.maxAttempts = i2;
            this.waitMs = j;
            this.timeoutMs = j2;
        }

        public static /* synthetic */ TimedOut copy$default(TimedOut timedOut, int i, int i2, long j, long j2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = timedOut.attempt;
            }
            if ((i3 & 2) != 0) {
                i2 = timedOut.maxAttempts;
            }
            int i4 = i2;
            if ((i3 & 4) != 0) {
                j = timedOut.waitMs;
            }
            long j3 = j;
            if ((i3 & 8) != 0) {
                j2 = timedOut.timeoutMs;
            }
            return timedOut.copy(i, i4, j3, j2);
        }

        public final int component1() {
            return this.attempt;
        }

        public final int component2() {
            return this.maxAttempts;
        }

        public final long component3() {
            return this.waitMs;
        }

        public final long component4() {
            return this.timeoutMs;
        }

        public final TimedOut copy(int i, int i2, long j, long j2) {
            return new TimedOut(i, i2, j, j2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TimedOut)) {
                return false;
            }
            TimedOut timedOut = (TimedOut) obj;
            return this.attempt == timedOut.attempt && this.maxAttempts == timedOut.maxAttempts && this.waitMs == timedOut.waitMs && this.timeoutMs == timedOut.timeoutMs;
        }

        public final int getAttempt() {
            return this.attempt;
        }

        public final int getMaxAttempts() {
            return this.maxAttempts;
        }

        public final long getTimeoutMs() {
            return this.timeoutMs;
        }

        public final long getWaitMs() {
            return this.waitMs;
        }

        public int hashCode() {
            return Long.hashCode(this.timeoutMs) + LM.b(AbstractC0329Kq.b(this.maxAttempts, Integer.hashCode(this.attempt) * 31, 31), 31, this.waitMs);
        }

        public String toString() {
            int i = this.attempt;
            int i2 = this.maxAttempts;
            long j = this.waitMs;
            long j2 = this.timeoutMs;
            StringBuilder sbL = AbstractC1324hb.l("TimedOut(attempt=", i, ", maxAttempts=", i2, ", waitMs=");
            sbL.append(j);
            sbL.append(", timeoutMs=");
            sbL.append(j2);
            sbL.append(")");
            return sbL.toString();
        }
    }

    public static final class PartSaved implements ApiTranslationProgress {
        public static final int $stable = 0;
        private final boolean fromCache;
        private final int lines;
        private final int part;
        private final int totalParts;

        public PartSaved(int i, int i2, int i3, boolean z) {
            this.part = i;
            this.totalParts = i2;
            this.lines = i3;
            this.fromCache = z;
        }

        public static /* synthetic */ PartSaved copy$default(PartSaved partSaved, int i, int i2, int i3, boolean z, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = partSaved.part;
            }
            if ((i4 & 2) != 0) {
                i2 = partSaved.totalParts;
            }
            if ((i4 & 4) != 0) {
                i3 = partSaved.lines;
            }
            if ((i4 & 8) != 0) {
                z = partSaved.fromCache;
            }
            return partSaved.copy(i, i2, i3, z);
        }

        public final int component1() {
            return this.part;
        }

        public final int component2() {
            return this.totalParts;
        }

        public final int component3() {
            return this.lines;
        }

        public final boolean component4() {
            return this.fromCache;
        }

        public final PartSaved copy(int i, int i2, int i3, boolean z) {
            return new PartSaved(i, i2, i3, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PartSaved)) {
                return false;
            }
            PartSaved partSaved = (PartSaved) obj;
            return this.part == partSaved.part && this.totalParts == partSaved.totalParts && this.lines == partSaved.lines && this.fromCache == partSaved.fromCache;
        }

        public final boolean getFromCache() {
            return this.fromCache;
        }

        public final int getLines() {
            return this.lines;
        }

        public final int getPart() {
            return this.part;
        }

        public final int getTotalParts() {
            return this.totalParts;
        }

        public int hashCode() {
            return Boolean.hashCode(this.fromCache) + AbstractC0329Kq.b(this.lines, AbstractC0329Kq.b(this.totalParts, Integer.hashCode(this.part) * 31, 31), 31);
        }

        public String toString() {
            int i = this.part;
            int i2 = this.totalParts;
            int i3 = this.lines;
            boolean z = this.fromCache;
            StringBuilder sbL = AbstractC1324hb.l("PartSaved(part=", i, ", totalParts=", i2, ", lines=");
            sbL.append(i3);
            sbL.append(", fromCache=");
            sbL.append(z);
            sbL.append(")");
            return sbL.toString();
        }

        public /* synthetic */ PartSaved(int i, int i2, int i3, boolean z, int i4, AbstractC0949cl abstractC0949cl) {
            this(i, i2, i3, (i4 & 8) != 0 ? false : z);
        }
    }

    public static final class Refilling implements ApiTranslationProgress {
        public static final int $stable = 8;
        private final int attempt;
        private final List<Integer> missing;
        private final int part;
        private final int totalLines;
        private final int totalParts;

        public Refilling(int i, int i2, List<Integer> list, int i3, int i4) {
            AbstractC0155Dy.u(list, "missing");
            this.part = i;
            this.totalParts = i2;
            this.missing = list;
            this.attempt = i3;
            this.totalLines = i4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Refilling copy$default(Refilling refilling, int i, int i2, List list, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = refilling.part;
            }
            if ((i5 & 2) != 0) {
                i2 = refilling.totalParts;
            }
            int i6 = i2;
            if ((i5 & 4) != 0) {
                list = refilling.missing;
            }
            List list2 = list;
            if ((i5 & 8) != 0) {
                i3 = refilling.attempt;
            }
            int i7 = i3;
            if ((i5 & 16) != 0) {
                i4 = refilling.totalLines;
            }
            return refilling.copy(i, i6, list2, i7, i4);
        }

        public final int component1() {
            return this.part;
        }

        public final int component2() {
            return this.totalParts;
        }

        public final List<Integer> component3() {
            return this.missing;
        }

        public final int component4() {
            return this.attempt;
        }

        public final int component5() {
            return this.totalLines;
        }

        public final Refilling copy(int i, int i2, List<Integer> list, int i3, int i4) {
            AbstractC0155Dy.u(list, "missing");
            return new Refilling(i, i2, list, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Refilling)) {
                return false;
            }
            Refilling refilling = (Refilling) obj;
            return this.part == refilling.part && this.totalParts == refilling.totalParts && AbstractC0155Dy.n(this.missing, refilling.missing) && this.attempt == refilling.attempt && this.totalLines == refilling.totalLines;
        }

        public final int getAttempt() {
            return this.attempt;
        }

        public final List<Integer> getMissing() {
            return this.missing;
        }

        public final int getPart() {
            return this.part;
        }

        public final int getTotalLines() {
            return this.totalLines;
        }

        public final int getTotalParts() {
            return this.totalParts;
        }

        public int hashCode() {
            return Integer.hashCode(this.totalLines) + AbstractC0329Kq.b(this.attempt, LM.c(this.missing, AbstractC0329Kq.b(this.totalParts, Integer.hashCode(this.part) * 31, 31), 31), 31);
        }

        public String toString() {
            int i = this.part;
            int i2 = this.totalParts;
            List<Integer> list = this.missing;
            int i3 = this.attempt;
            int i4 = this.totalLines;
            StringBuilder sbL = AbstractC1324hb.l("Refilling(part=", i, ", totalParts=", i2, ", missing=");
            sbL.append(list);
            sbL.append(", attempt=");
            sbL.append(i3);
            sbL.append(", totalLines=");
            return J7.n(sbL, i4, ")");
        }

        public /* synthetic */ Refilling(int i, int i2, List list, int i3, int i4, int i5, AbstractC0949cl abstractC0949cl) {
            this(i, i2, list, i3, (i5 & 16) != 0 ? 0 : i4);
        }
    }
}
