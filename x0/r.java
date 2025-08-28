package x0;

import D0.p;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface.CustomFallbackBuilder;
import android.graphics.Typeface;
import android.graphics.fonts.Font.Builder;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily.Builder;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import jeb.synthetic.TWR;
import w0.g;
import w0.h;

public final class r extends w {
    public r() {
        super();
    }

    @Override  // x0.w
    public final Typeface a(Context context0, InputStream inputStream0) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override  // x0.w
    public final Typeface b(Context context0, Typeface typeface0, int v, boolean z) {
        return Typeface.create(typeface0, v, z);
    }

    @Override  // x0.w
    public Typeface createFromFontFamilyFilesResourceEntry(Context context0, g g0, Resources resources0, int v) {
        try {
            h[] arr_h = g0.getEntries();
            FontFamily.Builder fontFamily$Builder0 = null;
            for(int v1 = 0; true; ++v1) {
                if(v1 >= arr_h.length) {
                    if(fontFamily$Builder0 == null) {
                        return null;
                    }
                    FontFamily fontFamily0 = fontFamily$Builder0.build();
                    return new Typeface.CustomFallbackBuilder(fontFamily0).setStyle(r.f(fontFamily0, v).getStyle()).build();
                }
                h h0 = arr_h[v1];
                try {
                    Font font0 = new Font.Builder(resources0, h0.getResourceId()).setWeight(h0.getWeight()).setSlant(((int)h0.isItalic())).setTtcIndex(h0.getTtcIndex()).setFontVariationSettings(h0.getVariationSettings()).build();
                    if(fontFamily$Builder0 == null) {
                        fontFamily$Builder0 = new FontFamily.Builder(font0);
                    }
                    else {
                        fontFamily$Builder0.addFont(font0);
                    }
                }
                catch(IOException unused_ex) {
                }
            }
        }
        catch(Exception unused_ex) {
            return null;
        }
    }

    @Override  // x0.w
    public Typeface createFromFontInfo(Context context0, CancellationSignal cancellationSignal0, p[] arr_p, int v) {
        ContentResolver contentResolver0 = context0.getContentResolver();
        try {
            FontFamily.Builder fontFamily$Builder0 = null;
            for(int v1 = 0; true; ++v1) {
                if(v1 >= arr_p.length) {
                    if(fontFamily$Builder0 == null) {
                        return null;
                    }
                    FontFamily fontFamily0 = fontFamily$Builder0.build();
                    return new Typeface.CustomFallbackBuilder(fontFamily0).setStyle(r.f(fontFamily0, v).getStyle()).build();
                }
                p p0 = arr_p[v1];
                try {
                    ParcelFileDescriptor parcelFileDescriptor0 = contentResolver0.openFileDescriptor(p0.getUri(), "r", cancellationSignal0);
                    if(parcelFileDescriptor0 != null) {
                        try {
                            Font font0 = new Font.Builder(parcelFileDescriptor0).setWeight(p0.getWeight()).setSlant(((int)p0.isItalic())).setTtcIndex(p0.getTtcIndex()).build();
                            if(fontFamily$Builder0 == null) {
                                fontFamily$Builder0 = new FontFamily.Builder(font0);
                            }
                            else {
                                fontFamily$Builder0.addFont(font0);
                            }
                        }
                        catch(Throwable throwable0) {
                            TWR.safeClose$NT(parcelFileDescriptor0, throwable0);
                            throw throwable0;
                        }
                        parcelFileDescriptor0.close();
                    }
                }
                catch(IOException unused_ex) {
                }
            }
        }
        catch(Exception unused_ex) {
            return null;
        }
    }

    @Override  // x0.w
    public Typeface createFromResourcesFontFile(Context context0, Resources resources0, int v, String s, int v1) {
        try {
            Font font0 = new Font.Builder(resources0, v).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(font0).build()).setStyle(font0.getStyle()).build();
        }
        catch(Exception unused_ex) {
            return null;
        }
    }

    @Override  // x0.w
    public final p d(int v, p[] arr_p) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    public static Font f(FontFamily fontFamily0, int v) {
        FontStyle fontStyle0 = new FontStyle(((v & 1) == 0 ? 400 : 700), ((v & 2) == 0 ? 0 : 1));
        Font font0 = fontFamily0.getFont(0);
        int v2 = r.g(fontStyle0, font0.getStyle());
        for(int v1 = 1; v1 < fontFamily0.getSize(); ++v1) {
            Font font1 = fontFamily0.getFont(v1);
            int v3 = r.g(fontStyle0, font1.getStyle());
            if(v3 < v2) {
                font0 = font1;
                v2 = v3;
            }
        }
        return font0;
    }

    public static int g(FontStyle fontStyle0, FontStyle fontStyle1) {
        int v = Math.abs(fontStyle0.getWeight() - fontStyle1.getWeight());
        return fontStyle0.getSlant() == fontStyle1.getSlant() ? v / 100 : v / 100 + 2;
    }
}

