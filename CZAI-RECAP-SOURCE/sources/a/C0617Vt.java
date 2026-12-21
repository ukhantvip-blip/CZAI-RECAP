package a;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: renamed from: a.Vt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0617Vt implements V50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteProgram f1306a;

    public C0617Vt(SQLiteProgram sQLiteProgram) {
        AbstractC0155Dy.u(sQLiteProgram, "delegate");
        this.f1306a = sQLiteProgram;
    }

    @Override // a.V50
    public final void B(int i, byte[] bArr) {
        this.f1306a.bindBlob(i, bArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f1306a.close();
    }

    @Override // a.V50
    public final void i(int i, String str) {
        AbstractC0155Dy.u(str, "value");
        this.f1306a.bindString(i, str);
    }

    @Override // a.V50
    public final void j(double d, int i) {
        this.f1306a.bindDouble(i, d);
    }

    @Override // a.V50
    public final void q(int i) {
        this.f1306a.bindNull(i);
    }

    @Override // a.V50
    public final void v(int i, long j) {
        this.f1306a.bindLong(i, j);
    }
}
