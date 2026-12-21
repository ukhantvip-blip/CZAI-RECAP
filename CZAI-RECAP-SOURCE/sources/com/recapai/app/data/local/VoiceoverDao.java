package com.recapai.app.data.local;

import a.C2258tb0;
import a.InterfaceC0278Ir;
import a.InterfaceC1567ki;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface VoiceoverDao {
    Object deleteJob(String str, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);

    Object deleteSegments(String str, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);

    Object getJob(String str, InterfaceC1567ki<? super VoiceoverJobEntity> interfaceC1567ki);

    Object getProcessingProjects(InterfaceC1567ki<? super List<String>> interfaceC1567ki);

    Object getSegments(String str, InterfaceC1567ki<? super List<VoiceSegmentEntity>> interfaceC1567ki);

    InterfaceC0278Ir observeJob(String str);

    InterfaceC0278Ir observeSegmentCount(String str);

    InterfaceC0278Ir observeSegments(String str);

    Object upsertJob(VoiceoverJobEntity voiceoverJobEntity, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);

    Object upsertSegment(VoiceSegmentEntity voiceSegmentEntity, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);

    Object upsertSegments(List<VoiceSegmentEntity> list, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);
}
