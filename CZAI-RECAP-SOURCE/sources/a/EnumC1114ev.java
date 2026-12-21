package a;

/* JADX INFO: renamed from: a.ev, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1114ev implements InterfaceC1739my {
    UNKNOWN_HASH(0),
    SHA1(1),
    SHA384(2),
    SHA256(3),
    SHA512(4),
    SHA224(5),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1789a;

    EnumC1114ev(int i) {
        this.f1789a = i;
    }

    public static EnumC1114ev a(int i) {
        if (i == 0) {
            return UNKNOWN_HASH;
        }
        if (i == 1) {
            return SHA1;
        }
        if (i == 2) {
            return SHA384;
        }
        if (i == 3) {
            return SHA256;
        }
        if (i == 4) {
            return SHA512;
        }
        if (i != 5) {
            return null;
        }
        return SHA224;
    }

    public final int b() {
        if (this != UNRECOGNIZED) {
            return this.f1789a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
