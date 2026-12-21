package com.recapai.app.data.local;

import a.C2258tb0;
import a.InterfaceC0278Ir;
import a.InterfaceC1567ki;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface PipelineDao {
    Object delete(String str, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);

    Object getAll(InterfaceC1567ki<? super List<PipelineStateEntity>> interfaceC1567ki);

    Object getByProject(String str, InterfaceC1567ki<? super PipelineStateEntity> interfaceC1567ki);

    InterfaceC0278Ir observeAll();

    InterfaceC0278Ir observeByProject(String str);

    Object upsert(PipelineStateEntity pipelineStateEntity, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);
}
