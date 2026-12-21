package a;

/* JADX INFO: loaded from: classes.dex */
public enum SN implements InterfaceC1739my {
    UNKNOWN_PREFIX(0),
    TINK(1),
    LEGACY(2),
    RAW(3),
    CRUNCHY(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1103a;

    SN(int i) {
        this.f1103a = i;
    }

    public static SN a(int i) {
        if (i == 0) {
            return UNKNOWN_PREFIX;
        }
        if (i == 1) {
            return TINK;
        }
        if (i == 2) {
            return LEGACY;
        }
        if (i == 3) {
            return RAW;
        }
        if (i != 4) {
            return null;
        }
        return CRUNCHY;
    }

    public final int b() {
        if (this != UNRECOGNIZED) {
            return this.f1103a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
