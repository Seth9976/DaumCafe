package androidx.compose.ui.graphics;

import Q1.s;
import android.graphics.BlendMode;
import android.graphics.PorterDuff.Mode;
import android.os.Build.VERSION;

public abstract class c {
    public static final boolean isSupported-s9anfk8(int v) {
        return Build.VERSION.SDK_INT >= 29 || K.equals-impl0(v, K.Companion.getSrcOver-0nO6VwU()) || c.toPorterDuffMode-s9anfk8(v) != PorterDuff.Mode.SRC_OVER;
    }

    public static final BlendMode toAndroidBlendMode-s9anfk8(int v) {
        J j0 = K.Companion;
        if(K.equals-impl0(v, j0.getClear-0nO6VwU())) {
            return s.u();
        }
        if(K.equals-impl0(v, j0.getSrc-0nO6VwU())) {
            return s.w();
        }
        if(K.equals-impl0(v, j0.getDst-0nO6VwU())) {
            return BlendMode.DST;
        }
        if(K.equals-impl0(v, j0.getSrcOver-0nO6VwU())) {
            return BlendMode.SRC_OVER;
        }
        if(K.equals-impl0(v, j0.getDstOver-0nO6VwU())) {
            return BlendMode.DST_OVER;
        }
        if(K.equals-impl0(v, j0.getSrcIn-0nO6VwU())) {
            return BlendMode.SRC_IN;
        }
        if(K.equals-impl0(v, j0.getDstIn-0nO6VwU())) {
            return BlendMode.DST_IN;
        }
        if(K.equals-impl0(v, j0.getSrcOut-0nO6VwU())) {
            return BlendMode.SRC_OUT;
        }
        if(K.equals-impl0(v, j0.getDstOut-0nO6VwU())) {
            return BlendMode.DST_OUT;
        }
        if(K.equals-impl0(v, j0.getSrcAtop-0nO6VwU())) {
            return BlendMode.SRC_ATOP;
        }
        if(K.equals-impl0(v, j0.getDstAtop-0nO6VwU())) {
            return BlendMode.DST_ATOP;
        }
        if(K.equals-impl0(v, j0.getXor-0nO6VwU())) {
            return BlendMode.XOR;
        }
        if(K.equals-impl0(v, j0.getPlus-0nO6VwU())) {
            return BlendMode.PLUS;
        }
        if(K.equals-impl0(v, j0.getModulate-0nO6VwU())) {
            return BlendMode.MODULATE;
        }
        if(K.equals-impl0(v, j0.getScreen-0nO6VwU())) {
            return BlendMode.SCREEN;
        }
        if(K.equals-impl0(v, j0.getOverlay-0nO6VwU())) {
            return BlendMode.OVERLAY;
        }
        if(K.equals-impl0(v, j0.getDarken-0nO6VwU())) {
            return BlendMode.DARKEN;
        }
        if(K.equals-impl0(v, j0.getLighten-0nO6VwU())) {
            return BlendMode.LIGHTEN;
        }
        if(K.equals-impl0(v, j0.getColorDodge-0nO6VwU())) {
            return s.c();
        }
        if(K.equals-impl0(v, j0.getColorBurn-0nO6VwU())) {
            return s.t();
        }
        if(K.equals-impl0(v, j0.getHardlight-0nO6VwU())) {
            return s.x();
        }
        if(K.equals-impl0(v, j0.getSoftlight-0nO6VwU())) {
            return s.y();
        }
        if(K.equals-impl0(v, j0.getDifference-0nO6VwU())) {
            return s.z();
        }
        if(K.equals-impl0(v, j0.getExclusion-0nO6VwU())) {
            return s.A();
        }
        if(K.equals-impl0(v, j0.getMultiply-0nO6VwU())) {
            return s.B();
        }
        if(K.equals-impl0(v, j0.getHue-0nO6VwU())) {
            return s.C();
        }
        if(K.equals-impl0(v, j0.getSaturation-0nO6VwU())) {
            return s.D();
        }
        if(K.equals-impl0(v, j0.getColor-0nO6VwU())) {
            return s.v();
        }
        return K.equals-impl0(v, j0.getLuminosity-0nO6VwU()) ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final int toComposeBlendMode(BlendMode blendMode0) {
        switch(b.$EnumSwitchMapping$0[s.a(blendMode0)]) {
            case 1: {
                return K.Companion.getClear-0nO6VwU();
            }
            case 2: {
                return K.Companion.getSrc-0nO6VwU();
            }
            case 3: {
                return K.Companion.getDst-0nO6VwU();
            }
            case 4: {
                return K.Companion.getSrcOver-0nO6VwU();
            }
            case 5: {
                return K.Companion.getDstOver-0nO6VwU();
            }
            case 6: {
                return K.Companion.getSrcIn-0nO6VwU();
            }
            case 7: {
                return K.Companion.getDstIn-0nO6VwU();
            }
            case 8: {
                return K.Companion.getSrcOut-0nO6VwU();
            }
            case 9: {
                return K.Companion.getDstOut-0nO6VwU();
            }
            case 10: {
                return K.Companion.getSrcAtop-0nO6VwU();
            }
            case 11: {
                return K.Companion.getDstAtop-0nO6VwU();
            }
            case 12: {
                return K.Companion.getXor-0nO6VwU();
            }
            case 13: {
                return K.Companion.getPlus-0nO6VwU();
            }
            case 14: {
                return K.Companion.getModulate-0nO6VwU();
            }
            case 15: {
                return K.Companion.getScreen-0nO6VwU();
            }
            case 16: {
                return K.Companion.getOverlay-0nO6VwU();
            }
            case 17: {
                return K.Companion.getDarken-0nO6VwU();
            }
            case 18: {
                return K.Companion.getLighten-0nO6VwU();
            }
            case 19: {
                return K.Companion.getColorDodge-0nO6VwU();
            }
            case 20: {
                return K.Companion.getColorBurn-0nO6VwU();
            }
            case 21: {
                return K.Companion.getHardlight-0nO6VwU();
            }
            case 22: {
                return K.Companion.getSoftlight-0nO6VwU();
            }
            case 23: {
                return K.Companion.getDifference-0nO6VwU();
            }
            case 24: {
                return K.Companion.getExclusion-0nO6VwU();
            }
            case 25: {
                return K.Companion.getMultiply-0nO6VwU();
            }
            case 26: {
                return K.Companion.getHue-0nO6VwU();
            }
            case 27: {
                return K.Companion.getSaturation-0nO6VwU();
            }
            case 28: {
                return K.Companion.getColor-0nO6VwU();
            }
            case 29: {
                return K.Companion.getLuminosity-0nO6VwU();
            }
            default: {
                return K.Companion.getSrcOver-0nO6VwU();
            }
        }
    }

    public static final PorterDuff.Mode toPorterDuffMode-s9anfk8(int v) {
        J j0 = K.Companion;
        if(K.equals-impl0(v, j0.getClear-0nO6VwU())) {
            return PorterDuff.Mode.CLEAR;
        }
        if(K.equals-impl0(v, j0.getSrc-0nO6VwU())) {
            return PorterDuff.Mode.SRC;
        }
        if(K.equals-impl0(v, j0.getDst-0nO6VwU())) {
            return PorterDuff.Mode.DST;
        }
        if(K.equals-impl0(v, j0.getSrcOver-0nO6VwU())) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if(K.equals-impl0(v, j0.getDstOver-0nO6VwU())) {
            return PorterDuff.Mode.DST_OVER;
        }
        if(K.equals-impl0(v, j0.getSrcIn-0nO6VwU())) {
            return PorterDuff.Mode.SRC_IN;
        }
        if(K.equals-impl0(v, j0.getDstIn-0nO6VwU())) {
            return PorterDuff.Mode.DST_IN;
        }
        if(K.equals-impl0(v, j0.getSrcOut-0nO6VwU())) {
            return PorterDuff.Mode.SRC_OUT;
        }
        if(K.equals-impl0(v, j0.getDstOut-0nO6VwU())) {
            return PorterDuff.Mode.DST_OUT;
        }
        if(K.equals-impl0(v, j0.getSrcAtop-0nO6VwU())) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        if(K.equals-impl0(v, j0.getDstAtop-0nO6VwU())) {
            return PorterDuff.Mode.DST_ATOP;
        }
        if(K.equals-impl0(v, j0.getXor-0nO6VwU())) {
            return PorterDuff.Mode.XOR;
        }
        if(K.equals-impl0(v, j0.getPlus-0nO6VwU())) {
            return PorterDuff.Mode.ADD;
        }
        if(K.equals-impl0(v, j0.getScreen-0nO6VwU())) {
            return PorterDuff.Mode.SCREEN;
        }
        if(K.equals-impl0(v, j0.getOverlay-0nO6VwU())) {
            return PorterDuff.Mode.OVERLAY;
        }
        if(K.equals-impl0(v, j0.getDarken-0nO6VwU())) {
            return PorterDuff.Mode.DARKEN;
        }
        if(K.equals-impl0(v, j0.getLighten-0nO6VwU())) {
            return PorterDuff.Mode.LIGHTEN;
        }
        return K.equals-impl0(v, j0.getModulate-0nO6VwU()) ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }
}

