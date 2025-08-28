package r1;

import androidx.media.AudioAttributesImpl;
import androidx.media.AudioAttributesImplApi26;

public final class d extends c {
    @Override  // r1.c
    public AudioAttributesImpl build() {
        return new AudioAttributesImplApi26(this.a.build());  // 初始化器: Landroidx/media/AudioAttributesImplApi21;-><init>(Landroid/media/AudioAttributes;)V
    }

    @Override  // r1.c
    public b setUsage(int v) {
        return this.setUsage(v);
    }

    @Override  // r1.c
    public c setUsage(int v) {
        return this.setUsage(v);
    }

    public d setUsage(int v) {
        this.a.setUsage(v);
        return this;
    }
}

