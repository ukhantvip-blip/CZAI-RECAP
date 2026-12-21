package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.Wu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0644Wu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC0644Wu f1362a;
    public static final EnumC0644Wu b;
    public static final EnumC0644Wu c;
    public static final /* synthetic */ EnumC0644Wu[] d;

    static {
        EnumC0644Wu enumC0644Wu = new EnumC0644Wu("TopLeft", 0);
        f1362a = enumC0644Wu;
        EnumC0644Wu enumC0644Wu2 = new EnumC0644Wu("TopRight", 1);
        b = enumC0644Wu2;
        EnumC0644Wu enumC0644Wu3 = new EnumC0644Wu("TopMiddle", 2);
        c = enumC0644Wu3;
        d = new EnumC0644Wu[]{enumC0644Wu, enumC0644Wu2, enumC0644Wu3};
    }

    public static EnumC0644Wu valueOf(String str) {
        return (EnumC0644Wu) Enum.valueOf(EnumC0644Wu.class, str);
    }

    public static EnumC0644Wu[] values() {
        return (EnumC0644Wu[]) d.clone();
    }
}
