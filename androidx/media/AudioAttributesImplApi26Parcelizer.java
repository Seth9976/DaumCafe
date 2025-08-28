package androidx.media;

import J1.d;
import android.media.AudioAttributes;

public class AudioAttributesImplApi26Parcelizer {
    public AudioAttributesImplApi26Parcelizer() {
        super();
    }

    public static AudioAttributesImplApi26 read(d d0) {
        AudioAttributesImplApi26 audioAttributesImplApi260 = new AudioAttributesImplApi26();
        audioAttributesImplApi260.mAudioAttributes = (AudioAttributes)d0.readParcelable(audioAttributesImplApi260.mAudioAttributes, 1);
        audioAttributesImplApi260.mLegacyStreamType = d0.readInt(audioAttributesImplApi260.mLegacyStreamType, 2);
        return audioAttributesImplApi260;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi260, d d0) {
        d0.setSerializationFlags(false, false);
        d0.writeParcelable(audioAttributesImplApi260.mAudioAttributes, 1);
        d0.writeInt(audioAttributesImplApi260.mLegacyStreamType, 2);
    }
}

