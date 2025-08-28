package U3;

import D3.v;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData.SchemeData;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import h4.J;
import j4.T;
import j4.Y;
import j4.Z;
import j4.a;
import j4.z;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import r3.k;

public final class d extends DefaultHandler implements J {
    public final XmlPullParserFactory a;
    public static final Pattern b;
    public static final Pattern c;
    public static final Pattern d;

    static {
        d.b = Pattern.compile("(\\d+)(?:/(\\d+))?");
        d.c = Pattern.compile("CC([1-4])=.*");
        d.d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");
    }

    public d() {
        super();
        try {
            this.a = XmlPullParserFactory.newInstance();
        }
        catch(XmlPullParserException xmlPullParserException0) {
            throw new RuntimeException("Couldn\'t create XmlPullParserFactory instance", xmlPullParserException0);
        }
    }

    public static long a(ArrayList arrayList0, long v, long v1, int v2, long v3) {
        int v4 = v2 < 0 ? ((int)((v3 - v + v1 - 1L) / v1)) : v2 + 1;
        for(int v5 = 0; v5 < v4; ++v5) {
            arrayList0.add(new p(v, v1));
            v += v1;
        }
        return v;
    }

    // 去混淆评级： 中等(50)
    public static boolean b(String s) {
        return z.isText(s) || "application/ttml+xml".equals(s) || "application/x-mp4-vtt".equals(s) || "application/cea-708".equals(s) || "application/cea-608".equals(s);
    }

    public static int c(XmlPullParser xmlPullParser0) {
        int v = 2;
        int v1 = -1;
        String s = xmlPullParser0.getAttributeValue(null, "schemeIdUri");
        if(s == null) {
            s = null;
        }
        if("urn:mpeg:dash:23003:3:audio_channel_configuration:2011".equals(s)) {
            v1 = d.i(xmlPullParser0, "value", -1);
        }
        else if("tag:dolby.com,2014:dash:audio_channel_configuration:2011".equals(s) || "urn:dolby:dash:audio_channel_configuration:2011".equals(s)) {
            String s1 = Y.toLowerInvariant(xmlPullParser0.getAttributeValue(null, "value"));
            if(s1 == null) {
                v = -1;
            }
            else {
                switch(s1) {
                    case "4000": {
                        v = 1;
                        break;
                    }
                    case "a000": {
                        break;
                    }
                    case "f801": {
                        v = 6;
                        break;
                    }
                    case "fa01": {
                        v = 8;
                        break;
                    }
                    default: {
                        v = -1;
                    }
                }
            }
            v1 = v;
        }
        do {
            xmlPullParser0.next();
        }
        while(!Z.isEndTag(xmlPullParser0, "AudioChannelConfiguration"));
        return v1;
    }

    public static Pair d(XmlPullParser xmlPullParser0) {
        String s3;
        byte[] arr_b;
        String s2;
        UUID uUID0;
        SchemeData drmInitData$SchemeData0 = null;
        String s = xmlPullParser0.getAttributeValue(null, "schemeIdUri");
        if(s == null) {
            uUID0 = null;
            s2 = null;
            arr_b = null;
            s3 = null;
        }
        else {
            String s1 = Y.toLowerInvariant(s);
            s1.getClass();
            switch(s1) {
                case "urn:mpeg:dash:mp4protection:2011": {
                    s2 = xmlPullParser0.getAttributeValue(null, "value");
                    String s4 = Z.getAttributeValueIgnorePrefix(xmlPullParser0, "default_KID");
                    if(TextUtils.isEmpty(s4) || "00000000-0000-0000-0000-000000000000".equals(s4)) {
                        uUID0 = null;
                        arr_b = null;
                    }
                    else {
                        String[] arr_s = s4.split("\\s+");
                        UUID[] arr_uUID = new UUID[arr_s.length];
                        for(int v = 0; v < arr_s.length; ++v) {
                            arr_uUID[v] = UUID.fromString(arr_s[v]);
                        }
                        uUID0 = k.COMMON_PSSH_UUID;
                        arr_b = v.buildPsshAtom(uUID0, arr_uUID, null);
                    }
                    s3 = null;
                    break;
                }
                case "urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95": {
                    uUID0 = k.PLAYREADY_UUID;
                    s2 = null;
                    arr_b = null;
                    s3 = null;
                    break;
                }
                case "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed": {
                    uUID0 = k.WIDEVINE_UUID;
                    s2 = null;
                    arr_b = null;
                    s3 = null;
                    break;
                }
                default: {
                    uUID0 = null;
                    s2 = null;
                    arr_b = null;
                    s3 = null;
                }
            }
        }
        do {
            xmlPullParser0.next();
            if(Z.isStartTag(xmlPullParser0, "ms:laurl")) {
                s3 = xmlPullParser0.getAttributeValue(null, "licenseUrl");
            }
            else if(arr_b != null || !Z.isStartTagIgnorePrefix(xmlPullParser0, "pssh") || xmlPullParser0.next() != 4) {
                if(arr_b == null) {
                    UUID uUID2 = k.PLAYREADY_UUID;
                    if(uUID2.equals(uUID0) && Z.isStartTag(xmlPullParser0, "mspr:pro") && xmlPullParser0.next() == 4) {
                        arr_b = v.buildPsshAtom(uUID2, Base64.decode(xmlPullParser0.getText(), 0));
                        continue;
                    }
                }
                d.maybeSkipTag(xmlPullParser0);
            }
            else {
                byte[] arr_b1 = Base64.decode(xmlPullParser0.getText(), 0);
                UUID uUID1 = v.parseUuid(arr_b1);
                if(uUID1 == null) {
                    j4.v.w("MpdParser", "Skipping malformed cenc:pssh data");
                    uUID0 = null;
                    arr_b = null;
                }
                else {
                    arr_b = arr_b1;
                    uUID0 = uUID1;
                }
            }
        }
        while(!Z.isEndTag(xmlPullParser0, "ContentProtection"));
        if(uUID0 != null) {
            drmInitData$SchemeData0 = new SchemeData(uUID0, s3, "video/mp4", arr_b);
        }
        return Pair.create(s2, drmInitData$SchemeData0);
    }

    public static int e(XmlPullParser xmlPullParser0) {
        String s = xmlPullParser0.getAttributeValue(null, "contentType");
        if(!TextUtils.isEmpty(s)) {
            if("audio".equals(s)) {
                return 1;
            }
            if("video".equals(s)) {
                return 2;
            }
            return "text".equals(s) ? 3 : -1;
        }
        return -1;
    }

    public static int f(String s) {
        if(s == null) {
            return 0;
        }
        switch(s) {
            case "alternate": {
                return 2;
            }
            case "caption": {
                return 0x40;
            }
            case "commentary": {
                return 8;
            }
            case "description": {
                return 0x200;
            }
            case "dub": {
                return 16;
            }
            case "emergency": {
                return 0x20;
            }
            case "enhanced-audio-intelligibility": {
                return 0x800;
            }
            case "main": {
                return 1;
            }
            case "sign": {
                return 0x100;
            }
            case "subtitle": {
                return 0x80;
            }
            case "supplementary": {
                return 4;
            }
            default: {
                return 0;
            }
        }
    }

