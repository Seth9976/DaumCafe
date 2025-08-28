package android.support.v4.media.session;

import B.e;
import android.annotation.SuppressLint;
import android.media.session.PlaybackState.Builder;
import android.media.session.PlaybackState.CustomAction.Builder;
import android.media.session.PlaybackState.CustomAction;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator CREATOR;
        public final String b;
        public final CharSequence c;
        public final int d;
        public final Bundle e;
        public PlaybackState.CustomAction f;

        static {
            CustomAction.CREATOR = new I();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        public CustomAction(Parcel parcel0) {
            super();
            this.b = parcel0.readString();
            this.c = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel0);
            this.d = parcel0.readInt();
            this.e = parcel0.readBundle(E.class.getClassLoader());
        }

        public CustomAction(String s, CharSequence charSequence0, int v, Bundle bundle0) {
            super();
            this.b = s;
            this.c = charSequence0;
            this.d = v;
            this.e = bundle0;
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public static CustomAction fromCustomAction(Object object0) {
            if(object0 != null) {
                Bundle bundle0 = ((PlaybackState.CustomAction)object0).getExtras();
                E.ensureClassLoader(bundle0);
                CustomAction playbackStateCompat$CustomAction0 = new CustomAction(((PlaybackState.CustomAction)object0).getAction(), ((PlaybackState.CustomAction)object0).getName(), ((PlaybackState.CustomAction)object0).getIcon(), bundle0);
                playbackStateCompat$CustomAction0.f = (PlaybackState.CustomAction)object0;
                return playbackStateCompat$CustomAction0;
            }
            return null;
        }

        public String getAction() {
            return this.b;
        }

        public Object getCustomAction() {
            Object object0 = this.f;
            if(object0 == null) {
                PlaybackState.CustomAction.Builder playbackState$CustomAction$Builder0 = new PlaybackState.CustomAction.Builder(this.b, this.c, this.d);
                playbackState$CustomAction$Builder0.setExtras(this.e);
                return playbackState$CustomAction$Builder0.build();
            }
            return object0;
        }

        public Bundle getExtras() {
            return this.e;
        }

        public int getIcon() {
            return this.d;
        }

        public CharSequence getName() {
            return this.c;
        }

        @Override
        public String toString() {
            return "Action:mName=\'" + this.c + ", mIcon=" + this.d + ", mExtras=" + this.e;
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            parcel0.writeString(this.b);
            TextUtils.writeToParcel(this.c, parcel0, v);
            parcel0.writeInt(this.d);
            parcel0.writeBundle(this.e);
        }
    }

    public static final long ACTION_FAST_FORWARD = 0x40L;
    public static final long ACTION_PAUSE = 2L;
    public static final long ACTION_PLAY = 4L;
    public static final long ACTION_PLAY_FROM_MEDIA_ID = 0x400L;
    public static final long ACTION_PLAY_FROM_SEARCH = 0x800L;
    public static final long ACTION_PLAY_FROM_URI = 0x2000L;
    public static final long ACTION_PLAY_PAUSE = 0x200L;
    public static final long ACTION_PREPARE = 0x4000L;
    public static final long ACTION_PREPARE_FROM_MEDIA_ID = 0x8000L;
    public static final long ACTION_PREPARE_FROM_SEARCH = 0x10000L;
    public static final long ACTION_PREPARE_FROM_URI = 0x20000L;
    public static final long ACTION_REWIND = 8L;
    public static final long ACTION_SEEK_TO = 0x100L;
    public static final long ACTION_SET_CAPTIONING_ENABLED = 0x100000L;
    public static final long ACTION_SET_RATING = 0x80L;
    public static final long ACTION_SET_REPEAT_MODE = 0x40000L;
    public static final long ACTION_SET_SHUFFLE_MODE = 0x200000L;
    @Deprecated
    public static final long ACTION_SET_SHUFFLE_MODE_ENABLED = 0x80000L;
    public static final long ACTION_SKIP_TO_NEXT = 0x20L;
    public static final long ACTION_SKIP_TO_PREVIOUS = 16L;
    public static final long ACTION_SKIP_TO_QUEUE_ITEM = 0x1000L;
    public static final long ACTION_STOP = 1L;
    public static final Parcelable.Creator CREATOR = null;
    public static final int ERROR_CODE_ACTION_ABORTED = 10;
    public static final int ERROR_CODE_APP_ERROR = 1;
    public static final int ERROR_CODE_AUTHENTICATION_EXPIRED = 3;
    public static final int ERROR_CODE_CONCURRENT_STREAM_LIMIT = 5;
    public static final int ERROR_CODE_CONTENT_ALREADY_PLAYING = 8;
    public static final int ERROR_CODE_END_OF_QUEUE = 11;
    public static final int ERROR_CODE_NOT_AVAILABLE_IN_REGION = 7;
    public static final int ERROR_CODE_NOT_SUPPORTED = 2;
    public static final int ERROR_CODE_PARENTAL_CONTROL_RESTRICTED = 6;
    public static final int ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED = 4;
    public static final int ERROR_CODE_SKIP_LIMIT_REACHED = 9;
    public static final int ERROR_CODE_UNKNOWN_ERROR = 0;
    public static final long PLAYBACK_POSITION_UNKNOWN = -1L;
    public static final int REPEAT_MODE_ALL = 2;
    public static final int REPEAT_MODE_GROUP = 3;
    public static final int REPEAT_MODE_INVALID = -1;
    public static final int REPEAT_MODE_NONE = 0;
    public static final int REPEAT_MODE_ONE = 1;
    public static final int SHUFFLE_MODE_ALL = 1;
    public static final int SHUFFLE_MODE_GROUP = 2;
    public static final int SHUFFLE_MODE_INVALID = -1;
    public static final int SHUFFLE_MODE_NONE = 0;
    public static final int STATE_BUFFERING = 6;
    public static final int STATE_CONNECTING = 8;
    public static final int STATE_ERROR = 7;
    public static final int STATE_FAST_FORWARDING = 4;
    public static final int STATE_NONE = 0;
    public static final int STATE_PAUSED = 2;
    public static final int STATE_PLAYING = 3;
    public static final int STATE_REWINDING = 5;
    public static final int STATE_SKIPPING_TO_NEXT = 10;
    public static final int STATE_SKIPPING_TO_PREVIOUS = 9;
    public static final int STATE_SKIPPING_TO_QUEUE_ITEM = 11;
    public static final int STATE_STOPPED = 1;
    public final int b;
    public final long c;
    public final long d;
    public final float e;
    public final long f;
    public final int g;
    public final CharSequence h;
    public final long i;
    public final ArrayList j;
    public final long k;
    public final Bundle l;
    public PlaybackState m;

    static {
        PlaybackStateCompat.CREATOR = new G();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public PlaybackStateCompat(int v, long v1, long v2, float f, long v3, int v4, CharSequence charSequence0, long v5, ArrayList arrayList0, long v6, Bundle bundle0) {
        super();
        this.b = v;
        this.c = v1;
        this.d = v2;
        this.e = f;
        this.f = v3;
        this.g = v4;
        this.h = charSequence0;
        this.i = v5;
        this.j = new ArrayList(arrayList0);
        this.k = v6;
        this.l = bundle0;
    }

    public PlaybackStateCompat(Parcel parcel0) {
        super();
        this.b = parcel0.readInt();
        this.c = parcel0.readLong();
        this.e = parcel0.readFloat();
        this.i = parcel0.readLong();
        this.d = parcel0.readLong();
        this.f = parcel0.readLong();
        this.h = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel0);
        this.j = parcel0.createTypedArrayList(CustomAction.CREATOR);
        this.k = parcel0.readLong();
        this.l = parcel0.readBundle(E.class.getClassLoader());
        this.g = parcel0.readInt();
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static PlaybackStateCompat fromPlaybackState(Object object0) {
        PlaybackStateCompat playbackStateCompat0 = null;
        if(object0 != null) {
            List list0 = ((PlaybackState)object0).getCustomActions();
            if(list0 != null) {
                playbackStateCompat0 = new ArrayList(list0.size());
                for(Object object1: list0) {
                    ((ArrayList)playbackStateCompat0).add(CustomAction.fromCustomAction(object1));
                }
            }
            Bundle bundle0 = ((PlaybackState)object0).getExtras();
            E.ensureClassLoader(bundle0);
            playbackStateCompat0 = new PlaybackStateCompat(((PlaybackState)object0).getState(), ((PlaybackState)object0).getPosition(), ((PlaybackState)object0).getBufferedPosition(), ((PlaybackState)object0).getPlaybackSpeed(), ((PlaybackState)object0).getActions(), 0, ((PlaybackState)object0).getErrorMessage(), ((PlaybackState)object0).getLastPositionUpdateTime(), ((ArrayList)playbackStateCompat0), ((PlaybackState)object0).getActiveQueueItemId(), bundle0);
            playbackStateCompat0.m = (PlaybackState)object0;
        }
        return playbackStateCompat0;
    }

    public long getActions() {
        return this.f;
    }

    public long getActiveQueueItemId() {
        return this.k;
    }

    public long getBufferedPosition() {
        return this.d;
    }

    public long getCurrentPosition(Long long0) {
        if(long0 != null) {
            return Math.max(0L, this.c + ((long)(this.e * ((float)(((long)long0))))));
        }
        long v = SystemClock.elapsedRealtime() - this.i;
        return Math.max(0L, this.c + ((long)(this.e * ((float)v))));
    }

    public List getCustomActions() {
        return this.j;
    }

    public int getErrorCode() {
        return this.g;
    }

    public CharSequence getErrorMessage() {
        return this.h;
    }

    public Bundle getExtras() {
        return this.l;
    }

    public long getLastPositionUpdateTime() {
        return this.i;
    }

    public float getPlaybackSpeed() {
        return this.e;
    }

    public Object getPlaybackState() {
        if(this.m == null) {
            PlaybackState.Builder playbackState$Builder0 = new PlaybackState.Builder();
            playbackState$Builder0.setState(this.b, this.c, this.e, this.i);
            playbackState$Builder0.setBufferedPosition(this.d);
            playbackState$Builder0.setActions(this.f);
            playbackState$Builder0.setErrorMessage(this.h);
            for(Object object0: this.j) {
                playbackState$Builder0.addCustomAction(((PlaybackState.CustomAction)((CustomAction)object0).getCustomAction()));
            }
            playbackState$Builder0.setActiveQueueItemId(this.k);
            playbackState$Builder0.setExtras(this.l);
            this.m = playbackState$Builder0.build();
        }
        return this.m;
    }

    public long getPosition() {
        return this.c;
    }

    public int getState() {
        return this.b;
    }

    public static int toKeyCode(long v) {
        if(v == 4L) {
            return 0x7E;
        }
        if(v == 2L) {
            return 0x7F;
        }
        if(v == 0x20L) {
            return 87;
        }
        if(v == 16L) {
            return 88;
        }
        if(v == 1L) {
            return 86;
        }
        if(v == 0x40L) {
            return 90;
        }
        if(v == 8L) {
            return 89;
        }
        return v == 0x200L ? 85 : 0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("PlaybackState {state=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", position=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", buffered position=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", speed=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", updated=");
        stringBuilder0.append(this.i);
        stringBuilder0.append(", actions=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", error code=");
        stringBuilder0.append(this.g);
        stringBuilder0.append(", error message=");
        stringBuilder0.append(this.h);
        stringBuilder0.append(", custom actions=");
        stringBuilder0.append(this.j);
        stringBuilder0.append(", active item id=");
        return e.n(this.k, "}", stringBuilder0);
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.b);
        parcel0.writeLong(this.c);
        parcel0.writeFloat(this.e);
        parcel0.writeLong(this.i);
        parcel0.writeLong(this.d);
        parcel0.writeLong(this.f);
        TextUtils.writeToParcel(this.h, parcel0, v);
        parcel0.writeTypedList(this.j);
        parcel0.writeLong(this.k);
        parcel0.writeBundle(this.l);
        parcel0.writeInt(this.g);
    }
}

