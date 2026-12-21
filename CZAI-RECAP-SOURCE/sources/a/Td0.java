package a;

import com.recapai.app.data.VoiceoverFallbacks;
import com.recapai.app.data.VoiceoverRepository;
import com.recapai.app.data.VoxServerLive;
import com.recapai.app.data.VoxcpmPerLine;
import com.recapai.app.data.media.Mp3SilenceTrimmer;
import com.recapai.app.data.remote.VoxCpmClient;
import com.recapai.app.ui.components.VoicePickerComponentsKt;
import com.recapai.app.ui.screens.VoiceOverScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Td0 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1183a;

    public /* synthetic */ Td0(int i) {
        this.f1183a = i;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f1183a) {
            case 0:
                return VoiceOverScreenKt.VoiceOverScreen$lambda$1$lambda$0(((Integer) obj).intValue());
            case 1:
                return VoicePickerComponentsKt.VoicePickerDialog$lambda$8$lambda$7(((Boolean) obj).booleanValue());
            case 2:
                return VoicePickerComponentsKt.VoicePickerDialog$lambda$10$lambda$9(((Boolean) obj).booleanValue());
            case 3:
                return VoicePickerComponentsKt.VoicePickerDialog$lambda$12$lambda$11(((Boolean) obj).booleanValue());
            case 4:
                return VoicePickerComponentsKt.VoicePickerDialog$lambda$14$lambda$13(((Float) obj).floatValue());
            case 5:
                return VoiceoverFallbacks.edgeFailReason$lambda$0((Throwable) obj);
            case 6:
                return VoiceoverFallbacks.edgeFailReason$lambda$1((Throwable) obj);
            case 7:
                return VoiceoverRepository.voxServerHeartbeat$lambda$81((VoxServerLive) obj);
            case 8:
                return VoiceoverRepository.trimEventSink$lambda$1((Mp3SilenceTrimmer.TrimEvent) obj);
            case 9:
                return VoxCpmClient.synthesize$lambda$0((VoxCpmClient.Phase) obj);
            case 10:
                return VoxCpmClient.synthesize$lambda$1(((Float) obj).floatValue());
            case 11:
                return VoxCpmClient.synthesize$lambda$2((VoxCpmClient.VoxTiming) obj);
            default:
                return VoxcpmPerLine.refSha1$lambda$0(((Byte) obj).byteValue());
        }
    }
}
