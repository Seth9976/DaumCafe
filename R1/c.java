package r1;

import android.media.AudioAttributes.Builder;
import android.media.AudioAttributes;
import androidx.media.AudioAttributesImpl;
import androidx.media.AudioAttributesImplApi21;

public abstract class c implements b {
    public final AudioAttributes.Builder a;

    public c() {
        super();
        this.a = new AudioAttributes.Builder();
    }

    public c(Object object0) {
        super();
        this.a = new AudioAttributes.Builder(((AudioAttributes)object0));
    }

    @Override  // r1.b
    public AudioAttributesImpl build() {
        return new AudioAttributesImplApi21(this.a.build());
    }

    @Override  // r1.b
    public b setContentType(int v) {
        return this.setContentType(v);
    }

    public c setContentType(int v) {
        this.a.setContentType(v);
        return this;
    }

    @Override  // r1.b
    public b setFlags(int v) {
        return this.setFlags(v);
    }

    public c setFlags(int v) {
        this.a.setFlags(v);
        return this;
    }

    @Override  // r1.b
    public b setLegacyStreamType(int v) {
        return this.setLegacyStreamType(v);
    }

    public c setLegacyStreamType(int v) {
        this.a.setLegacyStreamType(v);
        return this;
    }

    @Override  // r1.b
    public b setUsage(int v) {
        return this.setUsage(v);
    }

    public c setUsage(int v) {
        if(v == 16) {
            v = 12;
        }
        this.a.setUsage(v);
        return this;
    }
}

