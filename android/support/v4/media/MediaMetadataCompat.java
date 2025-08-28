package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.support.v4.media.session.E;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.f;
import java.util.Set;

@SuppressLint({"BanParcelableUsage"})
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator CREATOR = null;
    public static final String METADATA_KEY_ADVERTISEMENT = "android.media.metadata.ADVERTISEMENT";
    public static final String METADATA_KEY_ALBUM = "android.media.metadata.ALBUM";
    public static final String METADATA_KEY_ALBUM_ART = "android.media.metadata.ALBUM_ART";
    public static final String METADATA_KEY_ALBUM_ARTIST = "android.media.metadata.ALBUM_ARTIST";
    public static final String METADATA_KEY_ALBUM_ART_URI = "android.media.metadata.ALBUM_ART_URI";
    public static final String METADATA_KEY_ART = "android.media.metadata.ART";
    public static final String METADATA_KEY_ARTIST = "android.media.metadata.ARTIST";
    public static final String METADATA_KEY_ART_URI = "android.media.metadata.ART_URI";
    public static final String METADATA_KEY_AUTHOR = "android.media.metadata.AUTHOR";
    public static final String METADATA_KEY_BT_FOLDER_TYPE = "android.media.metadata.BT_FOLDER_TYPE";
    public static final String METADATA_KEY_COMPILATION = "android.media.metadata.COMPILATION";
    public static final String METADATA_KEY_COMPOSER = "android.media.metadata.COMPOSER";
    public static final String METADATA_KEY_DATE = "android.media.metadata.DATE";
    public static final String METADATA_KEY_DISC_NUMBER = "android.media.metadata.DISC_NUMBER";
    public static final String METADATA_KEY_DISPLAY_DESCRIPTION = "android.media.metadata.DISPLAY_DESCRIPTION";
    public static final String METADATA_KEY_DISPLAY_ICON = "android.media.metadata.DISPLAY_ICON";
    public static final String METADATA_KEY_DISPLAY_ICON_URI = "android.media.metadata.DISPLAY_ICON_URI";
    public static final String METADATA_KEY_DISPLAY_SUBTITLE = "android.media.metadata.DISPLAY_SUBTITLE";
    public static final String METADATA_KEY_DISPLAY_TITLE = "android.media.metadata.DISPLAY_TITLE";
    public static final String METADATA_KEY_DOWNLOAD_STATUS = "android.media.metadata.DOWNLOAD_STATUS";
    public static final String METADATA_KEY_DURATION = "android.media.metadata.DURATION";
    public static final String METADATA_KEY_GENRE = "android.media.metadata.GENRE";
    public static final String METADATA_KEY_MEDIA_ID = "android.media.metadata.MEDIA_ID";
    public static final String METADATA_KEY_MEDIA_URI = "android.media.metadata.MEDIA_URI";
    public static final String METADATA_KEY_NUM_TRACKS = "android.media.metadata.NUM_TRACKS";
    public static final String METADATA_KEY_RATING = "android.media.metadata.RATING";
    public static final String METADATA_KEY_TITLE = "android.media.metadata.TITLE";
    public static final String METADATA_KEY_TRACK_NUMBER = "android.media.metadata.TRACK_NUMBER";
    public static final String METADATA_KEY_USER_RATING = "android.media.metadata.USER_RATING";
    public static final String METADATA_KEY_WRITER = "android.media.metadata.WRITER";
    public static final String METADATA_KEY_YEAR = "android.media.metadata.YEAR";
    public final Bundle b;
    public MediaMetadata c;
    public MediaDescriptionCompat d;
    public static final String[] e;
    public static final String[] f;
    public static final String[] g;

    static {
        f f0 = new f();
        f0.put("android.media.metadata.TITLE", 1);
        f0.put("android.media.metadata.ARTIST", 1);
        f0.put("android.media.metadata.DURATION", 0);
        f0.put("android.media.metadata.ALBUM", 1);
        f0.put("android.media.metadata.AUTHOR", 1);
        f0.put("android.media.metadata.WRITER", 1);
        f0.put("android.media.metadata.COMPOSER", 1);
        f0.put("android.media.metadata.COMPILATION", 1);
        f0.put("android.media.metadata.DATE", 1);
        f0.put("android.media.metadata.YEAR", 0);
        f0.put("android.media.metadata.GENRE", 1);
        f0.put("android.media.metadata.TRACK_NUMBER", 0);
        f0.put("android.media.metadata.NUM_TRACKS", 0);
        f0.put("android.media.metadata.DISC_NUMBER", 0);
        f0.put("android.media.metadata.ALBUM_ARTIST", 1);
        f0.put("android.media.metadata.ART", 2);
        f0.put("android.media.metadata.ART_URI", 1);
        f0.put("android.media.metadata.ALBUM_ART", 2);
        f0.put("android.media.metadata.ALBUM_ART_URI", 1);
        f0.put("android.media.metadata.USER_RATING", 3);
        f0.put("android.media.metadata.RATING", 3);
        f0.put("android.media.metadata.DISPLAY_TITLE", 1);
        f0.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        f0.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        f0.put("android.media.metadata.DISPLAY_ICON", 2);
        f0.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        f0.put("android.media.metadata.MEDIA_ID", 1);
        f0.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        f0.put("android.media.metadata.MEDIA_URI", 1);
        f0.put("android.media.metadata.ADVERTISEMENT", 0);
        f0.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        MediaMetadataCompat.e = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
        MediaMetadataCompat.f = new String[]{"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ART", "android.media.metadata.ALBUM_ART"};
        MediaMetadataCompat.g = new String[]{"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART_URI"};
        MediaMetadataCompat.CREATOR = new D();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public MediaMetadataCompat(Parcel parcel0) {
        super();
        this.b = parcel0.readBundle(E.class.getClassLoader());
    }

    public boolean containsKey(String s) {
        return this.b.containsKey(s);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static MediaMetadataCompat fromMediaMetadata(Object object0) {
        if(object0 != null) {
            Parcel parcel0 = Parcel.obtain();
            ((MediaMetadata)object0).writeToParcel(parcel0, 0);
            parcel0.setDataPosition(0);
            MediaMetadataCompat mediaMetadataCompat0 = (MediaMetadataCompat)MediaMetadataCompat.CREATOR.createFromParcel(parcel0);
            parcel0.recycle();
            mediaMetadataCompat0.c = (MediaMetadata)object0;
            return mediaMetadataCompat0;
        }
        return null;
    }

    public Bitmap getBitmap(String s) {
        try {
            return (Bitmap)this.b.getParcelable(s);
        }
        catch(Exception exception0) {
            Log.w("MediaMetadata", "Failed to retrieve a key as Bitmap.", exception0);
            return null;
        }
    }

    public Bundle getBundle() {
        return new Bundle(this.b);
    }

    public MediaDescriptionCompat getDescription() {
        Uri uri1;
        Uri uri0;
        Bitmap bitmap0;
        MediaDescriptionCompat mediaDescriptionCompat0 = this.d;
        if(mediaDescriptionCompat0 != null) {
            return mediaDescriptionCompat0;
        }
        String s = this.getString("android.media.metadata.MEDIA_ID");
        CharSequence[] arr_charSequence = new CharSequence[3];
        CharSequence charSequence0 = this.getText("android.media.metadata.DISPLAY_TITLE");
        if(TextUtils.isEmpty(charSequence0)) {
            int v1 = 0;
            for(int v = 0; v1 < 3; ++v) {
                String[] arr_s = MediaMetadataCompat.e;
                if(v >= arr_s.length) {
                    break;
                }
                CharSequence charSequence1 = this.getText(arr_s[v]);
                if(!TextUtils.isEmpty(charSequence1)) {
                    arr_charSequence[v1] = charSequence1;
                    ++v1;
                }
            }
        }
        else {
            arr_charSequence[0] = charSequence0;
            arr_charSequence[1] = this.getText("android.media.metadata.DISPLAY_SUBTITLE");
            arr_charSequence[2] = this.getText("android.media.metadata.DISPLAY_DESCRIPTION");
        }
        for(int v2 = 0; true; ++v2) {
            bitmap0 = null;
            String[] arr_s1 = MediaMetadataCompat.f;
            uri0 = null;
            if(v2 >= arr_s1.length) {
                break;
            }
            Bitmap bitmap1 = this.getBitmap(arr_s1[v2]);
            if(bitmap1 != null) {
                bitmap0 = bitmap1;
                break;
            }
        }
        for(int v3 = 0; true; ++v3) {
            uri1 = null;
            String[] arr_s2 = MediaMetadataCompat.g;
            if(v3 >= arr_s2.length) {
                break;
            }
            String s1 = this.getString(arr_s2[v3]);
            if(!TextUtils.isEmpty(s1)) {
                uri1 = Uri.parse(s1);
                break;
            }
        }
        String s2 = this.getString("android.media.metadata.MEDIA_URI");
        if(!TextUtils.isEmpty(s2)) {
            uri0 = Uri.parse(s2);
        }
        C c0 = new C();
        c0.setMediaId(s);
        c0.setTitle(arr_charSequence[0]);
        c0.setSubtitle(arr_charSequence[1]);
        c0.setDescription(arr_charSequence[2]);
        c0.setIconBitmap(bitmap0);
        c0.setIconUri(uri1);
        c0.setMediaUri(uri0);
        Bundle bundle0 = new Bundle();
        Bundle bundle1 = this.b;
        if(bundle1.containsKey("android.media.metadata.BT_FOLDER_TYPE")) {
            bundle0.putLong("android.media.extra.BT_FOLDER_TYPE", this.getLong("android.media.metadata.BT_FOLDER_TYPE"));
        }
        if(bundle1.containsKey("android.media.metadata.DOWNLOAD_STATUS")) {
            bundle0.putLong("android.media.extra.DOWNLOAD_STATUS", this.getLong("android.media.metadata.DOWNLOAD_STATUS"));
        }
        if(!bundle0.isEmpty()) {
            c0.setExtras(bundle0);
        }
        MediaDescriptionCompat mediaDescriptionCompat1 = c0.build();
        this.d = mediaDescriptionCompat1;
        return mediaDescriptionCompat1;
    }

    public long getLong(String s) {
        return this.b.getLong(s, 0L);
    }

    public Object getMediaMetadata() {
        if(this.c == null) {
            Parcel parcel0 = Parcel.obtain();
            this.writeToParcel(parcel0, 0);
            parcel0.setDataPosition(0);
            this.c = (MediaMetadata)MediaMetadata.CREATOR.createFromParcel(parcel0);
            parcel0.recycle();
        }
        return this.c;
    }

    public RatingCompat getRating(String s) {
        try {
            return RatingCompat.fromRating(this.b.getParcelable(s));
        }
        catch(Exception exception0) {
            Log.w("MediaMetadata", "Failed to retrieve a key as Rating.", exception0);
            return null;
        }
    }

    public String getString(String s) {
        CharSequence charSequence0 = this.b.getCharSequence(s);
        return charSequence0 == null ? null : charSequence0.toString();
    }

    public CharSequence getText(String s) {
        return this.b.getCharSequence(s);
    }

    public Set keySet() {
        return this.b.keySet();
    }

    public int size() {
        return this.b.size();
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeBundle(this.b);
    }
}

