package android.support.v4.media;

import J1.d;
import androidx.media.AudioAttributesCompat;

public final class AudioAttributesCompatParcelizer extends androidx.media.AudioAttributesCompatParcelizer {
    public AudioAttributesCompatParcelizer() {
        super();
    }

    @Override  // androidx.media.AudioAttributesCompatParcelizer
    public static AudioAttributesCompat read(d d0) {
        return androidx.media.AudioAttributesCompatParcelizer.read(d0);
    }

    @Override  // androidx.media.AudioAttributesCompatParcelizer
    public static void write(AudioAttributesCompat audioAttributesCompat0, d d0) {
        androidx.media.AudioAttributesCompatParcelizer.write(audioAttributesCompat0, d0);
    }
}

