package com.recapai.app.ui.screens;

import a.InterfaceC0278Ir;
import a.InterfaceC2686z40;
import com.recapai.app.data.PipelineState;
import com.recapai.app.data.local.PipelineStateEntity;

/* JADX INFO: loaded from: classes2.dex */
public interface AutoProgressPipelineSource {
    void continueAfterFix(String str);

    InterfaceC2686z40 getPipelineState();

    InterfaceC0278Ir observePipelineState(String str);

    InterfaceC0278Ir observeProject(String str);

    PipelineState stateFromRow(PipelineStateEntity pipelineStateEntity);

    void stopPipeline(String str);
}
