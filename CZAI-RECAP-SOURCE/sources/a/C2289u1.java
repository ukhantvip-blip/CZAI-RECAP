package a;

import a.C2289u1;
import a.LM;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.versionedparcelable.ParcelImpl;

/* JADX INFO: renamed from: a.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2289u1 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2589a;

    public /* synthetic */ C2289u1(int i) {
        this.f2589a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        InterfaceC1349hw interfaceC1349hw = null;
        switch (this.f2589a) {
            case 0:
                AbstractC0155Dy.u(parcel, "parcel");
                return new C2367v1(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
            case 1:
                return new C2583xl(parcel.readInt());
            case 2:
                AbstractC0155Dy.u(parcel, "inParcel");
                return new C1505jy(parcel);
            case 3:
                C2077rE c2077rE = new C2077rE();
                c2077rE.f2435a = parcel.readInt();
                c2077rE.b = parcel.readInt();
                c2077rE.c = parcel.readInt() == 1;
                return c2077rE;
            case 4:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new C2289u1(4);

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final int f2923a;
                    public final MediaDescriptionCompat b;

                    {
                        this.f2923a = parcel.readInt();
                        this.b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaItem{mFlags=" + this.f2923a + ", mDescription=" + this.b + '}';
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i) {
                        parcel2.writeInt(this.f2923a);
                        this.b.writeToParcel(parcel2, i);
                    }
                };
            case 5:
                Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                if (objCreateFromParcel == null) {
                    return null;
                }
                MediaDescription mediaDescription = (MediaDescription) objCreateFromParcel;
                String strG = AbstractC2547xG.g(mediaDescription);
                CharSequence charSequenceI = AbstractC2547xG.i(mediaDescription);
                CharSequence charSequenceH = AbstractC2547xG.h(mediaDescription);
                CharSequence charSequenceC = AbstractC2547xG.c(mediaDescription);
                Bitmap bitmapE = AbstractC2547xG.e(mediaDescription);
                Uri uriF = AbstractC2547xG.f(mediaDescription);
                Bundle bundleD = AbstractC2547xG.d(mediaDescription);
                if (bundleD != null) {
                    bundleD = BG.M0(bundleD);
                }
                Uri uri = bundleD != null ? (Uri) bundleD.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
                if (uri == null) {
                    bundle = bundleD;
                } else if (bundleD.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && bundleD.size() == 2) {
                    bundle = null;
                } else {
                    bundleD.remove("android.support.v4.media.description.MEDIA_URI");
                    bundleD.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                    bundle = bundleD;
                }
                MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(strG, charSequenceI, charSequenceH, charSequenceC, bitmapE, uriF, bundle, uri != null ? uri : AbstractC2625yG.a(mediaDescription));
                mediaDescriptionCompat.j = mediaDescription;
                return mediaDescriptionCompat;
            case 6:
                return new MediaMetadataCompat(parcel);
            case 7:
                return new Parcelable(parcel) { // from class: android.support.v4.media.session.MediaSessionCompat$QueueItem
                    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new C2289u1(7);

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final MediaDescriptionCompat f2927a;
                    public final long b;

                    {
                        this.f2927a = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                        this.b = parcel.readLong();
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
                        sb.append(this.f2927a);
                        sb.append(", Id=");
                        return LM.j(this.b, " }", sb);
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i) {
                        this.f2927a.writeToParcel(parcel2, i);
                        parcel2.writeLong(this.b);
                    }
                };
            case 8:
                return new MediaSessionCompat$Token(parcel.readParcelable(null));
            case 9:
                AbstractC0155Dy.u(parcel, "inParcel");
                return new QJ(parcel);
            case 10:
                return new ParcelImpl(parcel);
            case 11:
                return new C1000dP(parcel.readFloat());
            case 12:
                return new C1077eP(parcel.readInt());
            case 13:
                return new C1155fP(parcel.readLong());
            case 14:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.f2930a = parcel.readInt();
                parcelableVolumeInfo.c = parcel.readInt();
                parcelableVolumeInfo.d = parcel.readInt();
                parcelableVolumeInfo.e = parcel.readInt();
                parcelableVolumeInfo.b = parcel.readInt();
                return parcelableVolumeInfo;
            case 15:
                return new PlaybackStateCompat(parcel);
            case 16:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 17:
                CW cw = new CW();
                IBinder strongBinder = parcel.readStrongBinder();
                int i = BW.f;
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(InterfaceC1349hw.d);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC1349hw)) {
                        C1271gw c1271gw = new C1271gw();
                        c1271gw.e = strongBinder;
                        interfaceC1349hw = c1271gw;
                    } else {
                        interfaceC1349hw = (InterfaceC1349hw) iInterfaceQueryLocalInterface;
                    }
                }
                cw.f248a = interfaceC1349hw;
                return cw;
            case 18:
                C1829o40 c1829o40 = new C1829o40();
                c1829o40.f2264a = parcel.readInt();
                c1829o40.b = parcel.readInt();
                c1829o40.d = parcel.readInt() == 1;
                int i2 = parcel.readInt();
                if (i2 > 0) {
                    int[] iArr = new int[i2];
                    c1829o40.c = iArr;
                    parcel.readIntArray(iArr);
                }
                return c1829o40;
            default:
                C1907p40 c1907p40 = new C1907p40();
                c1907p40.f2319a = parcel.readInt();
                c1907p40.b = parcel.readInt();
                int i3 = parcel.readInt();
                c1907p40.c = i3;
                if (i3 > 0) {
                    int[] iArr2 = new int[i3];
                    c1907p40.d = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i4 = parcel.readInt();
                c1907p40.e = i4;
                if (i4 > 0) {
                    int[] iArr3 = new int[i4];
                    c1907p40.f = iArr3;
                    parcel.readIntArray(iArr3);
                }
                c1907p40.h = parcel.readInt() == 1;
                c1907p40.j = parcel.readInt() == 1;
                c1907p40.k = parcel.readInt() == 1;
                c1907p40.g = parcel.readArrayList(C1829o40.class.getClassLoader());
                return c1907p40;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f2589a) {
            case 0:
                return new C2367v1[i];
            case 1:
                return new C2583xl[i];
            case 2:
                return new C1505jy[i];
            case 3:
                return new C2077rE[i];
            case 4:
                return new MediaBrowserCompat$MediaItem[i];
            case 5:
                return new MediaDescriptionCompat[i];
            case 6:
                return new MediaMetadataCompat[i];
            case 7:
                return new MediaSessionCompat$QueueItem[i];
            case 8:
                return new MediaSessionCompat$Token[i];
            case 9:
                return new QJ[i];
            case 10:
                return new ParcelImpl[i];
            case 11:
                return new C1000dP[i];
            case 12:
                return new C1077eP[i];
            case 13:
                return new C1155fP[i];
            case 14:
                return new ParcelableVolumeInfo[i];
            case 15:
                return new PlaybackStateCompat[i];
            case 16:
                return new RatingCompat[i];
            case 17:
                return new CW[i];
            case 18:
                return new C1829o40[i];
            default:
                return new C1907p40[i];
        }
    }
}
