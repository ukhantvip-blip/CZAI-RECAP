package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.Ts, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0564Ts implements InterfaceC0538Ss {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC0564Ts f1193a;
    public static final EnumC0564Ts b;
    public static final EnumC0564Ts c;
    public static final /* synthetic */ EnumC0564Ts[] d;

    static {
        EnumC0564Ts enumC0564Ts = new EnumC0564Ts("Active", 0);
        f1193a = enumC0564Ts;
        EnumC0564Ts enumC0564Ts2 = new EnumC0564Ts("ActiveParent", 1);
        b = enumC0564Ts2;
        EnumC0564Ts enumC0564Ts3 = new EnumC0564Ts("Captured", 2);
        EnumC0564Ts enumC0564Ts4 = new EnumC0564Ts("Inactive", 3);
        c = enumC0564Ts4;
        d = new EnumC0564Ts[]{enumC0564Ts, enumC0564Ts2, enumC0564Ts3, enumC0564Ts4};
    }

    public static EnumC0564Ts valueOf(String str) {
        return (EnumC0564Ts) Enum.valueOf(EnumC0564Ts.class, str);
    }

    public static EnumC0564Ts[] values() {
        return (EnumC0564Ts[]) d.clone();
    }

    public final boolean a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return true;
            }
            if (iOrdinal != 3) {
                throw new C2033qg();
            }
        }
        return false;
    }
}
