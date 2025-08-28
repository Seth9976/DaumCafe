package android.support.v4.media;

import J1.d;
import androidx.media.AudioAttributesImplBase;

public final class AudioAttributesImplBaseParcelizer extends androidx.media.AudioAttributesImplBaseParcelizer {
    public AudioAttributesImplBaseParcelizer() {
        super();
    }

    @Override  // androidx.media.AudioAttributesImplBaseParcelizer
    public static AudioAttributesImplBase read(d d0) {
        return androidx.media.AudioAttributesImplBaseParcelizer.read(d0);
    }

    @Override  // androidx.media.AudioAttributesImplBaseParcelizer
    public static void write(AudioAttributesImplBase audioAttributesImplBase0, d d0) {
        androidx.media.AudioAttributesImplBaseParcelizer.write(audioAttributesImplBase0, d0);
    }
}

