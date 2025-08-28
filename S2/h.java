package s2;

import com.airbnb.lottie.model.content.Mask.MaskMode;
import r2.d;

public final class h {
    public final Mask.MaskMode a;
    public final r2.h b;
    public final d c;
    public final boolean d;

    public h(Mask.MaskMode mask$MaskMode0, r2.h h0, d d0, boolean z) {
        super();
        this.a = mask$MaskMode0;
        this.b = h0;
        this.c = d0;
        this.d = z;
    }

    public Mask.MaskMode getMaskMode() {
        return this.a;
    }

    public r2.h getMaskPath() {
        return this.b;
    }

    public d getOpacity() {
        return this.c;
    }

    public boolean isInverted() {
        return this.d;
    }
}

