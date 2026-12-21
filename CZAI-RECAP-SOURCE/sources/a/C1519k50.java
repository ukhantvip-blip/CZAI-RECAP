package a;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: renamed from: a.k50, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1519k50 extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f2049a;
    public final ByteBuffer b;
    public final int c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final byte[] h;
    public int j;
    public final InterfaceC1209g50 k;
    public final int l;
    public final int m;

    public C1519k50(AbstractC0996dL abstractC0996dL, InputStream inputStream, byte[] bArr) {
        super(inputStream);
        this.k = abstractC0996dL.g();
        this.c = abstractC0996dL.e();
        this.h = Arrays.copyOf(bArr, bArr.length);
        int iD = abstractC0996dL.d();
        this.l = iD;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iD + 1);
        this.f2049a = byteBufferAllocate;
        byteBufferAllocate.limit(0);
        this.m = iD - abstractC0996dL.c();
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(abstractC0996dL.f() + 16);
        this.b = byteBufferAllocate2;
        byteBufferAllocate2.limit(0);
        this.d = false;
        this.e = false;
        this.f = false;
        this.j = 0;
        this.g = false;
    }

    public final void a() throws IOException {
        byte b;
        while (!this.e && this.f2049a.remaining() > 0) {
            int i = ((FilterInputStream) this).in.read(this.f2049a.array(), this.f2049a.position(), this.f2049a.remaining());
            if (i > 0) {
                ByteBuffer byteBuffer = this.f2049a;
                byteBuffer.position(byteBuffer.position() + i);
            } else if (i == -1) {
                this.e = true;
            } else if (i == 0) {
                throw new IOException("Could not read bytes from the ciphertext stream");
            }
        }
        if (this.e) {
            b = 0;
        } else {
            ByteBuffer byteBuffer2 = this.f2049a;
            b = byteBuffer2.get(byteBuffer2.position() - 1);
            ByteBuffer byteBuffer3 = this.f2049a;
            byteBuffer3.position(byteBuffer3.position() - 1);
        }
        this.f2049a.flip();
        this.b.clear();
        try {
            this.k.h(this.f2049a, this.j, this.e, this.b);
            this.j++;
            this.b.flip();
            this.f2049a.clear();
            if (this.e) {
                return;
            }
            this.f2049a.clear();
            this.f2049a.limit(this.l + 1);
            this.f2049a.put(b);
        } catch (GeneralSecurityException e) {
            this.g = true;
            this.b.limit(0);
            throw new IOException(e.getMessage() + "\n" + toString() + "\nsegmentNr:" + this.j + " endOfCiphertext:" + this.e, e);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        return this.b.remaining();
    }

    public final void b() throws IOException {
        if (this.d) {
            this.g = true;
            this.b.limit(0);
            throw new IOException("Decryption failed.");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.c);
        while (byteBufferAllocate.remaining() > 0) {
            int i = ((FilterInputStream) this).in.read(byteBufferAllocate.array(), byteBufferAllocate.position(), byteBufferAllocate.remaining());
            if (i == -1) {
                this.g = true;
                this.b.limit(0);
                throw new IOException("Ciphertext is too short");
            }
            if (i == 0) {
                throw new IOException("Could not read bytes from the ciphertext stream");
            }
            byteBufferAllocate.position(byteBufferAllocate.position() + i);
        }
        byteBufferAllocate.flip();
        try {
            this.k.d(byteBufferAllocate, this.h);
            this.d = true;
        } catch (GeneralSecurityException e) {
            throw new IOException(e);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        byte[] bArr = new byte[1];
        int i = read(bArr, 0, 1);
        if (i == 1) {
            return bArr[0] & 255;
        }
        if (i == -1) {
            return i;
        }
        throw new IOException("Reading failed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) {
        int i;
        long j2 = this.l;
        if (j <= 0) {
            return 0L;
        }
        int iMin = (int) Math.min(j2, j);
        byte[] bArr = new byte[iMin];
        long j3 = j;
        while (j3 > 0 && (i = read(bArr, 0, (int) Math.min(iMin, j3))) > 0) {
            j3 -= (long) i;
        }
        return j - j3;
    }

    public final synchronized String toString() {
        return "StreamingAeadDecryptingStream\nsegmentNr:" + this.j + "\nciphertextSegmentSize:" + this.l + "\nheaderRead:" + this.d + "\nendOfCiphertext:" + this.e + "\nendOfPlaintext:" + this.f + "\ndecryptionErrorOccured:" + this.g + "\nciphertextSgement position:" + this.f2049a.position() + " limit:" + this.f2049a.limit() + "\nplaintextSegment position:" + this.b.position() + " limit:" + this.b.limit();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i, int i2) {
        try {
            if (!this.g) {
                if (!this.d) {
                    b();
                    this.f2049a.clear();
                    this.f2049a.limit(this.m + 1);
                }
                if (this.f) {
                    return -1;
                }
                int i3 = 0;
                while (i3 < i2) {
                    if (this.b.remaining() == 0) {
                        if (this.e) {
                            this.f = true;
                            break;
                        }
                        a();
                    }
                    int iMin = Math.min(this.b.remaining(), i2 - i3);
                    this.b.get(bArr, i3 + i, iMin);
                    i3 += iMin;
                }
                if (i3 == 0 && this.f) {
                    return -1;
                }
                return i3;
            }
            throw new IOException("Decryption failed.");
        } catch (Throwable th) {
            throw th;
        }
    }
}
