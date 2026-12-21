package a;

/* JADX INFO: renamed from: a.ch, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0945ch extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1679a;

    public C0945ch(String str) {
        this.f1679a = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f1679a;
    }
}
