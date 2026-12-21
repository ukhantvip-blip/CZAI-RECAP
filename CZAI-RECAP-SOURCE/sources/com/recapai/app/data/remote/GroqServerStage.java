package com.recapai.app.data.remote;

import a.AbstractC0155Dy;
import a.C2033qg;
import a.LM;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public interface GroqServerStage {

    public static final class Connecting implements GroqServerStage {
        public static final int $stable = 0;
        public static final Connecting INSTANCE = new Connecting();

        private Connecting() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Connecting);
        }

        public int hashCode() {
            return -1406213059;
        }

        @Override // com.recapai.app.data.remote.GroqServerStage
        public String label() {
            return DefaultImpls.label(this);
        }

        public String toString() {
            return "Connecting";
        }
    }

    public static final class DefaultImpls {
        public static String label(GroqServerStage groqServerStage) {
            if (AbstractC0155Dy.n(groqServerStage, Connecting.INSTANCE)) {
                return "Connecting to Groq server…";
            }
            if (AbstractC0155Dy.n(groqServerStage, SentWaiting.INSTANCE)) {
                return "Sent to Groq server — waiting for response…";
            }
            if (groqServerStage instanceof Responded) {
                Responded responded = (Responded) groqServerStage;
                return responded.getElapsedMs() < 1000 ? LM.m("Groq server responded in ", responded.getElapsedMs(), " ms") : String.format("Groq server responded in %.1f s", Arrays.copyOf(new Object[]{Double.valueOf(responded.getElapsedMs() / 1000.0d)}, 1));
            }
            if (groqServerStage instanceof Failed) {
                return LM.n("Could not reach Groq server: ", ((Failed) groqServerStage).getReason());
            }
            throw new C2033qg();
        }
    }

    public static final class Failed implements GroqServerStage {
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

        @Override // com.recapai.app.data.remote.GroqServerStage
        public String label() {
            return DefaultImpls.label(this);
        }

        public String toString() {
            return LM.o("Failed(reason=", this.reason, ")");
        }
    }

    public static final class Responded implements GroqServerStage {
        public static final int $stable = 0;
        private final long elapsedMs;

        public Responded(long j) {
            this.elapsedMs = j;
        }

        public static /* synthetic */ Responded copy$default(Responded responded, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = responded.elapsedMs;
            }
            return responded.copy(j);
        }

        public final long component1() {
            return this.elapsedMs;
        }

        public final Responded copy(long j) {
            return new Responded(j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Responded) && this.elapsedMs == ((Responded) obj).elapsedMs;
        }

        public final long getElapsedMs() {
            return this.elapsedMs;
        }

        public int hashCode() {
            return Long.hashCode(this.elapsedMs);
        }

        @Override // com.recapai.app.data.remote.GroqServerStage
        public String label() {
            return DefaultImpls.label(this);
        }

        public String toString() {
            return LM.m("Responded(elapsedMs=", this.elapsedMs, ")");
        }
    }

    public static final class SentWaiting implements GroqServerStage {
        public static final int $stable = 0;
        public static final SentWaiting INSTANCE = new SentWaiting();

        private SentWaiting() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SentWaiting);
        }

        public int hashCode() {
            return 600469168;
        }

        @Override // com.recapai.app.data.remote.GroqServerStage
        public String label() {
            return DefaultImpls.label(this);
        }

        public String toString() {
            return "SentWaiting";
        }
    }

    String label();
}
