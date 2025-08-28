package androidx.media;

import J1.d;

public class AudioAttributesImplBaseParcelizer {
    public AudioAttributesImplBaseParcelizer() {
        super();
    }

    public static AudioAttributesImplBase read(d d0) {
        AudioAttributesImplBase audioAttributesImplBase0 = new AudioAttributesImplBase();
        audioAttributesImplBase0.mUsage = d0.readInt(audioAttributesImplBase0.mUsage, 1);
        audioAttributesImplBase0.mContentType = d0.readInt(audioAttributesImplBase0.mContentType, 2);
        audioAttributesImplBase0.mFlags = d0.readInt(audioAttributesImplBase0.mFlags, 3);
        audioAttributesImplBase0.mLegacyStream = d0.readInt(audioAttributesImplBase0.mLegacyStream, 4);
        return audioAttributesImplBase0;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase0, d d0) {
        d0.setSerializationFlags(false, false);
        d0.writeInt(audioAttributesImplBase0.mUsage, 1);
        d0.writeInt(audioAttributesImplBase0.mContentType, 2);
        d0.writeInt(audioAttributesImplBase0.mFlags, 3);
        d0.writeInt(audioAttributesImplBase0.mLegacyStream, 4);
    }
}

