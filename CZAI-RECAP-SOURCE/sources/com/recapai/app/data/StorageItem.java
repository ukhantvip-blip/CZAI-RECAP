package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.AbstractC2146s70;
import a.LM;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class StorageItem {
    public static final int $stable = 8;
    private final String displayPath;
    private final File file;
    private final String id;
    private final String projectId;
    private final long sizeBytes;

    public StorageItem(String str, String str2, long j, String str3, File file) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, "displayPath");
        AbstractC0155Dy.u(file, "file");
        this.id = str;
        this.displayPath = str2;
        this.sizeBytes = j;
        this.projectId = str3;
        this.file = file;
    }

    public static /* synthetic */ StorageItem copy$default(StorageItem storageItem, String str, String str2, long j, String str3, File file, int i, Object obj) {
        if ((i & 1) != 0) {
            str = storageItem.id;
        }
        if ((i & 2) != 0) {
            str2 = storageItem.displayPath;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            j = storageItem.sizeBytes;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            str3 = storageItem.projectId;
        }
        String str5 = str3;
        if ((i & 16) != 0) {
            file = storageItem.file;
        }
        return storageItem.copy(str, str4, j2, str5, file);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.displayPath;
    }

    public final long component3() {
        return this.sizeBytes;
    }

    public final String component4() {
        return this.projectId;
    }

    public final File component5() {
        return this.file;
    }

    public final StorageItem copy(String str, String str2, long j, String str3, File file) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, "displayPath");
        AbstractC0155Dy.u(file, "file");
        return new StorageItem(str, str2, j, str3, file);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StorageItem)) {
            return false;
        }
        StorageItem storageItem = (StorageItem) obj;
        return AbstractC0155Dy.n(this.id, storageItem.id) && AbstractC0155Dy.n(this.displayPath, storageItem.displayPath) && this.sizeBytes == storageItem.sizeBytes && AbstractC0155Dy.n(this.projectId, storageItem.projectId) && AbstractC0155Dy.n(this.file, storageItem.file);
    }

    public final String getDisplayPath() {
        return this.displayPath;
    }

    public final File getFile() {
        return this.file;
    }

    public final String getId() {
        return this.id;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final long getSizeBytes() {
        return this.sizeBytes;
    }

    public int hashCode() {
        int iB = LM.b(AbstractC2146s70.d(this.id.hashCode() * 31, 31, this.displayPath), 31, this.sizeBytes);
        String str = this.projectId;
        return this.file.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.displayPath;
        long j = this.sizeBytes;
        String str3 = this.projectId;
        File file = this.file;
        StringBuilder sbN = AbstractC2146s70.n("StorageItem(id=", str, ", displayPath=", str2, ", sizeBytes=");
        sbN.append(j);
        sbN.append(", projectId=");
        sbN.append(str3);
        sbN.append(", file=");
        sbN.append(file);
        sbN.append(")");
        return sbN.toString();
    }
}
