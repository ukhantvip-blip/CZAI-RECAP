package okio;

import a.AbstractC0155Dy;
import a.InterfaceC1261gm;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.OpenOption;
import java.util.Arrays;

/* JADX INFO: renamed from: okio.-DeprecatedOkio, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1261gm
public final class DeprecatedOkio {
    public static final DeprecatedOkio INSTANCE = new DeprecatedOkio();

    private DeprecatedOkio() {
    }

    @InterfaceC1261gm
    public final Sink appendingSink(File file) {
        AbstractC0155Dy.u(file, "file");
        return Okio.appendingSink(file);
    }

    @InterfaceC1261gm
    public final Sink blackhole() {
        return Okio.blackhole();
    }

    @InterfaceC1261gm
    public final BufferedSink buffer(Sink sink) {
        AbstractC0155Dy.u(sink, "sink");
        return Okio.buffer(sink);
    }

    @InterfaceC1261gm
    public final Sink sink(File file) {
        AbstractC0155Dy.u(file, "file");
        return Okio__JvmOkioKt.sink$default(file, false, 1, null);
    }

    @InterfaceC1261gm
    public final Source source(File file) {
        AbstractC0155Dy.u(file, "file");
        return Okio.source(file);
    }

    @InterfaceC1261gm
    public final BufferedSource buffer(Source source) {
        AbstractC0155Dy.u(source, "source");
        return Okio.buffer(source);
    }

    @InterfaceC1261gm
    public final Sink sink(OutputStream outputStream) {
        AbstractC0155Dy.u(outputStream, "outputStream");
        return Okio.sink(outputStream);
    }

    @InterfaceC1261gm
    public final Source source(InputStream inputStream) {
        AbstractC0155Dy.u(inputStream, "inputStream");
        return Okio.source(inputStream);
    }

    @InterfaceC1261gm
    public final Sink sink(java.nio.file.Path path, OpenOption... openOptionArr) {
        AbstractC0155Dy.u(path, "path");
        AbstractC0155Dy.u(openOptionArr, "options");
        return Okio.sink(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
    }

    @InterfaceC1261gm
    public final Source source(java.nio.file.Path path, OpenOption... openOptionArr) {
        AbstractC0155Dy.u(path, "path");
        AbstractC0155Dy.u(openOptionArr, "options");
        return Okio.source(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
    }

    @InterfaceC1261gm
    public final Sink sink(Socket socket) {
        AbstractC0155Dy.u(socket, "socket");
        return Okio.sink(socket);
    }

    @InterfaceC1261gm
    public final Source source(Socket socket) {
        AbstractC0155Dy.u(socket, "socket");
        return Okio.source(socket);
    }
}
