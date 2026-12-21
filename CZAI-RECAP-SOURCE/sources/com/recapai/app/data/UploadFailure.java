package com.recapai.app.data;

import a.AbstractC2146s70;

/* JADX INFO: loaded from: classes.dex */
public interface UploadFailure {

    public static final class Http implements UploadFailure {
        public static final int $stable = 0;
        private final int code;

        public Http(int i) {
            this.code = i;
        }

        public static /* synthetic */ Http copy$default(Http http, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = http.code;
            }
            return http.copy(i);
        }

        public final int component1() {
            return this.code;
        }

        public final Http copy(int i) {
            return new Http(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Http) && this.code == ((Http) obj).code;
        }

        public final int getCode() {
            return this.code;
        }

        public int hashCode() {
            return Integer.hashCode(this.code);
        }

        public String toString() {
            return AbstractC2146s70.h(this.code, "Http(code=", ")");
        }
    }

    public static final class Network implements UploadFailure {
        public static final int $stable = 0;
        public static final Network INSTANCE = new Network();

        private Network() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Network);
        }

        public int hashCode() {
            return -1693883226;
        }

        public String toString() {
            return "Network";
        }
    }
}
