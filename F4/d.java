package f4;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import j4.Y;
import j4.a;
import j4.z;
import java.util.Locale;

public final class d implements u {
    public final Resources a;

    public d(Resources resources0) {
        super();
        this.a = (Resources)a.checkNotNull(resources0);
    }

    public final String a(Format format0) {
        String s = this.c(new String[]{(TextUtils.isEmpty(format0.language) || "und".equals(format0.language) ? "" : (Y.SDK_INT < 21 ? new Locale(format0.language) : Locale.forLanguageTag(format0.language)).getDisplayName()), this.b(format0)});
        if(TextUtils.isEmpty(s)) {
            return TextUtils.isEmpty(format0.label) ? "" : format0.label;
        }
        return s;
    }

    public final String b(Format format0) {
        Resources resources0 = this.a;
        String s = (format0.roleFlags & 2) == 0 ? "" : resources0.getString(p.exo_track_role_alternate);
        if((format0.roleFlags & 4) != 0) {
            s = this.c(new String[]{s, resources0.getString(p.exo_track_role_supplementary)});
        }
        if((format0.roleFlags & 8) != 0) {
            s = this.c(new String[]{s, resources0.getString(p.exo_track_role_commentary)});
        }
        return (format0.roleFlags & 0x440) == 0 ? s : this.c(new String[]{s, resources0.getString(p.exo_track_role_closed_captions)});
    }

    public final String c(String[] arr_s) {
        String s = "";
        for(int v = 0; v < arr_s.length; ++v) {
            String s1 = arr_s[v];
            if(s1.length() > 0) {
                s = TextUtils.isEmpty(s) ? s1 : this.a.getString(p.exo_item_list, new Object[]{s, s1});
            }
        }
        return s;
    }

    @Override  // f4.u
    public String getTrackName(Format format0) {
        String s5;
        String s3;
        int v = z.getTrackType(format0.sampleMimeType);
        if(v == -1) {
            if(z.getVideoMediaMimeType(format0.codecs) != null) {
                v = 2;
            }
            else if(z.getAudioMediaMimeType(format0.codecs) != null) {
                v = 1;
            }
            else if(format0.width != -1 || format0.height != -1) {
                v = 2;
            }
            else if(format0.channelCount == -1 && format0.sampleRate == -1) {
                v = -1;
            }
            else {
                v = 1;
            }
        }
        Resources resources0 = this.a;
        String s = "";
        if(v == 2) {
            String s1 = this.b(format0);
            String s2 = format0.width == -1 || format0.height == -1 ? "" : resources0.getString(p.exo_track_resolution, new Object[]{format0.width, format0.height});
            int v1 = format0.bitrate;
            if(v1 != -1) {
                s = resources0.getString(p.exo_track_bitrate, new Object[]{((float)(((float)v1) / 1000000.0f))});
            }
            s3 = this.c(new String[]{s1, s2, s});
            return s3.length() == 0 ? resources0.getString(p.exo_track_unknown) : s3;
        }
        if(v == 1) {
            String s4 = this.a(format0);
            int v2 = format0.channelCount;
            if(v2 == -1 || v2 < 1) {
                s5 = "";
            }
            else {
                switch(v2) {
                    case 1: {
                        s5 = resources0.getString(p.exo_track_mono);
                        break;
                    }
                    case 2: {
                        s5 = resources0.getString(p.exo_track_stereo);
                        break;
                    }
                    case 6: 
                    case 7: {
                        s5 = resources0.getString(p.exo_track_surround_5_point_1);
                        break;
                    }
                    case 8: {
                        s5 = resources0.getString(p.exo_track_surround_7_point_1);
                        break;
                    }
                    default: {
                        s5 = resources0.getString(p.exo_track_surround);
                    }
                }
            }
            int v3 = format0.bitrate;
            if(v3 != -1) {
                s = resources0.getString(p.exo_track_bitrate, new Object[]{((float)(((float)v3) / 1000000.0f))});
            }
            s3 = this.c(new String[]{s4, s5, s});
            return s3.length() == 0 ? resources0.getString(p.exo_track_unknown) : s3;
        }
        s3 = this.a(format0);
        return s3.length() == 0 ? resources0.getString(p.exo_track_unknown) : s3;
    }
}

