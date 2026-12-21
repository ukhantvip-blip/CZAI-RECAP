package com.recapai.app.data.local;

import a.C2258tb0;
import a.InterfaceC0278Ir;
import a.InterfaceC1567ki;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface TranscriptDao {
    Object deleteForProject(String str, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);

    InterfaceC0278Ir observeForProject(String str);

    Object upsertAll(List<TranscriptSegmentEntity> list, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);
}
