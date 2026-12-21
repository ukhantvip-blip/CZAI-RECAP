package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.z80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2694z80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2694z80 f2881a;
    public static final EnumC2694z80 b;
    public static final EnumC2694z80 c;
    public static final EnumC2694z80 d;
    public static final /* synthetic */ EnumC2694z80[] e;

    static {
        EnumC2694z80 enumC2694z80 = new EnumC2694z80("StartInput", 0);
        f2881a = enumC2694z80;
        EnumC2694z80 enumC2694z81 = new EnumC2694z80("StopInput", 1);
        b = enumC2694z81;
        EnumC2694z80 enumC2694z82 = new EnumC2694z80("ShowKeyboard", 2);
        c = enumC2694z82;
        EnumC2694z80 enumC2694z83 = new EnumC2694z80("HideKeyboard", 3);
        d = enumC2694z83;
        e = new EnumC2694z80[]{enumC2694z80, enumC2694z81, enumC2694z82, enumC2694z83};
    }

    public static EnumC2694z80 valueOf(String str) {
        return (EnumC2694z80) Enum.valueOf(EnumC2694z80.class, str);
    }

    public static EnumC2694z80[] values() {
        return (EnumC2694z80[]) e.clone();
    }
}
