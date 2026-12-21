package com.recapai.app.nara.download;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class DownloadStoppedException extends CancellationException {
    public static final int $stable = 0;

    public DownloadStoppedException() {
        super("download stopped");
    }
}
