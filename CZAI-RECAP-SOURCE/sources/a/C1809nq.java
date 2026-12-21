package a;

import androidx.media3.common.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: a.nq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1809nq extends C1497jq {
    public C1809nq(byte[] bArr) {
        super(bArr);
        this.f2034a.mark(Log.LOG_LEVEL_OFF);
    }

    public final void b(long j) throws IOException {
        int i = this.c;
        if (i > j) {
            this.c = 0;
            this.f2034a.reset();
        } else {
            j -= (long) i;
        }
        a((int) j);
    }

    public C1809nq(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f2034a.mark(Log.LOG_LEVEL_OFF);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
