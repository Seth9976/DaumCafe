package t3;

import android.annotation.TargetApi;
import android.media.AudioAttributes.Builder;
import android.media.AudioAttributes;
import j4.Y;

public final class f {
    public static final f DEFAULT;
    public AudioAttributes a;
    public final int allowedCapturePolicy;
    public final int contentType;
    public final int flags;
    public final int usage;

    static {
        f.DEFAULT = new e().build();
    }

    public f(int v, int v1, int v2, int v3) {
        super();
        this.contentType = v;
        this.flags = v1;
        this.usage = v2;
        this.allowedCapturePolicy = v3;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return f.class == class0 && (this.contentType == ((f)object0).contentType && this.flags == ((f)object0).flags && this.usage == ((f)object0).usage && this.allowedCapturePolicy == ((f)object0).allowedCapturePolicy);
        }
        return false;
    }

    @TargetApi(21)
    public AudioAttributes getAudioAttributesV21() {
        if(this.a == null) {
            AudioAttributes.Builder audioAttributes$Builder0 = new AudioAttributes.Builder().setContentType(this.contentType).setFlags(this.flags).setUsage(this.usage);
            if(Y.SDK_INT >= 29) {
                audioAttributes$Builder0.setAllowedCapturePolicy(this.allowedCapturePolicy);
            }
            this.a = audioAttributes$Builder0.build();
        }
        return this.a;
    }

    @Override
    public int hashCode() {
        return (((this.contentType + 0x20F) * 0x1F + this.flags) * 0x1F + this.usage) * 0x1F + this.allowedCapturePolicy;
    }
}