    public static e g(XmlPullParser xmlPullParser0, String s) {
        String s1 = null;
        String s2 = xmlPullParser0.getAttributeValue(null, "schemeIdUri");
        if(s2 == null) {
            s2 = "";
        }
        String s3 = xmlPullParser0.getAttributeValue(null, "value");
        if(s3 == null) {
            s3 = null;
        }
        String s4 = xmlPullParser0.getAttributeValue(null, "id");
        if(s4 != null) {
            s1 = s4;
        }
        do {
            xmlPullParser0.next();
        }
        while(!Z.isEndTag(xmlPullParser0, s));
        return new e(s2, s3, s1);
    }

    public static float h(XmlPullParser xmlPullParser0, float f) {
        String s = xmlPullParser0.getAttributeValue(null, "frameRate");
        if(s != null) {
            Matcher matcher0 = d.b.matcher(s);
            if(matcher0.matches()) {
                int v = Integer.parseInt(matcher0.group(1));
                String s1 = matcher0.group(2);
                return TextUtils.isEmpty(s1) ? ((float)v) : ((float)v) / ((float)Integer.parseInt(s1));
            }
        }
        return f;
    }

    public static int i(XmlPullParser xmlPullParser0, String s, int v) {
        String s1 = xmlPullParser0.getAttributeValue(null, s);
        return s1 == null ? v : Integer.parseInt(s1);
    }

    public static long j(XmlPullParser xmlPullParser0, String s, long v) {
        String s1 = xmlPullParser0.getAttributeValue(null, s);
        return s1 == null ? v : Long.parseLong(s1);
    }

