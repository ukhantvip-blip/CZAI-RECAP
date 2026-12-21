package a;

import android.media.MediaDataSource;
import java.io.IOException;

/* JADX INFO: renamed from: a.iq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1420iq extends MediaDataSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1980a;
    public final /* synthetic */ C1809nq b;

    public C1420iq(C1809nq c1809nq) {
        this.b = c1809nq;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (j < 0) {
            return -1;
        }
        try {
            long j2 = this.f1980a;
            C1809nq c1809nq = this.b;
            if (j2 != j) {
                if (j2 >= 0 && j >= j2 + ((long) c1809nq.f2034a.available())) {
                    return -1;
                }
                c1809nq.b(j);
                this.f1980a = j;
            }
            if (i2 > c1809nq.f2034a.available()) {
                i2 = c1809nq.f2034a.available();
            }
            int i3 = c1809nq.read(bArr, i, i2);
            if (i3 >= 0) {
                this.f1980a += (long) i3;
                return i3;
            }
        } catch (IOException unused) {
        }
        this.f1980a = -1L;
        return -1;
    }
}
