package a;

/* JADX INFO: renamed from: a.iA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1374iA implements InterfaceC1739my {
    UNKNOWN_STATUS(0),
    ENABLED(1),
    DISABLED(2),
    DESTROYED(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1949a;

    EnumC1374iA(int i) {
        this.f1949a = i;
    }

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f1949a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
