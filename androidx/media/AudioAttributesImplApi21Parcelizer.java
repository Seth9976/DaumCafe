package androidx.media;

import J1.d;
import android.media.AudioAttributes;

public class AudioAttributesImplApi21Parcelizer {
    public AudioAttributesImplApi21Parcelizer() {
        super();
    }

    public static AudioAttributesImplApi21 read(d d0) {
        AudioAttributesImplApi21 audioAttributesImplApi210 = new AudioAttributesImplApi21();
        audioAttributesImplApi210.mAudioAttributes = (AudioAttributes)d0.readParcelable(audioAttributesImplApi210.mAudioAttributes, 1);
        audioAttributesImplApi210.mLegacyStreamType = d0.readInt(audioAttributesImplApi210.mLegacyStreamType, 2);
        return audioAttributesImplApi210;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi210, d d0) {
        d0.setSerializationFlags(false, false);
        d0.writeParcelable(audioAttributesImplApi210.mAudioAttributes, 1);
        d0.writeInt(audioAttributesImplApi210.mLegacyStreamType, 2);
    }
}

