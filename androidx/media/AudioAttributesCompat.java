package androidx.media;

import J1.h;
import android.media.AudioAttributes;
import android.util.SparseIntArray;

public class AudioAttributesCompat implements h {
    public static final int CONTENT_TYPE_MOVIE = 3;
    public static final int CONTENT_TYPE_MUSIC = 2;
    public static final int CONTENT_TYPE_SONIFICATION = 4;
    public static final int CONTENT_TYPE_SPEECH = 1;
    public static final int CONTENT_TYPE_UNKNOWN = 0;
    public static final int FLAG_AUDIBILITY_ENFORCED = 1;
    public static final int FLAG_HW_AV_SYNC = 16;
    public static final int USAGE_ALARM = 4;
    public static final int USAGE_ASSISTANCE_ACCESSIBILITY = 11;
    public static final int USAGE_ASSISTANCE_NAVIGATION_GUIDANCE = 12;
    public static final int USAGE_ASSISTANCE_SONIFICATION = 13;
    public static final int USAGE_ASSISTANT = 16;
    public static final int USAGE_GAME = 14;
    public static final int USAGE_MEDIA = 1;
    public static final int USAGE_NOTIFICATION = 5;
    public static final int USAGE_NOTIFICATION_COMMUNICATION_DELAYED = 9;
    public static final int USAGE_NOTIFICATION_COMMUNICATION_INSTANT = 8;
    public static final int USAGE_NOTIFICATION_COMMUNICATION_REQUEST = 7;
    public static final int USAGE_NOTIFICATION_EVENT = 10;
    public static final int USAGE_NOTIFICATION_RINGTONE = 6;
    public static final int USAGE_UNKNOWN = 0;
    public static final int USAGE_VOICE_COMMUNICATION = 2;
    public static final int USAGE_VOICE_COMMUNICATION_SIGNALLING = 3;
    public static boolean a;
    public AudioAttributesImpl mImpl;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        sparseIntArray0.put(5, 1);
        sparseIntArray0.put(6, 2);
        sparseIntArray0.put(7, 2);
        sparseIntArray0.put(8, 1);
        sparseIntArray0.put(9, 1);
        sparseIntArray0.put(10, 1);
    }

    public AudioAttributesCompat() {
        super();
    }

    public AudioAttributesCompat(AudioAttributesImpl audioAttributesImpl0) {
        super();
        this.mImpl = audioAttributesImpl0;
    }

    public static int a(int v, int v1, boolean z) {
        if((v & 1) == 1) {
            return z ? 1 : 7;
        }
        if((v & 4) == 4) {
            return z ? 0 : 6;
        }
        switch(v1) {
            case 2: {
                return 0;
            }
            case 3: {
                return z ? 0 : 8;
            }
            case 4: {
                return 4;
            }
            case 6: {
                return 2;
            }
            case 5: 
            case 7: 
            case 8: 
            case 9: 
            case 10: {
                return 5;
            }
            case 11: {
                return 10;
            }
            case 13: {
                return 1;
            }
            case 0: 
            case 1: 
            case 12: 
            case 14: 
            case 16: {
                return 3;
            }
            default: {
                if(z) {
                    throw new IllegalArgumentException("Unknown usage value " + v1 + " in audio attributes");
                }
                return 3;
            }
        }
    }

    @Override
    public boolean equals(Object object0) {
        if(!(object0 instanceof AudioAttributesCompat)) {
            return false;
        }
        return this.mImpl == null ? ((AudioAttributesCompat)object0).mImpl == null : this.mImpl.equals(((AudioAttributesCompat)object0).mImpl);
    }

    public int getContentType() {
        return this.mImpl.getContentType();
    }

    public int getFlags() {
        return this.mImpl.getFlags();
    }

    public int getLegacyStreamType() {
        return this.mImpl.getLegacyStreamType();
    }

    public int getUsage() {
        return this.mImpl.getUsage();
    }

    public int getVolumeControlStream() {
        return this.mImpl.getVolumeControlStream();
    }

    @Override
    public int hashCode() {
        return this.mImpl.hashCode();
    }

    public static void setForceLegacyBehavior(boolean z) {
        AudioAttributesCompat.a = z;
    }

    @Override
    public String toString() {
        return this.mImpl.toString();
    }

    public Object unwrap() {
        return this.mImpl.getAudioAttributes();
    }

    // 去混淆评级： 低(20)
    public static AudioAttributesCompat wrap(Object object0) {
        return AudioAttributesCompat.a ? null : new AudioAttributesCompat(new AudioAttributesImplApi26(((AudioAttributes)object0)));  // 初始化器: Landroidx/media/AudioAttributesImplApi21;-><init>(Landroid/media/AudioAttributes;)V
    }
}

