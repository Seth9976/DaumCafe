package net.daum.android.cafe.download;

import android.webkit.MimeTypeMap;
import java.io.EOFException;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.util.J;
import net.daum.android.cafe.util.V;

public final class h {
    public static final int $stable;

    public h() {
        super();
    }

    public final g getDownloadInfo(e e0) {
        boolean z;
        Object object0;
        String s8;
        Pair pair0;
        String s4;
        HttpURLConnection httpURLConnection2;
        HttpURLConnection httpURLConnection1;
        String s1;
        A.checkNotNullParameter(e0, "request");
        String s = "";
        HttpURLConnection httpURLConnection0 = null;
        try {
            s1 = e0.url;
            URLConnection uRLConnection0 = new URL(s1).openConnection();
            A.checkNotNull(uRLConnection0, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection1 = null;
            httpURLConnection1 = (HttpURLConnection)uRLConnection0;
            goto label_11;
        }
        catch(Exception exception0) {
            goto label_55;
        }
        catch(Throwable throwable0) {
        }
        goto label_61;
        try {
            try {
            label_11:
                httpURLConnection1.setRequestMethod("HEAD");
            }
            catch(Exception exception0) {
                goto label_55;
            }
            try {
                if(httpURLConnection1.getResponseCode() == 200) {
                    z = true;
                }
                else {
                    goto label_38;
                }
                goto label_39;
            }
            catch(Exception exception1) {
            }
        }
        catch(Throwable throwable0) {
            goto label_60;
        }
        try {
            if(!(exception1 instanceof EOFException) && !(exception1.getCause() instanceof EOFException)) {
                throw exception1;
            }
            httpURLConnection1.disconnect();
            URLConnection uRLConnection1 = new URL(s1).openConnection();
            A.checkNotNull(uRLConnection1, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection2 = (HttpURLConnection)uRLConnection1;
        }
        catch(Exception exception0) {
            goto label_55;
        }
        catch(Throwable throwable0) {
            goto label_60;
        }
        try {
            httpURLConnection2.setRequestMethod("GET");
            httpURLConnection2.setRequestProperty("Range", "bytes=0-0");
            switch(httpURLConnection2.getResponseCode()) {
                case 200: 
                case 206: {
                    z = true;
                    httpURLConnection1 = httpURLConnection2;
                    goto label_39;
                }
            }
        }
        catch(Exception exception0) {
            httpURLConnection1 = httpURLConnection2;
            goto label_55;
        }
        catch(Throwable throwable0) {
            httpURLConnection0 = httpURLConnection2;
            goto label_61;
        }
        z = false;
        httpURLConnection1 = httpURLConnection2;
        goto label_39;
    label_38:
        z = false;
        try {
        label_39:
            if(!z) {
                throw new IOException("unexpected response: " + httpURLConnection1.getResponseCode() + " " + httpURLConnection1.getResponseMessage() + " on " + httpURLConnection1);
            }
            String s2 = httpURLConnection1.getContentType();
            A.checkNotNullExpressionValue(s2, "getContentType(...)");
            String s3 = httpURLConnection1.getHeaderField("content-disposition");
            if(s3 == null || s3.length() == 0) {
                s4 = "";
            }
            else {
                J j0 = J.parse(s3);
                s4 = j0.getFilenameExt();
                if(s4 == null || s4.length() == 0) {
                    s4 = j0.getFilename();
                    A.checkNotNullExpressionValue(s4, "getFilename(...)");
                }
            }
            pair0 = new Pair(s4, s2);
            goto label_64;
        }
        catch(Exception exception0) {
            try {
            label_55:
                exception0.printStackTrace();
                if(httpURLConnection1 != null) {
                    goto label_57;
                }
                goto label_66;
            }
            catch(Throwable throwable0) {
                goto label_60;
            }
        label_57:
            httpURLConnection1.disconnect();
            goto label_66;
        }
        catch(Throwable throwable0) {
        label_60:
            httpURLConnection0 = httpURLConnection1;
        }
    label_61:
        if(httpURLConnection0 != null) {
            httpURLConnection0.disconnect();
        }
        throw throwable0;
    label_64:
        httpURLConnection1.disconnect();
        httpURLConnection0 = pair0;
    label_66:
        if(httpURLConnection0 == null) {
            s8 = "";
            object0 = "";
        }
        else {
            String s5 = (String)((Pair)httpURLConnection0).getFirst();
            if(s5.length() == 0 || A.areEqual(".", s5) || A.areEqual("..", s5)) {
                s8 = "";
            }
            else {
                StringBuilder stringBuilder0 = new StringBuilder(s5.length());
                int v = s5.length();
                int v1 = 0;
                while(v1 < v) {
                    int v2 = s5.charAt(v1);
                    if(v2 >= 0 && v2 < 0x20) {
                    label_78:
                        stringBuilder0.append('_');
                    }
                    else {
                        switch(v2) {
                            case 34: 
                            case 42: 
                            case 0x2F: 
                            case 58: 
                            case 60: 
                            case 62: 
                            case 0x3F: 
                            case 92: 
                            case 0x7C: 
                            case 0x7F: {
                                goto label_78;
                            }
                            default: {
                                stringBuilder0.append(((char)v2));
                            }
                        }
                    }
                    ++v1;
                }
                String s6 = stringBuilder0.toString();
                A.checkNotNullExpressionValue(s6, "toString(...)");
                byte[] arr_b = s6.getBytes(kotlin.text.e.UTF_8);
                A.checkNotNullExpressionValue(arr_b, "getBytes(...)");
                if(arr_b.length > 0xFF) {
                    while(arr_b.length > 0xFC) {
                        stringBuilder0.deleteCharAt(stringBuilder0.length() / 2);
                        String s7 = stringBuilder0.toString();
                        A.checkNotNullExpressionValue(s7, "toString(...)");
                        arr_b = s7.getBytes(kotlin.text.e.UTF_8);
                        A.checkNotNullExpressionValue(arr_b, "getBytes(...)");
                    }
                    stringBuilder0.insert(stringBuilder0.length() / 2, "...");
                }
                s8 = stringBuilder0.toString();
                A.checkNotNullExpressionValue(s8, "toString(...)");
            }
            object0 = ((Pair)httpURLConnection0).getSecond();
        }
        String s9 = V.getFileName(s8);
        String s10 = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS", Locale.US).format(Calendar.getInstance().getTime());
        A.checkNotNull(s9);
        if(s9.length() != 0) {
            s10 = s9 + "_" + s10;
        }
        String s11 = V.getFileExtension(s8);
        if(s11.length() == 0) {
            if(((String)object0).length() > 0) {
                MimeTypeMap mimeTypeMap0 = MimeTypeMap.getSingleton();
                int v3 = ((String)object0).length() - 1;
                int v4 = 0;
                boolean z1 = false;
                while(v4 <= v3) {
                    boolean z2 = A.compare(((String)object0).charAt((z1 ? v3 : v4)), 0x20) <= 0;
                    if(z1) {
                        if(!z2) {
                            break;
                        }
                        --v3;
                    }
                    else if(z2) {
                        ++v4;
                    }
                    else {
                        z1 = true;
                    }
                }
                String s12 = mimeTypeMap0.getExtensionFromMimeType(((String)object0).subSequence(v4, v3 + 1).toString());
                if(s12 != null) {
                    s = s12;
                }
            }
            s11 = s;
        }
        String s13 = e0.url;
        A.checkNotNull(s11);
        if(s11.length() > 0) {
            s10 = s10 + "." + s11;
        }
        A.checkNotNull(s10);
        return new g(s13, s10, ((String)object0), e0.isSaveToPublicShareScope(), 0, null, null, 0, false, 0x1F0, null);
    }
}

