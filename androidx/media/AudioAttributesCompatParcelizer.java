package androidx.media;

import J1.d;

public class AudioAttributesCompatParcelizer {
    public AudioAttributesCompatParcelizer() {
        super();
    }

    public static AudioAttributesCompat read(d d0) {
        AudioAttributesCompat audioAttributesCompat0 = new AudioAttributesCompat();
        audioAttributesCompat0.mImpl = (AudioAttributesImpl)d0.readVersionedParcelable(audioAttributesCompat0.mImpl, 1);
        return audioAttributesCompat0;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat0, d d0) {
        d0.setSerializationFlags(false, false);
        d0.writeVersionedParcelable(audioAttributesCompat0.mImpl, 1);
    }
}

