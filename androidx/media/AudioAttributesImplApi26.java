package androidx.media;

public class AudioAttributesImplApi26 extends AudioAttributesImplApi21 {
    public AudioAttributesImplApi26() {
        super();
    }

    @Override  // androidx.media.AudioAttributesImplApi21
    public int getVolumeControlStream() {
        return this.mAudioAttributes.getVolumeControlStream();
    }
}

