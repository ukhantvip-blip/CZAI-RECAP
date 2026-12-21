package com.recapai.app.data.license;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface JobEventQueueStore {
    List<QueuedJobEvent> load();

    void save(List<QueuedJobEvent> list);
}
