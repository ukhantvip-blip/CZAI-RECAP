package com.recapai.app.data.remote;

/* JADX INFO: loaded from: classes.dex */
public interface KeyVerification {

    public static final class Invalid implements KeyVerification {
        public static final int $stable = 0;
        public static final Invalid INSTANCE = new Invalid();

        private Invalid() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Invalid);
        }

        public int hashCode() {
            return 1532285310;
        }

        public String toString() {
            return "Invalid";
        }
    }

    public static final class NetworkError implements KeyVerification {
        public static final int $stable = 0;
        public static final NetworkError INSTANCE = new NetworkError();

        private NetworkError() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NetworkError);
        }

        public int hashCode() {
            return -126586541;
        }

        public String toString() {
            return "NetworkError";
        }
    }

    public static final class Valid implements KeyVerification {
        public static final int $stable = 0;
        public static final Valid INSTANCE = new Valid();

        private Valid() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Valid);
        }

        public int hashCode() {
            return -165567165;
        }

        public String toString() {
            return "Valid";
        }
    }
}
