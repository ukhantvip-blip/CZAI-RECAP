package a;

import java.io.IOException;

/* JADX INFO: renamed from: a.Oy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0440Oy extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f900a;

    public static C0440Oy a() {
        return new C0440Oy("Protocol message had invalid UTF-8.");
    }

    public static C0388My b() {
        return new C0388My("Protocol message tag had invalid wire type.");
    }

    public static C0440Oy c() {
        return new C0440Oy("CodedInputStream encountered a malformed varint.");
    }

    public static C0440Oy d() {
        return new C0440Oy("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static C0440Oy e() {
        return new C0440Oy("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
