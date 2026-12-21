package okhttp3;

import a.InterfaceC0695Yt;
import a.PA;
import java.security.cert.Certificate;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class Handshake$Companion$handshake$1 extends PA implements InterfaceC0695Yt {
    final /* synthetic */ List<Certificate> $peerCertificatesCopy;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Handshake$Companion$handshake$1(List<? extends Certificate> list) {
        super(0);
        this.$peerCertificatesCopy = list;
    }

    @Override // a.InterfaceC0695Yt
    public final List<Certificate> invoke() {
        return this.$peerCertificatesCopy;
    }
}
