package a;

import java.io.IOException;

/* JADX INFO: renamed from: a.Ny, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0414Ny extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f846a;

    public static C0414Ny a() {
        return new C0414Ny("Protocol message contained an invalid tag (zero).");
    }

    public static C0414Ny b() {
        return new C0414Ny("Protocol message had invalid UTF-8.");
    }

    public static C0362Ly c() {
        return new C0362Ly("Protocol message tag had invalid wire type.");
    }

    public static C0414Ny d() {
        return new C0414Ny("CodedInputStream encountered a malformed varint.");
    }

    public static C0414Ny e() {
        return new C0414Ny("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static C0414Ny f() {
        return new C0414Ny("Failed to parse the message.");
    }

    public static C0414Ny g() {
        return new C0414Ny("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
