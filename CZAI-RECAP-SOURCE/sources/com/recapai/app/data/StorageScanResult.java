package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.AbstractC2146s70;
import a.LM;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class StorageScanResult {
    public static final int $stable = 8;
    private final boolean activeJob;
    private final List<StorageCategory> categories;
    private final List<ProjectUsage> perProject;
    private final long scannedAtMs;
    private final long totalBytes;

    public StorageScanResult(long j, List<StorageCategory> list, List<ProjectUsage> list2, boolean z, long j2) {
        AbstractC0155Dy.u(list, "categories");
        AbstractC0155Dy.u(list2, "perProject");
        this.totalBytes = j;
        this.categories = list;
        this.perProject = list2;
        this.activeJob = z;
        this.scannedAtMs = j2;
    }

    public final long component1() {
        return this.totalBytes;
    }

    public final List<StorageCategory> component2() {
        return this.categories;
    }

    public final List<ProjectUsage> component3() {
        return this.perProject;
    }

    public final boolean component4() {
        return this.activeJob;
    }

    public final long component5() {
        return this.scannedAtMs;
    }

    public final StorageScanResult copy(long j, List<StorageCategory> list, List<ProjectUsage> list2, boolean z, long j2) {
        AbstractC0155Dy.u(list, "categories");
        AbstractC0155Dy.u(list2, "perProject");
        return new StorageScanResult(j, list, list2, z, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StorageScanResult)) {
            return false;
        }
        StorageScanResult storageScanResult = (StorageScanResult) obj;
        return this.totalBytes == storageScanResult.totalBytes && AbstractC0155Dy.n(this.categories, storageScanResult.categories) && AbstractC0155Dy.n(this.perProject, storageScanResult.perProject) && this.activeJob == storageScanResult.activeJob && this.scannedAtMs == storageScanResult.scannedAtMs;
    }

    public final boolean getActiveJob() {
        return this.activeJob;
    }

    public final List<StorageCategory> getCategories() {
        return this.categories;
    }

    public final List<ProjectUsage> getPerProject() {
        return this.perProject;
    }

    public final long getScannedAtMs() {
        return this.scannedAtMs;
    }

    public final long getTotalBytes() {
        return this.totalBytes;
    }

    public int hashCode() {
        return Long.hashCode(this.scannedAtMs) + AbstractC2146s70.e(LM.c(this.perProject, LM.c(this.categories, Long.hashCode(this.totalBytes) * 31, 31), 31), 31, this.activeJob);
    }

    public String toString() {
        return "StorageScanResult(totalBytes=" + this.totalBytes + ", categories=" + this.categories + ", perProject=" + this.perProject + ", activeJob=" + this.activeJob + ", scannedAtMs=" + this.scannedAtMs + ")";
    }
}
