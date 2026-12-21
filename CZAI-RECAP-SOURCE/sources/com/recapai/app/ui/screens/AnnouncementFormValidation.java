package com.recapai.app.ui.screens;

/* JADX INFO: loaded from: classes2.dex */
public final class AnnouncementFormValidation {
    public static final int $stable = 0;
    private final boolean canSave;
    private final boolean linkError;

    public AnnouncementFormValidation(boolean z, boolean z2) {
        this.canSave = z;
        this.linkError = z2;
    }

    public static /* synthetic */ AnnouncementFormValidation copy$default(AnnouncementFormValidation announcementFormValidation, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = announcementFormValidation.canSave;
        }
        if ((i & 2) != 0) {
            z2 = announcementFormValidation.linkError;
        }
        return announcementFormValidation.copy(z, z2);
    }

    public final boolean component1() {
        return this.canSave;
    }

    public final boolean component2() {
        return this.linkError;
    }

    public final AnnouncementFormValidation copy(boolean z, boolean z2) {
        return new AnnouncementFormValidation(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnnouncementFormValidation)) {
            return false;
        }
        AnnouncementFormValidation announcementFormValidation = (AnnouncementFormValidation) obj;
        return this.canSave == announcementFormValidation.canSave && this.linkError == announcementFormValidation.linkError;
    }

    public final boolean getCanSave() {
        return this.canSave;
    }

    public final boolean getLinkError() {
        return this.linkError;
    }

    public int hashCode() {
        return Boolean.hashCode(this.linkError) + (Boolean.hashCode(this.canSave) * 31);
    }

    public String toString() {
        return "AnnouncementFormValidation(canSave=" + this.canSave + ", linkError=" + this.linkError + ")";
    }
}
