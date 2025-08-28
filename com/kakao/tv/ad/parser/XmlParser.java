package com.kakao.tv.ad.parser;

import android.util.Xml;
import com.kakao.tv.ad.model.ErrorModel.Builder;
import com.kakao.tv.ad.model.ErrorModel;
import com.kakao.tv.ad.util.AdLog;
import java.io.StringReader;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import org.xmlpull.v1.XmlPullParser;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001A\u00020\u00022\u0006\u0010\t\u001A\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000BJ\u000F\u0010\r\u001A\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000ER\u0014\u0010\u0010\u001A\u00020\u000F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/kakao/tv/ad/parser/XmlParser;", "", "", "data", "<init>", "(Ljava/lang/String;)V", "Lkotlin/L;", "read", "Lorg/xmlpull/v1/XmlPullParser;", "parser", "readText", "(Lorg/xmlpull/v1/XmlPullParser;)Ljava/lang/String;", "Lcom/kakao/tv/ad/model/ErrorModel;", "parse", "()Lcom/kakao/tv/ad/model/ErrorModel;", "Lcom/kakao/tv/ad/model/ErrorModel$Builder;", "errorModelBuilder", "Lcom/kakao/tv/ad/model/ErrorModel$Builder;", "Ljava/lang/String;", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class XmlParser {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/kakao/tv/ad/parser/XmlParser$Companion;", "", "()V", "ERROR_CODE", "", "ERROR_HTTP_STATUS", "ERROR_MESSAGE", "ERROR_OUTPUT", "TAG", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    private static final String ERROR_CODE = "errorCode";
    private static final String ERROR_HTTP_STATUS = "httpStatus";
    private static final String ERROR_MESSAGE = "message";
    private static final String ERROR_OUTPUT = "errorOutput";
    private static final String TAG = "XmlParser";
    private final String data;
    private final Builder errorModelBuilder;

    static {
        XmlParser.Companion = new Companion(null);
    }

    public XmlParser(String s) {
        super();
        this.data = s;
        this.errorModelBuilder = ErrorModel.Companion.builder();
    }

    public final ErrorModel parse() {
        ErrorModel errorModel0;
        __monitor_enter(this);
        try {
            String s = this.data;
            if(s != null) {
                try {
                    this.read(s);
                    goto label_9;
                }
                catch(Exception exception0) {
                }
                AdLog.e("XmlParser : Error parsing ERROR XML", exception0);
                goto label_7;
            }
            goto label_16;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_7:
        __monitor_exit(this);
        return null;
        try {
        label_9:
            errorModel0 = this.errorModelBuilder.build();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return errorModel0;
    label_16:
        __monitor_exit(this);
        return null;
    }

    private final void read(String s) {
        XmlPullParser xmlPullParser0 = Xml.newPullParser();
        xmlPullParser0.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
        xmlPullParser0.setInput(new StringReader(s));
        xmlPullParser0.nextTag();
        xmlPullParser0.require(2, null, "errorOutput");
        while(xmlPullParser0.next() != 3) {
            A.checkNotNullExpressionValue(xmlPullParser0, "p");
            if(xmlPullParser0.getEventType() != 2) {
            }
            else if(A.areEqual(xmlPullParser0.getName(), "httpStatus")) {
                xmlPullParser0.require(2, null, "httpStatus");
                String s1 = this.readText(xmlPullParser0);
                this.errorModelBuilder.httpStatus(s1);
                xmlPullParser0.require(3, null, "httpStatus");
            }
            else if(A.areEqual(xmlPullParser0.getName(), "message")) {
                xmlPullParser0.require(2, null, "message");
                String s2 = this.readText(xmlPullParser0);
                this.errorModelBuilder.message(s2);
                xmlPullParser0.require(3, null, "message");
            }
            else if(A.areEqual(xmlPullParser0.getName(), "errorCode")) {
                xmlPullParser0.require(2, null, "errorCode");
                String s3 = this.readText(xmlPullParser0);
                this.errorModelBuilder.errorCode(s3);
                xmlPullParser0.require(3, null, "errorCode");
            }
        }
    }

    private final String readText(XmlPullParser xmlPullParser0) {
        String s;
        if(xmlPullParser0.next() == 4) {
            s = xmlPullParser0.getText();
            A.checkNotNullExpressionValue(s, "parser.text");
            xmlPullParser0.nextTag();
        }
        else {
            s = "";
        }
        int v = s.length() - 1;
        int v1 = 0;
        boolean z = false;
        while(v1 <= v) {
            boolean z1 = A.compare(s.charAt((z ? v : v1)), 0x20) <= 0;
            if(z) {
                if(!z1) {
                    break;
                }
                --v;
            }
            else if(z1) {
                ++v1;
            }
            else {
                z = true;
            }
        }
        return s.subSequence(v1, v + 1).toString();
    }
}

