package a;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class Y20 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f1420a;

    static {
        int[] iArr = new int[W20.values().length];
        try {
            iArr[W20.DIP_BLACK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[W20.WHITE_FLASH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[W20.ZOOM_PUNCH.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[W20.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f1420a = iArr;
    }
}
