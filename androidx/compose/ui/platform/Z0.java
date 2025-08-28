package androidx.compose.ui.platform;

import O.j;
import android.os.Parcel;
import android.util.Base64;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.u1;
import androidx.compose.ui.text.S;
import androidx.compose.ui.text.font.H;
import androidx.compose.ui.text.font.J;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.style.G;
import androidx.compose.ui.text.style.b;
import androidx.compose.ui.text.style.y;
import androidx.compose.ui.text.style.z;
import g0.E;
import g0.F;
import kotlin.D;
import kotlin.collections.h0;

public final class z0 {
    public static final int $stable = 8;
    public final Parcel a;

    public z0(String s) {
        super();
        Parcel parcel0 = Parcel.obtain();
        this.a = parcel0;
        byte[] arr_b = Base64.decode(s, 0);
        parcel0.unmarshall(arr_b, 0, arr_b.length);
        parcel0.setDataPosition(0);
    }

    public final long decodeColor-0d7_KjU() {
        return b0.constructor-impl(D.constructor-impl(this.a.readLong()));
    }

    public final int decodeFontStyle-_-LCdwA() {
        int v = this.a.readByte();
        if(v == 0) {
            return H.Companion.getNormal-_-LCdwA();
        }
        return v == 1 ? H.Companion.getItalic-_-LCdwA() : H.Companion.getNormal-_-LCdwA();
    }

    public final int decodeFontSynthesis-GVVA2EU() {
        int v = this.a.readByte();
        if(v == 0) {
            return J.Companion.getNone-GVVA2EU();
        }
        switch(v) {
            case 1: {
                return J.Companion.getAll-GVVA2EU();
            }
            case 2: {
                return J.Companion.getWeight-GVVA2EU();
            }
            case 3: {
                return J.Companion.getStyle-GVVA2EU();
            }
            default: {
                return J.Companion.getNone-GVVA2EU();
            }
        }
    }

    public final T decodeFontWeight() {
        return new T(this.a.readInt());
    }

    public final S decodeSpanStyle() {
        z z2;
        U0 u00 = new U0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 0x3FFF, null);
    alab1:
        while(true) {
            Parcel parcel0 = this.a;
            boolean z = true;
            if(parcel0.dataAvail() <= 1) {
                break;
            }
            int v = parcel0.readByte();
            if(v == 1) {
                if(parcel0.dataAvail() < 8) {
                    break;
                }
                u00.setColor-8_81llA(this.decodeColor-0d7_KjU());
            }
            else {
                switch(v) {
                    case 3: {
                        if(parcel0.dataAvail() < 4) {
                            break alab1;
                        }
                        u00.setFontWeight(this.decodeFontWeight());
                        continue;
                    }
                    case 4: {
                        if(parcel0.dataAvail() < 1) {
                            break alab1;
                        }
                        u00.setFontStyle-mLjRB2g(H.box-impl(this.decodeFontStyle-_-LCdwA()));
                        continue;
                    }
                    case 5: {
                        if(parcel0.dataAvail() < 1) {
                            break alab1;
                        }
                        u00.setFontSynthesis-tDdu0R4(J.box-impl(this.decodeFontSynthesis-GVVA2EU()));
                        continue;
                    }
                    case 6: {
                        u00.setFontFeatureSettings(parcel0.readString());
                        continue;
                    }
                    case 7: {
                        if(parcel0.dataAvail() < 5) {
                            break alab1;
                        }
                        u00.setLetterSpacing--R2X_6o(this.decodeTextUnit-XSAIIZE());
                        continue;
                    }
                    case 8: {
                        if(parcel0.dataAvail() < 4) {
                            break alab1;
                        }
                        u00.setBaselineShift-_isdbwI(b.box-impl(b.constructor-impl(parcel0.readFloat())));
                        continue;
                    }
                    case 9: {
                        if(parcel0.dataAvail() < 8) {
                            break alab1;
                        }
                        u00.setTextGeometricTransform(new G(parcel0.readFloat(), parcel0.readFloat()));
                        continue;
                    }
                    case 10: {
                        if(parcel0.dataAvail() < 8) {
                            break alab1;
                        }
                        u00.setBackground-8_81llA(this.decodeColor-0d7_KjU());
                        continue;
                    }
                    case 11: {
                        if(parcel0.dataAvail() < 4) {
                            break alab1;
                        }
                        int v1 = parcel0.readInt();
                        y y0 = z.Companion;
                        boolean z1 = (y0.getLineThrough().getMask() & v1) != 0;
                        if((v1 & y0.getUnderline().getMask()) == 0) {
                            z = false;
                        }
                        if(z1 && z) {
                            z2 = y0.combine(h0.listOf(new z[]{y0.getLineThrough(), y0.getUnderline()}));
                        }
                        else if(z1) {
                            z2 = y0.getLineThrough();
                        }
                        else {
                            z2 = z ? y0.getUnderline() : y0.getNone();
                        }
                        u00.setTextDecoration(z2);
                        continue;
                    }
                    case 12: {
                        if(parcel0.dataAvail() >= 20) {
                            break;
                        }
                        break alab1;
                    }
                    default: {
                        continue;
                    }
                }
                u00.setShadow(new u1(this.decodeColor-0d7_KjU(), j.Offset(parcel0.readFloat(), parcel0.readFloat()), parcel0.readFloat(), null));
            }
        }
        return u00.toSpanStyle();
    }

    public final long decodeTextUnit-XSAIIZE() {
        long v1;
        Parcel parcel0 = this.a;
        int v = parcel0.readByte();
        if(v == 1) {
            v1 = g0.H.Companion.getSp-UIouoOA();
            return g0.H.equals-impl0(v1, g0.H.Companion.getUnspecified-UIouoOA()) ? E.Companion.getUnspecified-XSAIIZE() : F.TextUnit-anM5pPY(parcel0.readFloat(), v1);
        }
        v1 = v == 2 ? g0.H.Companion.getEm-UIouoOA() : g0.H.Companion.getUnspecified-UIouoOA();
        return g0.H.equals-impl0(v1, g0.H.Companion.getUnspecified-UIouoOA()) ? E.Companion.getUnspecified-XSAIIZE() : F.TextUnit-anM5pPY(parcel0.readFloat(), v1);
    }
}

