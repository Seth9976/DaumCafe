package androidx.media;

import java.util.Arrays;

public class AudioAttributesImplBase implements AudioAttributesImpl {
    public int mContentType;
    public int mFlags;
    public int mLegacyStream;
    public int mUsage;

    public AudioAttributesImplBase() {
        super();
        this.mUsage = 0;
        this.mContentType = 0;
        this.mFlags = 0;
        this.mLegacyStream = -1;
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof AudioAttributesImplBase ? this.mContentType == ((AudioAttributesImplBase)object0).getContentType() && this.mFlags == ((AudioAttributesImplBase)object0).getFlags() && this.mUsage == ((AudioAttributesImplBase)object0).getUsage() && this.mLegacyStream == ((AudioAttributesImplBase)object0).mLegacyStream : false;
    }

    @Override  // androidx.media.AudioAttributesImpl
    public Object getAudioAttributes() {
        return null;
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int getContentType() {
        return this.mContentType;
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int getFlags() {
        int v = this.mFlags;
        int v1 = this.getLegacyStreamType();
        if(v1 == 6) {
            return (v | 4) & 273;
        }
        if(v1 == 7) {
            v |= 1;
        }
        return v & 273;
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int getLegacyStreamType() {
        int v = this.mLegacyStream;
        return v == -1 ? AudioAttributesCompat.a(this.mFlags, this.mUsage, false) : v;
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int getRawLegacyStreamType() {
        return this.mLegacyStream;
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int getUsage() {
        return this.mUsage;
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int getVolumeControlStream() {
        return AudioAttributesCompat.a(this.mFlags, this.mUsage, true);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.mContentType, this.mFlags, this.mUsage, this.mLegacyStream});
    }

    @Override
    public String toString() {
        String s;
        StringBuilder stringBuilder0 = new StringBuilder("AudioAttributesCompat:");
        if(this.mLegacyStream != -1) {
            stringBuilder0.append(" stream=");
            stringBuilder0.append(this.mLegacyStream);
            stringBuilder0.append(" derived");
        }
        stringBuilder0.append(" usage=");
        int v = this.mUsage;
        switch(v) {
            case 0: {
                s = "USAGE_UNKNOWN";
                break;
            }
            case 1: {
                s = "USAGE_MEDIA";
                break;
            }
            case 2: {
                s = "USAGE_VOICE_COMMUNICATION";
                break;
            }
            case 3: {
                s = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            }
            case 4: {
                s = "USAGE_ALARM";
                break;
            }
            case 5: {
                s = "USAGE_NOTIFICATION";
                break;
            }
            case 6: {
                s = "USAGE_NOTIFICATION_RINGTONE";
                break;
            }
            case 7: {
                s = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            }
            case 8: {
                s = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            }
            case 9: {
                s = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            }
            case 10: {
                s = "USAGE_NOTIFICATION_EVENT";
                break;
            }
            case 11: {
                s = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            }
            case 12: {
                s = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            }
            case 13: {
                s = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            }
            case 14: {
                s = "USAGE_GAME";
                break;
            }
            case 16: {
                s = "USAGE_ASSISTANT";
                break;
            }
            default: {
                s = "unknown usage " + v;
            }
        }
        stringBuilder0.append(s);
        stringBuilder0.append(" content=");
        stringBuilder0.append(this.mContentType);
        stringBuilder0.append(" flags=0x");
        stringBuilder0.append(Integer.toHexString(this.mFlags).toUpperCase());
        return stringBuilder0.toString();
    }
}

