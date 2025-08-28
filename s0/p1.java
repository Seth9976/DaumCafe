package s0;

import android.content.res.Configuration;
import kotlin.jvm.internal.A;

public final class p1 {
    public final boolean a;
    public final Configuration b;

    public p1(boolean z) {
        super();
        this.a = z;
    }

    public p1(boolean z, Configuration configuration0) {
        A.checkNotNullParameter(configuration0, "newConfig");
        this(z);
        this.b = configuration0;
    }

    public final Configuration getNewConfig() {
        Configuration configuration0 = this.b;
        if(configuration0 == null) {
            throw new IllegalStateException("PictureInPictureModeChangedInfo must be constructed with the constructor that takes a Configuration to access the newConfig. Are you running on an API 26 or higher device that makes this information available?");
        }
        return configuration0;
    }

    public final boolean isInPictureInPictureMode() {
        return this.a;
    }
}

