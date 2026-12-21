package retrofit2;

import a.C2258tb0;
import a.InterfaceC0721Zt;
import a.PA;

/* JADX INFO: loaded from: classes2.dex */
public final class KotlinExtensions$awaitResponse$2$1 extends PA implements InterfaceC0721Zt {
    final /* synthetic */ Call<T> $this_awaitResponse;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinExtensions$awaitResponse$2$1(Call<T> call) {
        super(1);
        this.$this_awaitResponse = call;
    }

    @Override // a.InterfaceC0721Zt
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return C2258tb0.f2566a;
    }

    public final void invoke(Throwable th) {
        this.$this_awaitResponse.cancel();
    }
}
