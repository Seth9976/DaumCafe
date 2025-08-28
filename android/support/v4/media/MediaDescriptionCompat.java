package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription.Builder;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.support.v4.media.session.E;

@SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements Parcelable {
    public static final long BT_FOLDER_TYPE_ALBUMS = 2L;
    public static final long BT_FOLDER_TYPE_ARTISTS = 3L;
    public static final long BT_FOLDER_TYPE_GENRES = 4L;
    public static final long BT_FOLDER_TYPE_MIXED = 0L;
    public static final long BT_FOLDER_TYPE_PLAYLISTS = 5L;
    public static final long BT_FOLDER_TYPE_TITLES = 1L;
    public static final long BT_FOLDER_TYPE_YEARS = 6L;
    public static final Parcelable.Creator CREATOR = null;
    public static final String DESCRIPTION_KEY_MEDIA_URI = "android.support.v4.media.description.MEDIA_URI";
    public static final String DESCRIPTION_KEY_NULL_BUNDLE_FLAG = "android.support.v4.media.description.NULL_BUNDLE_FLAG";
    public static final String EXTRA_BT_FOLDER_TYPE = "android.media.extra.BT_FOLDER_TYPE";
    public static final String EXTRA_DOWNLOAD_STATUS = "android.media.extra.DOWNLOAD_STATUS";
    public static final long STATUS_DOWNLOADED = 2L;
    public static final long STATUS_DOWNLOADING = 1L;
    public static final long STATUS_NOT_DOWNLOADED;
    public final String b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final Bitmap f;
    public final Uri g;
    public final Bundle h;
    public final Uri i;
    public MediaDescription j;

    static {
        MediaDescriptionCompat.CREATOR = new B();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public MediaDescriptionCompat(String s, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, Bitmap bitmap0, Uri uri0, Bundle bundle0, Uri uri1) {
        super();
        this.b = s;
        this.c = charSequence0;
        this.d = charSequence1;
        this.e = charSequence2;
        this.f = bitmap0;
        this.g = uri0;
        this.h = bundle0;
        this.i = uri1;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static MediaDescriptionCompat fromMediaDescription(Object object0) {
        MediaDescriptionCompat mediaDescriptionCompat0 = null;
        if(object0 != null) {
            C c0 = new C();
            c0.setMediaId(((MediaDescription)object0).getMediaId());
            c0.setTitle(((MediaDescription)object0).getTitle());
            c0.setSubtitle(((MediaDescription)object0).getSubtitle());
            c0.setDescription(((MediaDescription)object0).getDescription());
            c0.setIconBitmap(((MediaDescription)object0).getIconBitmap());
            c0.setIconUri(((MediaDescription)object0).getIconUri());
            Bundle bundle0 = ((MediaDescription)object0).getExtras();
            if(bundle0 != null) {
                bundle0 = E.unparcelWithClassLoader(bundle0);
            }
            Uri uri0 = bundle0 == null ? null : ((Uri)bundle0.getParcelable("android.support.v4.media.description.MEDIA_URI"));
            if(uri0 == null) {
                mediaDescriptionCompat0 = bundle0;
            }
            else if(!bundle0.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundle0.size() != 2) {
                bundle0.remove("android.support.v4.media.description.MEDIA_URI");
                bundle0.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                mediaDescriptionCompat0 = bundle0;
            }
            c0.setExtras(((Bundle)mediaDescriptionCompat0));
            if(uri0 == null) {
                c0.setMediaUri(((MediaDescription)object0).getMediaUri());
            }
            else {
                c0.setMediaUri(uri0);
            }
            mediaDescriptionCompat0 = c0.build();
            mediaDescriptionCompat0.j = (MediaDescription)object0;
        }
        return mediaDescriptionCompat0;
    }

    public CharSequence getDescription() {
        return this.e;
    }

    public Bundle getExtras() {
        return this.h;
    }

    public Bitmap getIconBitmap() {
        return this.f;
    }

    public Uri getIconUri() {
        return this.g;
    }

    public Object getMediaDescription() {
        MediaDescription mediaDescription0 = this.j;
        if(mediaDescription0 == null) {
            MediaDescription.Builder mediaDescription$Builder0 = new MediaDescription.Builder();
            mediaDescription$Builder0.setMediaId(this.b);
            mediaDescription$Builder0.setTitle(this.c);
            mediaDescription$Builder0.setSubtitle(this.d);
            mediaDescription$Builder0.setDescription(this.e);
            mediaDescription$Builder0.setIconBitmap(this.f);
            mediaDescription$Builder0.setIconUri(this.g);
            mediaDescription$Builder0.setExtras(this.h);
            mediaDescription$Builder0.setMediaUri(this.i);
            mediaDescription0 = mediaDescription$Builder0.build();
            this.j = mediaDescription0;
        }
        return mediaDescription0;
    }

    public String getMediaId() {
        return this.b;
    }

    public Uri getMediaUri() {
        return this.i;
    }

    public CharSequence getSubtitle() {
        return this.d;
    }

    public CharSequence getTitle() {
        return this.c;
    }

    @Override
    public String toString() {
        return this.c + ", " + this.d + ", " + this.e;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        ((MediaDescription)this.getMediaDescription()).writeToParcel(parcel0, v);
    }
}

