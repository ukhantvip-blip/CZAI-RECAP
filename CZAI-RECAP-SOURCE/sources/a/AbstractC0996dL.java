package a;

import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: a.dL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0996dL implements InterfaceC1365i50 {
    @Override // a.InterfaceC1365i50
    public final InputStream a(InputStream inputStream, byte[] bArr) {
        return new C1519k50(this, inputStream, bArr);
    }

    @Override // a.InterfaceC1365i50
    public final OutputStream b(FileOutputStream fileOutputStream, byte[] bArr) {
        return new C1597l50(this, fileOutputStream, bArr);
    }

    public abstract int c();

    public abstract int d();

    public abstract int e();

    public abstract int f();

    public abstract InterfaceC1209g50 g();

    public abstract InterfaceC1287h50 h(byte[] bArr);
}