    public static b k(XmlPullParser xmlPullParser0, String s) {
        long v62;
        long v10;
        ArrayList arrayList6;
        ArrayList arrayList5;
        ArrayList arrayList4;
        String s20;
        String s53;
        long v52;
        ArrayList arrayList30;
        int v48;
        int v47;
        int v46;
        String s50;
        int v45;
        Format format0;
        int v39;
        String s45;
        int v34;
        ArrayList arrayList27;
        String s43;
        String s42;
        q q3;
        int v32;
        long v31;
        String s41;
        String s40;
        String s39;
        long v25;
        String s32;
        int v23;
        int v22;
        int v21;
        ArrayList arrayList18;
        ArrayList arrayList17;
        ArrayList arrayList16;
        String s29;
        ArrayList arrayList15;
        int v20;
        ArrayList arrayList14;
        ArrayList arrayList20;
        ArrayList arrayList19;
        String s30;
        String s11;
        ArrayList arrayList1;
        String s10;
        XmlPullParser xmlPullParser2;
        long v5;
        long v4;
        long v3;
        XmlPullParser xmlPullParser1 = xmlPullParser0;
        String s1 = null;
        String s2 = xmlPullParser1.getAttributeValue(null, "availabilityStartTime");
        long v = s2 == null ? 0x8000000000000001L : Y.parseXsDateTime(s2);
        String s3 = xmlPullParser1.getAttributeValue(null, "mediaPresentationDuration");
        long v1 = s3 == null ? 0x8000000000000001L : Y.parseXsDuration(s3);
        String s4 = xmlPullParser1.getAttributeValue(null, "minBufferTime");
        long v2 = s4 == null ? 0x8000000000000001L : Y.parseXsDuration(s4);
        boolean z = "dynamic".equals(xmlPullParser1.getAttributeValue(null, "type"));
        if(z) {
            String s5 = xmlPullParser1.getAttributeValue(null, "minimumUpdatePeriod");
            v3 = s5 == null ? 0x8000000000000001L : Y.parseXsDuration(s5);
        }
        else {
            v3 = 0x8000000000000001L;
        }
        if(z) {
            String s6 = xmlPullParser1.getAttributeValue(null, "timeShiftBufferDepth");
            v4 = s6 == null ? 0x8000000000000001L : Y.parseXsDuration(s6);
        }
        else {
            v4 = 0x8000000000000001L;
        }
        if(z) {
            String s7 = xmlPullParser1.getAttributeValue(null, "suggestedPresentationDelay");
            v5 = s7 == null ? 0x8000000000000001L : Y.parseXsDuration(s7);
        }
        else {
            v5 = 0x8000000000000001L;
        }
        String s8 = xmlPullParser1.getAttributeValue(null, "publishTime");
        long v6 = s8 == null ? 0x8000000000000001L : Y.parseXsDateTime(s8);
        ArrayList arrayList0 = new ArrayList();
        long v7 = z ? 0x8000000000000001L : 0L;
        String s9 = s;
        h h0 = null;
        u u0 = null;
        Uri uri0 = null;
        boolean z1 = false;
        boolean z2 = false;
        while(true) {
            xmlPullParser0.next();
            if(Z.isStartTag(xmlPullParser1, "BaseURL")) {
                if(z1) {
                    xmlPullParser2 = xmlPullParser1;
                    goto label_76;
                }
                else {
                    xmlPullParser2 = xmlPullParser1;
                    s10 = T.resolve(s9, d.r(xmlPullParser1, "BaseURL"));
                    arrayList1 = arrayList0;
                    s11 = s1;
                    z1 = true;
                    goto label_768;
                }
                goto label_45;
            }
            else {
            label_45:
                if(Z.isStartTag(xmlPullParser1, "ProgramInformation")) {
                    String s12 = xmlPullParser1.getAttributeValue(s1, "moreInformationURL");
                    String s13 = xmlPullParser1.getAttributeValue(s1, "lang");
                    String s14 = s1;
                    String s15 = s14;
                    String s16 = s15;
                    do {
                        xmlPullParser0.next();
                        if(Z.isStartTag(xmlPullParser1, "Title")) {
                            s14 = xmlPullParser0.nextText();
                        }
                        else if(Z.isStartTag(xmlPullParser1, "Source")) {
                            s15 = xmlPullParser0.nextText();
                        }
                        else if(Z.isStartTag(xmlPullParser1, "Copyright")) {
                            s16 = xmlPullParser0.nextText();
                        }
                        else {
                            d.maybeSkipTag(xmlPullParser0);
                        }
                    }
                    while(!Z.isEndTag(xmlPullParser1, "ProgramInformation"));
                    xmlPullParser2 = xmlPullParser1;
                    h0 = new h(s14, s15, s16, (s12 == null ? s1 : s12), (s13 == null ? s1 : s13));
                    goto label_76;
                }
                else if(Z.isStartTag(xmlPullParser1, "UTCTiming")) {
                    s10 = s9;
                    u0 = new u(xmlPullParser1.getAttributeValue(s1, "schemeIdUri"), xmlPullParser1.getAttributeValue(s1, "value"));
                    arrayList1 = arrayList0;
                    s11 = s1;
                    xmlPullParser2 = xmlPullParser1;
                }
                else if(Z.isStartTag(xmlPullParser1, "Location")) {
                    xmlPullParser2 = xmlPullParser1;
                    uri0 = Uri.parse(xmlPullParser0.nextText());
                label_76:
                    s10 = s9;
                    arrayList1 = arrayList0;
                    s11 = s1;
                }
                else if(!Z.isStartTag(xmlPullParser1, "Period") || z2) {
                    xmlPullParser2 = xmlPullParser1;
                    s10 = s9;
                    arrayList1 = arrayList0;
                    s11 = s1;
                    d.maybeSkipTag(xmlPullParser0);
                }
                else {
                    String s17 = xmlPullParser1.getAttributeValue(s1, "id");
                    String s18 = xmlPullParser1.getAttributeValue(s1, "start");
                    long v8 = s18 == null ? v7 : Y.parseXsDuration(s18);
                    String s19 = xmlPullParser1.getAttributeValue(s1, "duration");
                    long v9 = s19 == null ? 0x8000000000000001L : Y.parseXsDuration(s19);
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    s10 = s9;
                    boolean z3 = false;
                    q q0 = null;
                    e e0 = null;
                    while(true) {
                        xmlPullParser0.next();
                        if(!Z.isStartTag(xmlPullParser1, "BaseURL")) {
                            s20 = s9;
                            if(Z.isStartTag(xmlPullParser1, "AdaptationSet")) {
                                int v11 = d.i(xmlPullParser1, "id", -1);
                                int v12 = d.e(xmlPullParser0);
                                arrayList5 = arrayList0;
                                String s21 = xmlPullParser1.getAttributeValue(null, "mimeType");
                                String s22 = xmlPullParser1.getAttributeValue(null, "codecs");
                                int v13 = d.i(xmlPullParser1, "width", -1);
                                int v14 = d.i(xmlPullParser1, "height", -1);
                                float f = d.h(xmlPullParser1, -1.0f);
                                int v15 = d.i(xmlPullParser1, "audioSamplingRate", -1);
                                String s23 = xmlPullParser1.getAttributeValue(null, "lang");
                                String s24 = xmlPullParser1.getAttributeValue(null, "label");
                                ArrayList arrayList7 = new ArrayList();
                                String s25 = s24;
                                ArrayList arrayList8 = new ArrayList();
                                ArrayList arrayList9 = new ArrayList();
                                ArrayList arrayList10 = new ArrayList();
                                ArrayList arrayList11 = new ArrayList();
                                int v16 = v15;
                                ArrayList arrayList12 = new ArrayList();
                                float f1 = f;
                                ArrayList arrayList13 = new ArrayList();
                                int v17 = v14;
                                q q1 = q0;
                                String s26 = s20;
                                int v18 = v12;
                                String s27 = s23;
                                int v19 = -1;
                                boolean z4 = false;
                                String s28 = null;
                                while(true) {
                                    xmlPullParser0.next();
                                    if(Z.isStartTag(xmlPullParser1, "BaseURL")) {
                                        if(z4) {
                                            s30 = s27;
                                            arrayList14 = arrayList10;
                                            v20 = v18;
                                            v23 = v13;
                                            arrayList15 = arrayList11;
                                            s29 = s26;
                                            arrayList16 = arrayList12;
                                            arrayList17 = arrayList7;
                                            arrayList18 = arrayList8;
                                            v21 = v16;
                                            arrayList19 = arrayList13;
                                            v22 = v17;
                                            xmlPullParser2 = xmlPullParser1;
                                            arrayList20 = arrayList9;
                                            goto label_255;
                                        }
                                        else {
                                            arrayList14 = arrayList10;
                                            v20 = v18;
                                            arrayList15 = arrayList11;
                                            s29 = T.resolve(s26, d.r(xmlPullParser1, "BaseURL"));
                                            arrayList16 = arrayList12;
                                            arrayList17 = arrayList7;
                                            arrayList18 = arrayList8;
                                            v21 = v16;
                                            v22 = v17;
                                            v23 = v13;
                                            z4 = true;
                                            goto label_222;
                                        }
                                        goto label_173;
                                    }
                                    else {
                                    label_173:
                                        if(Z.isStartTag(xmlPullParser1, "ContentProtection")) {
                                            Pair pair0 = d.d(xmlPullParser0);
                                            s29 = s26;
                                            Object object0 = pair0.first;
                                            if(object0 != null) {
                                                s28 = (String)object0;
                                            }
                                            Object object1 = pair0.second;
                                            if(object1 != null) {
                                                arrayList7.add(object1);
                                            }
                                            arrayList14 = arrayList10;
                                            v20 = v18;
                                            goto label_215;
                                        }
                                        else {
                                            s29 = s26;
                                            if(Z.isStartTag(xmlPullParser1, "ContentComponent")) {
                                                String s31 = xmlPullParser1.getAttributeValue(null, "lang");
                                                if(s27 == null) {
                                                    s27 = s31;
                                                }
                                                else if(s31 != null) {
                                                    a.checkState(s27.equals(s31));
                                                }
                                                int v24 = d.e(xmlPullParser0);
                                                if(v18 == -1) {
                                                    v18 = v24;
                                                }
                                                else if(v24 != -1) {
                                                    a.checkState(v18 == v24);
                                                }
                                                arrayList14 = arrayList10;
                                                v20 = v18;
                                                goto label_215;
                                            }
                                            else if(Z.isStartTag(xmlPullParser1, "Role")) {
                                                arrayList10.add(d.g(xmlPullParser1, "Role"));
                                                s30 = s27;
                                                arrayList14 = arrayList10;
                                                v20 = v18;
                                                arrayList15 = arrayList11;
                                                arrayList16 = arrayList12;
                                                arrayList17 = arrayList7;
                                                goto label_248;
                                            }
                                            else if(Z.isStartTag(xmlPullParser1, "AudioChannelConfiguration")) {
                                                arrayList14 = arrayList10;
                                                v20 = v18;
                                                v19 = d.c(xmlPullParser0);
                                            label_215:
                                                arrayList15 = arrayList11;
                                                arrayList16 = arrayList12;
                                                arrayList17 = arrayList7;
                                                arrayList18 = arrayList8;
                                                v21 = v16;
                                                v22 = v17;
                                                v23 = v13;
                                            label_222:
                                                xmlPullParser2 = xmlPullParser1;
                                                arrayList20 = arrayList9;
                                                s32 = s25;
                                                arrayList19 = arrayList13;
                                                v25 = v9;
                                                goto label_577;
                                            }
                                            else if(Z.isStartTag(xmlPullParser1, "Accessibility")) {
                                                arrayList9.add(d.g(xmlPullParser1, "Accessibility"));
                                                goto label_233;
                                            }
                                            else if(Z.isStartTag(xmlPullParser1, "EssentialProperty")) {
                                                arrayList11.add(d.g(xmlPullParser1, "EssentialProperty"));
                                            label_233:
                                                s30 = s27;
                                                arrayList14 = arrayList10;
                                                v20 = v18;
                                                arrayList15 = arrayList11;
                                                arrayList16 = arrayList12;
                                                arrayList17 = arrayList7;
                                                goto label_248;
                                            }
                                            else {
                                                arrayList17 = arrayList7;
                                                if(Z.isStartTag(xmlPullParser1, "SupplementalProperty")) {
                                                    arrayList12.add(d.g(xmlPullParser1, "SupplementalProperty"));
                                                    s30 = s27;
                                                    arrayList14 = arrayList10;
                                                    v20 = v18;
                                                    arrayList15 = arrayList11;
                                                    arrayList16 = arrayList12;
                                                label_248:
                                                    arrayList18 = arrayList8;
                                                    v21 = v16;
                                                    v22 = v17;
                                                    v23 = v13;
                                                    xmlPullParser2 = xmlPullParser1;
                                                    arrayList20 = arrayList9;
                                                    arrayList19 = arrayList13;
                                                label_255:
                                                    v25 = v9;
                                                }
                                                else {
                                                    s30 = s27;
                                                    if(Z.isStartTag(xmlPullParser1, "Representation")) {
                                                        ArrayList arrayList21 = arrayList9;
                                                        String s33 = xmlPullParser1.getAttributeValue(null, "id");
                                                        int v26 = d.i(xmlPullParser1, "bandwidth", -1);
                                                        String s34 = xmlPullParser1.getAttributeValue(null, "mimeType");
                                                        if(s34 == null) {
                                                            s34 = s21;
                                                        }
                                                        String s35 = xmlPullParser1.getAttributeValue(null, "codecs");
                                                        String s36 = s35 == null ? s22 : s35;
                                                        int v27 = d.i(xmlPullParser1, "width", v13);
                                                        v23 = v13;
                                                        int v28 = d.i(xmlPullParser1, "height", v17);
                                                        float f2 = d.h(xmlPullParser1, f1);
                                                        v22 = v17;
                                                        int v29 = d.i(xmlPullParser1, "audioSamplingRate", v16);
                                                        ArrayList arrayList22 = new ArrayList();
                                                        v21 = v16;
                                                        ArrayList arrayList23 = new ArrayList();
                                                        ArrayList arrayList24 = new ArrayList(arrayList11);
                                                        arrayList15 = arrayList11;
                                                        ArrayList arrayList25 = new ArrayList(arrayList12);
                                                        ArrayList arrayList26 = arrayList10;
                                                        int v30 = v19;
                                                        q q2 = q1;
                                                        String s37 = s29;
                                                        boolean z5 = false;
                                                        String s38 = null;
                                                        while(true) {
                                                            xmlPullParser0.next();
                                                            if(Z.isStartTag(xmlPullParser1, "BaseURL")) {
                                                                s39 = s36;
                                                                if(z5) {
                                                                    s41 = s37;
                                                                    v31 = v9;
                                                                    goto label_341;
                                                                }
                                                                else {
                                                                    s40 = s38;
                                                                    z5 = true;
                                                                    s41 = T.resolve(s37, d.r(xmlPullParser1, "BaseURL"));
                                                                    v31 = v9;
                                                                    v32 = v30;
                                                                    q3 = q2;
                                                                    goto label_344;
                                                                }
                                                                goto label_298;
                                                            }
                                                            else {
                                                            label_298:
                                                                s39 = s36;
                                                                if(Z.isStartTag(xmlPullParser1, "AudioChannelConfiguration")) {
                                                                    s40 = s38;
                                                                    s41 = s37;
                                                                    v32 = d.c(xmlPullParser0);
                                                                    v31 = v9;
                                                                    q3 = q2;
                                                                    goto label_344;
                                                                }
                                                                else if(Z.isStartTag(xmlPullParser1, "SegmentBase")) {
                                                                    s41 = s37;
                                                                    s40 = s38;
                                                                    v31 = v9;
                                                                    v32 = v30;
                                                                    q3 = d.n(xmlPullParser1, q2);
                                                                    goto label_344;
                                                                }
                                                                else {
                                                                    s41 = s37;
                                                                    if(Z.isStartTag(xmlPullParser1, "SegmentList")) {
                                                                        v31 = v9;
                                                                        q2 = d.o(xmlPullParser1, ((n)q2), v31);
                                                                    }
                                                                    else {
                                                                        v31 = v9;
                                                                        if(Z.isStartTag(xmlPullParser1, "SegmentTemplate")) {
                                                                            q2 = d.p(xmlPullParser1, ((o)q2), arrayList12, v31);
                                                                        }
                                                                        else if(Z.isStartTag(xmlPullParser1, "ContentProtection")) {
                                                                            Pair pair1 = d.d(xmlPullParser0);
                                                                            Object object2 = pair1.first;
                                                                            if(object2 != null) {
                                                                                s38 = (String)object2;
                                                                            }
                                                                            Object object3 = pair1.second;
                                                                            if(object3 != null) {
                                                                                arrayList22.add(object3);
                                                                            }
                                                                        }
                                                                        else if(Z.isStartTag(xmlPullParser1, "InbandEventStream")) {
                                                                            arrayList23.add(d.g(xmlPullParser1, "InbandEventStream"));
                                                                        }
                                                                        else if(Z.isStartTag(xmlPullParser1, "EssentialProperty")) {
                                                                            arrayList24.add(d.g(xmlPullParser1, "EssentialProperty"));
                                                                        }
                                                                        else if(Z.isStartTag(xmlPullParser1, "SupplementalProperty")) {
                                                                            arrayList25.add(d.g(xmlPullParser1, "SupplementalProperty"));
                                                                        }
                                                                        else {
                                                                            d.maybeSkipTag(xmlPullParser0);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        label_341:
                                                            s40 = s38;
                                                            q3 = q2;
                                                            v32 = v30;
                                                        label_344:
                                                            if(Z.isEndTag(xmlPullParser1, "Representation")) {
                                                                break;
                                                            }
                                                            xmlPullParser1 = xmlPullParser0;
                                                            s38 = s40;
                                                            q2 = q3;
                                                            v30 = v32;
                                                            v9 = v31;
                                                            s36 = s39;
                                                            s37 = s41;
                                                        }
                                                        if(z.isAudio(s34)) {
                                                            s42 = z.getAudioMediaMimeType(s39);
                                                            goto label_358;
                                                        }
                                                        else if(z.isVideo(s34)) {
                                                            s42 = z.getVideoMediaMimeType(s39);
                                                        label_358:
                                                            s43 = s39;
                                                        }
                                                        else if(d.b(s34)) {
                                                            s42 = s34;
                                                            s43 = s39;
                                                        }
                                                        else {
                                                            if(!"application/mp4".equals(s34)) {
                                                                s43 = s39;
                                                                if("application/x-rawcc".equals(s34) && s43 != null) {
                                                                    if(s43.contains("cea708")) {
                                                                        s42 = "application/cea-708";
                                                                        goto label_384;
                                                                    }
                                                                    else if(s43.contains("eia608") || s43.contains("cea608")) {
                                                                        s42 = "application/cea-608";
                                                                        goto label_384;
                                                                    }
                                                                }
                                                            }
                                                            else if(s39 != null) {
                                                                s43 = s39;
                                                                if(s43.startsWith("stpp")) {
                                                                    s42 = "application/ttml+xml";
                                                                    goto label_384;
                                                                }
                                                                else if(s43.startsWith("wvtt")) {
                                                                    s42 = "application/x-mp4-vtt";
                                                                    goto label_384;
                                                                }
                                                            }
                                                            else {
                                                                s43 = null;
                                                            }
                                                            s42 = null;
                                                        }
                                                    label_384:
                                                        int v33 = 0;
                                                        while(true) {
                                                            if(v33 < arrayList26.size()) {
                                                                arrayList27 = arrayList26;
                                                                e e1 = (e)arrayList27.get(v33);
                                                                if(!"urn:mpeg:dash:role:2011".equalsIgnoreCase(e1.schemeIdUri) || !"main".equals(e1.value)) {
                                                                    ++v33;
                                                                    arrayList26 = arrayList27;
                                                                    continue;
                                                                }
                                                                else {
                                                                    v34 = 1;
                                                                    break;
                                                                }
                                                            }
                                                            arrayList27 = arrayList26;
                                                            v34 = 0;
                                                            break;
                                                        }
                                                        int v36 = 0;
                                                        for(int v35 = 0; v35 < arrayList27.size(); ++v35) {
                                                            e e2 = (e)arrayList27.get(v35);
                                                            if("urn:mpeg:dash:role:2011".equalsIgnoreCase(e2.schemeIdUri)) {
                                                                v36 |= d.f(e2.value);
                                                            }
                                                        }
                                                        arrayList14 = arrayList27;
                                                        int v37 = 0;
                                                        int v38 = 0;
                                                        for(String s44 = "urn:mpeg:dash:role:2011"; v37 < arrayList21.size(); s44 = s45) {
                                                            e e3 = (e)arrayList21.get(v37);
                                                            if(s44.equalsIgnoreCase(e3.schemeIdUri)) {
                                                                v38 |= d.f(e3.value);
                                                                s45 = s44;
                                                            }
                                                            else {
                                                                s45 = s44;
                                                                if("urn:tva:metadata:cs:AudioPurposeCS:2007".equalsIgnoreCase(e3.schemeIdUri)) {
                                                                    String s46 = e3.value;
                                                                    if(s46 == null) {
                                                                        v39 = 0;
                                                                    }
                                                                    else {
                                                                        switch(s46) {
                                                                            case "1": {
                                                                                v39 = 0x200;
                                                                                break;
                                                                            }
                                                                            case "2": {
                                                                                v39 = 0x800;
                                                                                break;
                                                                            }
                                                                            case "3": {
                                                                                v39 = 4;
                                                                                break;
                                                                            }
                                                                            case "4": {
                                                                                v39 = 8;
                                                                                break;
                                                                            }
                                                                            case "6": {
                                                                                v39 = 1;
                                                                            }
                                                                        }
                                                                    }
                                                                    v38 |= v39;
                                                                }
                                                            }
                                                            ++v37;
                                                        }
                                                        String s47 = "audio/eac3";
                                                        arrayList20 = arrayList21;
                                                        int v40 = v36 | v38 | d.m(arrayList24) | d.m(arrayList25);
                                                        if(s42 == null) {
                                                        label_497:
                                                            s50 = null;
                                                        }
                                                        else {
                                                            if("audio/eac3".equals(s42)) {
                                                                for(int v41 = 0; v41 < arrayList25.size(); ++v41) {
                                                                    e e4 = (e)arrayList25.get(v41);
                                                                    if("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(e4.schemeIdUri) && "JOC".equals(e4.value) || "tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(e4.schemeIdUri) && "ec+3".equals(e4.value)) {
                                                                        s47 = "audio/eac3-joc";
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                            else {
                                                                s47 = s42;
                                                            }
                                                            int v42 = -1;
                                                            if(z.isVideo(s47)) {
                                                                format0 = Format.createVideoContainerFormat(s33, null, s34, s47, s43, null, v26, v27, v28, f2, null, v34, v40);
                                                                goto label_499;
                                                            }
                                                            else if(z.isAudio(s47)) {
                                                                format0 = Format.createAudioContainerFormat(s33, null, s34, s47, s43, null, v26, v32, v29, null, v34, v40, s30);
                                                                goto label_499;
                                                            }
                                                            else if(d.b(s47)) {
                                                                if("application/cea-608".equals(s47)) {
                                                                    for(int v43 = 0; v43 < arrayList20.size(); ++v43) {
                                                                        e e5 = (e)arrayList20.get(v43);
                                                                        if("urn:scte:dash:cc:cea-608:2015".equals(e5.schemeIdUri)) {
                                                                            String s48 = e5.value;
                                                                            if(s48 != null) {
                                                                                Matcher matcher0 = d.c.matcher(s48);
                                                                                if(matcher0.matches()) {
                                                                                    v42 = Integer.parseInt(matcher0.group(1));
                                                                                    break;
                                                                                }
                                                                                else {
                                                                                    j4.v.w("MpdParser", "Unable to parse CEA-608 channel number from: " + e5.value);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    format0 = Format.createTextContainerFormat(s33, null, s34, s47, s43, v26, v34, v40, s30, v42);
                                                                }
                                                                else {
                                                                    if("application/cea-708".equals(s47)) {
                                                                        for(int v44 = 0; v44 < arrayList20.size(); ++v44) {
                                                                            e e6 = (e)arrayList20.get(v44);
                                                                            if("urn:scte:dash:cc:cea-708:2015".equals(e6.schemeIdUri)) {
                                                                                String s49 = e6.value;
                                                                                if(s49 != null) {
                                                                                    Matcher matcher1 = d.d.matcher(s49);
                                                                                    if(matcher1.matches()) {
                                                                                        v42 = Integer.parseInt(matcher1.group(1));
                                                                                        break;
                                                                                    }
                                                                                    else {
                                                                                        j4.v.w("MpdParser", "Unable to parse CEA-708 service block number from: " + e6.value);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        v45 = v42;
                                                                    }
                                                                    else {
                                                                        v45 = -1;
                                                                    }
                                                                    format0 = Format.createTextContainerFormat(s33, null, s34, s47, s43, v26, v34, v40, s30, v45);
                                                                }
                                                                goto label_499;
                                                            }
                                                            else {
                                                                s50 = s47;
                                                                goto label_498;
                                                            }
                                                            goto label_497;
                                                        }
                                                    label_498:
                                                        format0 = Format.createContainerFormat(s33, null, s34, s50, s43, v26, v34, v40, s30);
                                                    label_499:
                                                        c c0 = new c(format0, s41, (q3 == null ? new q() : q3), s40, arrayList22, arrayList23, -1L);
                                                        String s51 = c0.format.sampleMimeType;
                                                        if(TextUtils.isEmpty(s51)) {
                                                            v46 = v18;
                                                            v47 = -1;
                                                        }
                                                        else if(z.isVideo(s51)) {
                                                            v46 = v18;
                                                            v47 = 2;
                                                        }
                                                        else if(z.isAudio(s51)) {
                                                            v46 = v18;
                                                            v47 = 1;
                                                        }
                                                        else if(d.b(s51)) {
                                                            v46 = v18;
                                                            v47 = 3;
                                                        }
                                                        if(v46 == -1) {
                                                            v48 = v47;
                                                        }
                                                        else {
                                                            if(v47 != -1) {
                                                                a.checkState(v46 == v47);
                                                            }
                                                            v48 = v46;
                                                        }
                                                        arrayList19 = arrayList13;
                                                        arrayList19.add(c0);
                                                        xmlPullParser2 = xmlPullParser0;
                                                        v20 = v48;
                                                        s32 = s25;
                                                        arrayList18 = arrayList8;
                                                        s27 = s30;
                                                        arrayList16 = arrayList12;
                                                        v25 = v31;
                                                        goto label_577;
                                                    }
                                                    else {
                                                        arrayList14 = arrayList10;
                                                        arrayList15 = arrayList11;
                                                        v21 = v16;
                                                        v22 = v17;
                                                        v23 = v13;
                                                        v20 = v18;
                                                        xmlPullParser2 = xmlPullParser1;
                                                        arrayList20 = arrayList9;
                                                        arrayList19 = arrayList13;
                                                        if(Z.isStartTag(xmlPullParser2, "SegmentBase")) {
                                                            q1 = d.n(xmlPullParser2, q1);
                                                            s32 = s25;
                                                            arrayList18 = arrayList8;
                                                            s27 = s30;
                                                            arrayList16 = arrayList12;
                                                            v25 = v9;
                                                            goto label_577;
                                                        }
                                                        else if(Z.isStartTag(xmlPullParser2, "SegmentList")) {
                                                            v25 = v9;
                                                            q1 = d.o(xmlPullParser2, ((n)q1), v25);
                                                            s32 = s25;
                                                            arrayList18 = arrayList8;
                                                            s27 = s30;
                                                            arrayList16 = arrayList12;
                                                            goto label_577;
                                                        }
                                                        else {
                                                            v25 = v9;
                                                            if(Z.isStartTag(xmlPullParser2, "SegmentTemplate")) {
                                                                arrayList16 = arrayList12;
                                                                q1 = d.p(xmlPullParser2, ((o)q1), arrayList16, v25);
                                                                s32 = s25;
                                                                arrayList18 = arrayList8;
                                                                goto label_576;
                                                            }
                                                            else {
                                                                arrayList16 = arrayList12;
                                                                if(Z.isStartTag(xmlPullParser2, "InbandEventStream")) {
                                                                    arrayList18 = arrayList8;
                                                                    arrayList18.add(d.g(xmlPullParser2, "InbandEventStream"));
                                                                }
                                                                else {
                                                                    arrayList18 = arrayList8;
                                                                    if(Z.isStartTag(xmlPullParser2, "Label")) {
                                                                        s32 = d.r(xmlPullParser2, "Label");
                                                                        goto label_576;
                                                                    }
                                                                    else if(Z.isStartTag(xmlPullParser0)) {
                                                                        d.maybeSkipTag(xmlPullParser0);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    s32 = s25;
                                label_576:
                                    s27 = s30;
                                label_577:
                                    if(Z.isEndTag(xmlPullParser2, "AdaptationSet")) {
                                        break;
                                    }
                                    arrayList13 = arrayList19;
                                    xmlPullParser1 = xmlPullParser2;
                                    arrayList8 = arrayList18;
                                    arrayList9 = arrayList20;
                                    s25 = s32;
                                    s26 = s29;
                                    arrayList7 = arrayList17;
                                    v13 = v23;
                                    v16 = v21;
                                    arrayList11 = arrayList15;
                                    v9 = v25;
                                    v18 = v20;
                                    arrayList12 = arrayList16;
                                    v17 = v22;
                                    arrayList10 = arrayList14;
                                }
                                ArrayList arrayList28 = new ArrayList(arrayList19.size());
                                int v49 = 0;
                                while(v49 < arrayList19.size()) {
                                    c c1 = (c)arrayList19.get(v49);
                                    Format format1 = s32 == null ? c1.format : c1.format.copyWithLabel(s32);
                                    String s52 = c1.drmSchemeType == null ? s28 : c1.drmSchemeType;
                                    ArrayList arrayList29 = c1.drmSchemeDatas;
                                    arrayList29.addAll(arrayList17);
                                    if(arrayList29.isEmpty()) {
                                        arrayList30 = arrayList19;
                                        v52 = v25;
                                        s53 = s32;
                                    }
                                    else {
                                        arrayList30 = arrayList19;
                                        for(int v50 = arrayList29.size() - 1; v50 >= 0; --v50) {
                                            SchemeData drmInitData$SchemeData0 = (SchemeData)arrayList29.get(v50);
                                            if(!drmInitData$SchemeData0.hasData()) {
                                                for(int v51 = 0; v51 < arrayList29.size(); ++v51) {
                                                    if(((SchemeData)arrayList29.get(v51)).canReplace(drmInitData$SchemeData0)) {
                                                        arrayList29.remove(v50);
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        v52 = v25;
                                        s53 = s32;
                                        format1 = format1.copyWithDrmInitData(new DrmInitData(s52, arrayList29));
                                    }
                                    c1.inbandEventStreams.addAll(arrayList18);
                                    arrayList28.add(l.newInstance(c1.revisionId, format1, c1.baseUrl, c1.segmentBase, c1.inbandEventStreams));
                                    ++v49;
                                    s32 = s53;
                                    arrayList19 = arrayList30;
                                    v25 = v52;
                                }
                                arrayList2.add(new U3.a(v11, v20, arrayList28, arrayList20, arrayList15, arrayList16));
                                arrayList6 = arrayList2;
                                arrayList4 = arrayList3;
                                v10 = v25;
                                s11 = null;
                            }
                            else {
                                arrayList5 = arrayList0;
                                xmlPullParser2 = xmlPullParser1;
                                if(Z.isStartTag(xmlPullParser2, "EventStream")) {
                                    String s54 = xmlPullParser2.getAttributeValue(null, "schemeIdUri");
                                    String s55 = s54 == null ? "" : s54;
                                    String s56 = xmlPullParser2.getAttributeValue(null, "value");
                                    String s57 = s56 == null ? "" : s56;
                                    long v53 = d.j(xmlPullParser2, "timescale", 1L);
                                    ArrayList arrayList31 = new ArrayList();
                                    ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream(0x200);
                                    while(true) {
                                        xmlPullParser0.next();
                                        if(Z.isStartTag(xmlPullParser2, "Event")) {
                                            long v54 = d.j(xmlPullParser2, "id", 0L);
                                            arrayList6 = arrayList2;
                                            long v55 = d.j(xmlPullParser2, "duration", 0x8000000000000001L);
                                            long v56 = d.j(xmlPullParser2, "presentationTime", 0L);
                                            long v57 = Y.scaleLargeTimestamp(v55, 1000L, v53);
                                            long v58 = Y.scaleLargeTimestamp(v56, 1000000L, v53);
                                            String s58 = xmlPullParser2.getAttributeValue(null, "messageData");
                                            if(s58 == null) {
                                                s58 = null;
                                            }
                                            byteArrayOutputStream0.reset();
                                            XmlSerializer xmlSerializer0 = Xml.newSerializer();
                                            xmlSerializer0.setOutput(byteArrayOutputStream0, "UTF-8");
                                            xmlPullParser0.nextToken();
                                            while(!Z.isEndTag(xmlPullParser2, "Event")) {
                                                switch(xmlPullParser0.getEventType()) {
                                                    case 0: {
                                                        xmlSerializer0.startDocument(null, Boolean.FALSE);
                                                        break;
                                                    }
                                                    case 1: {
                                                        xmlSerializer0.endDocument();
                                                        break;
                                                    }
                                                    case 2: {
                                                        xmlSerializer0.startTag(xmlPullParser0.getNamespace(), xmlPullParser0.getName());
                                                        for(int v59 = 0; v59 < xmlPullParser0.getAttributeCount(); ++v59) {
                                                            xmlSerializer0.attribute(xmlPullParser2.getAttributeNamespace(v59), xmlPullParser2.getAttributeName(v59), xmlPullParser2.getAttributeValue(v59));
                                                        }
                                                        break;
                                                    }
                                                    case 3: {
                                                        xmlSerializer0.endTag(xmlPullParser0.getNamespace(), xmlPullParser0.getName());
                                                        break;
                                                    }
                                                    case 4: {
                                                        xmlSerializer0.text(xmlPullParser0.getText());
                                                        break;
                                                    }
                                                    case 5: {
                                                        xmlSerializer0.cdsect(xmlPullParser0.getText());
                                                        break;
                                                    }
                                                    case 6: {
                                                        xmlSerializer0.entityRef(xmlPullParser0.getText());
                                                        break;
                                                    }
                                                    case 7: {
                                                        xmlSerializer0.ignorableWhitespace(xmlPullParser0.getText());
                                                        break;
                                                    }
                                                    case 8: {
                                                        xmlSerializer0.processingInstruction(xmlPullParser0.getText());
                                                        break;
                                                    }
                                                    case 9: {
                                                        xmlSerializer0.comment(xmlPullParser0.getText());
                                                        break;
                                                    }
                                                    case 10: {
                                                        xmlSerializer0.docdecl(xmlPullParser0.getText());
                                                    }
                                                }
                                                xmlPullParser0.nextToken();
                                            }
                                            xmlSerializer0.flush();
                                            byte[] arr_b = byteArrayOutputStream0.toByteArray();
                                            Long long0 = v58;
                                            if(s58 != null) {
                                                arr_b = Y.getUtf8Bytes(s58);
                                            }
                                            arrayList31.add(Pair.create(long0, new EventMessage(s55, s57, v57, v54, arr_b)));
                                        }
                                        else {
                                            arrayList6 = arrayList2;
                                            d.maybeSkipTag(xmlPullParser0);
                                        }
                                        if(Z.isEndTag(xmlPullParser2, "EventStream")) {
                                            break;
                                        }
                                        arrayList2 = arrayList6;
                                    }
                                    long[] arr_v = new long[arrayList31.size()];
                                    EventMessage[] arr_eventMessage = new EventMessage[arrayList31.size()];
                                    for(int v60 = 0; v60 < arrayList31.size(); ++v60) {
                                        Pair pair2 = (Pair)arrayList31.get(v60);
                                        arr_v[v60] = (long)(((Long)pair2.first));
                                        arr_eventMessage[v60] = (EventMessage)pair2.second;
                                    }
                                    arrayList4 = arrayList3;
                                    arrayList4.add(new f(s55, s57, v53, arr_v, arr_eventMessage));
                                    v10 = v9;
                                    s11 = null;
                                }
                                else {
                                    s11 = null;
                                    arrayList6 = arrayList2;
                                    arrayList4 = arrayList3;
                                    if(Z.isStartTag(xmlPullParser2, "SegmentBase")) {
                                        q0 = d.n(xmlPullParser2, null);
                                        v10 = v9;
                                    }
                                    else if(Z.isStartTag(xmlPullParser2, "SegmentList")) {
                                        v10 = v9;
                                        q0 = d.o(xmlPullParser2, null, v10);
                                    }
                                    else {
                                        v10 = v9;
                                        if(Z.isStartTag(xmlPullParser2, "SegmentTemplate")) {
                                            q0 = d.p(xmlPullParser2, null, Collections.emptyList(), v10);
                                        }
                                        else if(Z.isStartTag(xmlPullParser2, "AssetIdentifier")) {
                                            e0 = d.g(xmlPullParser2, "AssetIdentifier");
                                        }
                                        else {
                                            d.maybeSkipTag(xmlPullParser0);
                                        }
                                    }
                                }
                            }
                        }
                        else if(z3) {
                            s20 = s9;
                            arrayList4 = arrayList3;
                            arrayList5 = arrayList0;
                            arrayList6 = arrayList2;
                            v10 = v9;
                            s11 = null;
                            xmlPullParser2 = xmlPullParser1;
                        }
                        else {
                            s20 = T.resolve(s9, d.r(xmlPullParser1, "BaseURL"));
                            arrayList4 = arrayList3;
                            arrayList5 = arrayList0;
                            arrayList6 = arrayList2;
                            v10 = v9;
                            z3 = true;
                            xmlPullParser2 = xmlPullParser1;
                            s11 = null;
                        }
                        if(Z.isEndTag(xmlPullParser2, "Period")) {
                            break;
                        }
                        xmlPullParser1 = xmlPullParser2;
                        v9 = v10;
                        arrayList3 = arrayList4;
                        arrayList2 = arrayList6;
                        s9 = s20;
                        arrayList0 = arrayList5;
                    }
                    Pair pair3 = Pair.create(new g(s17, v8, arrayList6, arrayList4, e0), v10);
                    g g0 = (g)pair3.first;
                    if(g0.startMs == 0x8000000000000001L) {
                        if(!z) {
                            throw new ParserException("Unable to determine start of period " + arrayList5.size());
                        }
                        z2 = true;
                        arrayList1 = arrayList5;
                    }
                    else {
                        long v61 = (long)(((Long)pair3.second));
                        if(v61 == 0x8000000000000001L) {
                            arrayList1 = arrayList5;
                            v7 = 0x8000000000000001L;
                        }
                        else {
                            v7 = g0.startMs + v61;
                            arrayList1 = arrayList5;
                        }
                        arrayList1.add(g0);
                    }
                }
            }
        label_768:
            if(Z.isEndTag(xmlPullParser2, "MPD")) {
                if(v1 != 0x8000000000000001L) {
                    v62 = v1;
                }
                else if(v7 != 0x8000000000000001L) {
                    v62 = v7;
                }
                else {
                    if(!z) {
                        throw new ParserException("Unable to determine duration of static manifest.");
                    }
                    v62 = 0x8000000000000001L;
                }
                if(arrayList1.isEmpty()) {
                    throw new ParserException("No periods found.");
                }
                return new b(v, v62, v2, z, v3, v4, v5, v6, h0, u0, uri0, arrayList1);
            }
            s1 = s11;
            xmlPullParser1 = xmlPullParser2;
            arrayList0 = arrayList1;
            s9 = s10;
        }
    }

    public static i l(XmlPullParser xmlPullParser0, String s, String s1) {
        String s2 = xmlPullParser0.getAttributeValue(null, s);
        String s3 = xmlPullParser0.getAttributeValue(null, s1);
        if(s3 != null) {
            String[] arr_s = s3.split("-");
            long v = Long.parseLong(arr_s[0]);
            return arr_s.length == 2 ? new i(s2, v, Long.parseLong(arr_s[1]) - v + 1L) : new i(s2, v, -1L);
        }
        return new i(s2, 0L, -1L);
    }

    public static int m(ArrayList arrayList0) {
        int v1 = 0;
        for(int v = 0; v < arrayList0.size(); ++v) {
            if("http://dashif.org/guidelines/trickmode".equalsIgnoreCase(((e)arrayList0.get(v)).schemeIdUri)) {
                v1 = 0x4000;
            }
        }
        return v1;
    }

    public static void maybeSkipTag(XmlPullParser xmlPullParser0) {
        if(!Z.isStartTag(xmlPullParser0)) {
            return;
        }
        int v = 1;
        while(v != 0) {
            xmlPullParser0.next();
            if(Z.isStartTag(xmlPullParser0)) {
                ++v;
            }
            else if(Z.isEndTag(xmlPullParser0)) {
                --v;
            }
        }
    }

    public static q n(XmlPullParser xmlPullParser0, q q0) {
        long v6;
        long v5;
        long v = d.j(xmlPullParser0, "timescale", (q0 == null ? 1L : q0.b));
        long v1 = 0L;
        long v2 = d.j(xmlPullParser0, "presentationTimeOffset", (q0 == null ? 0L : q0.c));
        long v3 = q0 == null ? 0L : q0.d;
        if(q0 != null) {
            v1 = q0.e;
        }
        i i0 = null;
        String s = xmlPullParser0.getAttributeValue(null, "indexRange");
        if(s == null) {
            v5 = v1;
            v6 = v3;
        }
        else {
            String[] arr_s = s.split("-");
            long v4 = Long.parseLong(arr_s[0]);
            v5 = Long.parseLong(arr_s[1]) - v4 + 1L;
            v6 = v4;
        }
        if(q0 != null) {
            i0 = q0.a;
        }
        do {
            xmlPullParser0.next();
            if(Z.isStartTag(xmlPullParser0, "Initialization")) {
                i0 = d.l(xmlPullParser0, "sourceURL", "range");
            }
            else {
                d.maybeSkipTag(xmlPullParser0);
            }
        }
        while(!Z.isEndTag(xmlPullParser0, "SegmentBase"));
        return new q(i0, v, v2, v6, v5);
    }

    public static n o(XmlPullParser xmlPullParser0, n n0, long v) {
        long v1 = 1L;
        long v2 = d.j(xmlPullParser0, "timescale", (n0 == null ? 1L : n0.b));
        long v3 = d.j(xmlPullParser0, "presentationTimeOffset", (n0 == null ? 0L : n0.c));
        long v4 = d.j(xmlPullParser0, "duration", (n0 == null ? 0x8000000000000001L : n0.e));
        if(n0 != null) {
            v1 = n0.d;
        }
        long v5 = d.j(xmlPullParser0, "startNumber", v1);
        List list0 = null;
        i i0 = null;
        List list1 = null;
        do {
            xmlPullParser0.next();
            if(Z.isStartTag(xmlPullParser0, "Initialization")) {
                i0 = d.l(xmlPullParser0, "sourceURL", "range");
            }
            else if(Z.isStartTag(xmlPullParser0, "SegmentTimeline")) {
                list1 = d.q(xmlPullParser0, v2, v);
            }
            else if(Z.isStartTag(xmlPullParser0, "SegmentURL")) {
                if(list0 == null) {
                    list0 = new ArrayList();
                }
                list0.add(d.l(xmlPullParser0, "media", "mediaRange"));
            }
            else {
                d.maybeSkipTag(xmlPullParser0);
            }
        }
        while(!Z.isEndTag(xmlPullParser0, "SegmentList"));
        if(n0 != null) {
            if(i0 == null) {
                i0 = n0.a;
            }
            if(list1 == null) {
                list1 = n0.f;
            }
            if(list0 == null) {
                list0 = n0.g;
            }
        }
        return new n(i0, v2, v3, v5, v4, list1, list0);
    }

    public static o p(XmlPullParser xmlPullParser0, o o0, List list0, long v) {
        long v7;
        long v1 = 1L;
        long v2 = d.j(xmlPullParser0, "timescale", (o0 == null ? 1L : o0.b));
        long v3 = d.j(xmlPullParser0, "presentationTimeOffset", (o0 == null ? 0L : o0.c));
        long v4 = d.j(xmlPullParser0, "duration", (o0 == null ? 0x8000000000000001L : o0.e));
        if(o0 != null) {
            v1 = o0.d;
        }
        long v5 = d.j(xmlPullParser0, "startNumber", v1);
        for(int v6 = 0; true; ++v6) {
            v7 = -1L;
            if(v6 >= list0.size()) {
                break;
            }
            e e0 = (e)list0.get(v6);
            if("http://dashif.org/guidelines/last-segment-number".equalsIgnoreCase(e0.schemeIdUri)) {
                v7 = Long.parseLong(e0.value);
                break;
            }
        }
        i i0 = null;
        t t0 = o0 == null ? null : o0.h;
        String s = xmlPullParser0.getAttributeValue(null, "media");
        if(s != null) {
            t0 = t.compile(s);
        }
        t t1 = o0 == null ? null : o0.g;
        String s1 = xmlPullParser0.getAttributeValue(null, "initialization");
        if(s1 != null) {
            t1 = t.compile(s1);
        }
        List list1 = null;
        do {
            xmlPullParser0.next();
            if(Z.isStartTag(xmlPullParser0, "Initialization")) {
                i0 = d.l(xmlPullParser0, "sourceURL", "range");
            }
            else if(Z.isStartTag(xmlPullParser0, "SegmentTimeline")) {
                list1 = d.q(xmlPullParser0, v2, v);
            }
            else {
                d.maybeSkipTag(xmlPullParser0);
            }
        }
        while(!Z.isEndTag(xmlPullParser0, "SegmentTemplate"));
        if(o0 != null) {
            if(i0 == null) {
                i0 = o0.a;
            }
            if(list1 == null) {
                list1 = o0.f;
            }
        }
        return new o(i0, v2, v3, v5, v7, v4, list1, t1, t0);
    }

    public b parse(Uri uri0, InputStream inputStream0) {
        try {
            XmlPullParser xmlPullParser0 = this.a.newPullParser();
            xmlPullParser0.setInput(inputStream0, null);
            if(xmlPullParser0.next() != 2 || !"MPD".equals(xmlPullParser0.getName())) {
                throw new ParserException("inputStream does not contain a valid media presentation description");
            }
            return d.k(xmlPullParser0, uri0.toString());
        }
        catch(XmlPullParserException xmlPullParserException0) {
        }
        throw new ParserException(xmlPullParserException0);
    }

    @Override  // h4.J
    public Object parse(Uri uri0, InputStream inputStream0) {
        return this.parse(uri0, inputStream0);
    }

    public static ArrayList q(XmlPullParser xmlPullParser0, long v, long v1) {
        ArrayList arrayList0 = new ArrayList();
        long v2 = 0L;
        long v3 = 0x8000000000000001L;
        boolean z = false;
        int v4 = 0;
        do {
            xmlPullParser0.next();
            if(Z.isStartTag(xmlPullParser0, "S")) {
                long v5 = d.j(xmlPullParser0, "t", 0x8000000000000001L);
                if(z) {
                    v2 = d.a(arrayList0, v2, v3, v4, v5);
                }
                if(v5 == 0x8000000000000001L) {
                    v5 = v2;
                }
                long v6 = d.j(xmlPullParser0, "d", 0x8000000000000001L);
                v4 = d.i(xmlPullParser0, "r", 0);
                z = true;
                v3 = v6;
                v2 = v5;
            }
            else {
                d.maybeSkipTag(xmlPullParser0);
            }
        }
        while(!Z.isEndTag(xmlPullParser0, "SegmentTimeline"));
        if(z) {
            d.a(arrayList0, v2, v3, v4, Y.scaleLargeTimestamp(v1, v, 1000L));
        }
        return arrayList0;
    }

    public static String r(XmlPullParser xmlPullParser0, String s) {
        String s1 = "";
        do {
            xmlPullParser0.next();
            if(xmlPullParser0.getEventType() == 4) {
                s1 = xmlPullParser0.getText();
            }
            else {
                d.maybeSkipTag(xmlPullParser0);
            }
        }
        while(!Z.isEndTag(xmlPullParser0, s));
        return s1;
    }
}

