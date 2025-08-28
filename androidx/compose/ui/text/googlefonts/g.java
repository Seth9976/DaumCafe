package androidx.compose.ui.text.googlefonts;

import android.content.Context;
import androidx.compose.ui.text.font.H;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.font.q;

public abstract class g {
    public static final q Font-wCLgNak(e e0, d d0, T t0, int v) {
        return new f(e0.getName(), d0, t0, v, e0.getBestEffort(), null);
    }

    public static q Font-wCLgNak$default(e e0, d d0, T t0, int v, int v1, Object object0) {
        if((v1 & 4) != 0) {
            t0 = T.Companion.getW400();
        }
        if((v1 & 8) != 0) {
            v = H.Companion.getNormal-_-LCdwA();
        }
        return g.Font-wCLgNak(e0, d0, t0, v);
    }

    public static final String access$reasonToString(int v) {
        switch(v) {
            case -4: {
                return "Font was not loaded due to security issues. This usually means the font was attempted to load in a restricted context";
            }
            case -3: {
                return "Generic error loading font, for example variation settings were not parsable";
            }
            case -2: {
                return "The given provider cannot be authenticated with the certificates given.";
            }
            case -1: {
                return "The requested provider was not found on this device.";
            }
            case 1: {
                return "Font not found, please check availability on GoogleFont.Provider.AllFontsList: https://fonts.gstatic.com/s/a/directory.xml";
            }
            case 2: {
                return "The provider found the queried font, but it is currently unavailable.";
            }
            case 3: {
                return "The given query was not supported by this provider.";
            }
            default: {
                return "Unknown error code";
            }
        }
    }

    public static final boolean isAvailableOnDevice(d d0, Context context0) {
        return b.checkAvailable(d0, context0.getPackageManager(), context0.getResources());
    }
}

