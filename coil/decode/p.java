package coil.decode;

import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.T0;

public abstract class p {
    public static final Set a;

    static {
        p.a = T0.setOf(new String[]{"image/jpeg", "image/webp", "image/heic", "image/heif"});
    }

    public static final boolean isRotated(l l0) {
        return l0.getRotationDegrees() > 0;
    }

    public static final boolean isSwapped(l l0) {
        switch(l0.getRotationDegrees()) {
            case 90: 
            case 270: {
                return true;
            }
            default: {
                return false;
            }
        }
    }

    public static final boolean supports(ExifOrientationPolicy exifOrientationPolicy0, String s) {
        switch(o.$EnumSwitchMapping$0[exifOrientationPolicy0.ordinal()]) {
            case 1: {
                return s != null && p.a.contains(s);
            }
            case 2: {
                return false;
            }
            case 3: {
                return true;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

