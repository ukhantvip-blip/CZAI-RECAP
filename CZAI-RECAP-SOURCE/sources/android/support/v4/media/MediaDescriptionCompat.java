package android.support.v4.media;

import a.AbstractC2547xG;
import a.AbstractC2625yG;
import a.C2289u1;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new C2289u1(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2924a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final Bitmap e;
    public final Uri f;
    public final Bundle g;
    public final Uri h;
    public MediaDescription j;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f2924a = str;
        this.b = charSequence;
        this.c = charSequence2;
        this.d = charSequence3;
        this.e = bitmap;
        this.f = uri;
        this.g = bundle;
        this.h = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.b) + ", " + ((Object) this.c) + ", " + ((Object) this.d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        MediaDescription mediaDescriptionA = this.j;
        if (mediaDescriptionA == null) {
            MediaDescription.Builder builderB = AbstractC2547xG.b();
            AbstractC2547xG.n(builderB, this.f2924a);
            AbstractC2547xG.p(builderB, this.b);
            AbstractC2547xG.o(builderB, this.c);
            AbstractC2547xG.j(builderB, this.d);
            AbstractC2547xG.l(builderB, this.e);
            AbstractC2547xG.m(builderB, this.f);
            AbstractC2547xG.k(builderB, this.g);
            AbstractC2625yG.b(builderB, this.h);
            mediaDescriptionA = AbstractC2547xG.a(builderB);
            this.j = mediaDescriptionA;
        }
        mediaDescriptionA.writeToParcel(parcel, i);
    }
}
