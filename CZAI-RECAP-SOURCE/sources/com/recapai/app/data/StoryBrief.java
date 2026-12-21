package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.AbstractC1753n50;
import a.AbstractC2146s70;
import a.C1186fp;
import a.LM;
import java.util.List;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: loaded from: classes.dex */
public final class StoryBrief {
    public static final int $stable = 8;
    private final List<BriefCharacter> characters;
    private final List<BriefGlossaryEntry> glossary;
    private final String summary;
    private final String tone;

    public StoryBrief() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoryBrief copy$default(StoryBrief storyBrief, List list, List list2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = storyBrief.characters;
        }
        if ((i & 2) != 0) {
            list2 = storyBrief.glossary;
        }
        if ((i & 4) != 0) {
            str = storyBrief.tone;
        }
        if ((i & 8) != 0) {
            str2 = storyBrief.summary;
        }
        return storyBrief.copy(list, list2, str, str2);
    }

    public final List<BriefCharacter> component1() {
        return this.characters;
    }

    public final List<BriefGlossaryEntry> component2() {
        return this.glossary;
    }

    public final String component3() {
        return this.tone;
    }

    public final String component4() {
        return this.summary;
    }

    public final StoryBrief copy(List<BriefCharacter> list, List<BriefGlossaryEntry> list2, String str, String str2) {
        AbstractC0155Dy.u(list, "characters");
        AbstractC0155Dy.u(list2, "glossary");
        AbstractC0155Dy.u(str, "tone");
        AbstractC0155Dy.u(str2, ErrorBundle.SUMMARY_ENTRY);
        return new StoryBrief(list, list2, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoryBrief)) {
            return false;
        }
        StoryBrief storyBrief = (StoryBrief) obj;
        return AbstractC0155Dy.n(this.characters, storyBrief.characters) && AbstractC0155Dy.n(this.glossary, storyBrief.glossary) && AbstractC0155Dy.n(this.tone, storyBrief.tone) && AbstractC0155Dy.n(this.summary, storyBrief.summary);
    }

    public final List<BriefCharacter> getCharacters() {
        return this.characters;
    }

    public final List<BriefGlossaryEntry> getGlossary() {
        return this.glossary;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final String getTone() {
        return this.tone;
    }

    public int hashCode() {
        return this.summary.hashCode() + AbstractC2146s70.d(LM.c(this.glossary, this.characters.hashCode() * 31, 31), 31, this.tone);
    }

    public final boolean isEmpty() {
        return this.characters.isEmpty() && this.glossary.isEmpty() && AbstractC1753n50.R0(this.tone) && AbstractC1753n50.R0(this.summary);
    }

    public String toString() {
        return "StoryBrief(characters=" + this.characters + ", glossary=" + this.glossary + ", tone=" + this.tone + ", summary=" + this.summary + ")";
    }

    public StoryBrief(List<BriefCharacter> list, List<BriefGlossaryEntry> list2, String str, String str2) {
        AbstractC0155Dy.u(list, "characters");
        AbstractC0155Dy.u(list2, "glossary");
        AbstractC0155Dy.u(str, "tone");
        AbstractC0155Dy.u(str2, ErrorBundle.SUMMARY_ENTRY);
        this.characters = list;
        this.glossary = list2;
        this.tone = str;
        this.summary = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StoryBrief(List list, List list2, String str, String str2, int i, AbstractC0949cl abstractC0949cl) {
        int i2 = i & 1;
        C1186fp c1186fp = C1186fp.f1835a;
        this(i2 != 0 ? c1186fp : list, (i & 2) != 0 ? c1186fp : list2, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? "" : str2);
    }
}
