package com.kakao.tv.ad.exception;

import com.kakao.tv.ad.model.ErrorModel;
import com.kakao.tv.ad.parser.XmlParser;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0015\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0007\u001A\u00020\u00058F¢\u0006\u0006\u001A\u0004\b\b\u0010\tR\u0011\u0010\n\u001A\u00020\u00058F¢\u0006\u0006\u001A\u0004\b\u000B\u0010\tR\u0013\u0010\f\u001A\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0010\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/kakao/tv/ad/exception/KTVAdXmlException;", "Lcom/kakao/tv/ad/exception/KTVAdException;", "statusCode", "", "bodyString", "", "(ILjava/lang/String;)V", "errorCode", "getErrorCode", "()Ljava/lang/String;", "errorMessage", "getErrorMessage", "errorModel", "Lcom/kakao/tv/ad/model/ErrorModel;", "getErrorModel", "()Lcom/kakao/tv/ad/model/ErrorModel;", "responseCode", "getResponseCode", "()I", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class KTVAdXmlException extends KTVAdException {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/ad/exception/KTVAdXmlException$Companion;", "", "()V", "serialVersionUID", "", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    private final ErrorModel errorModel;
    private final int responseCode;
    private static final long serialVersionUID = 0x5AD6988702BBC931L;

    static {
        KTVAdXmlException.Companion = new Companion(null);
    }

    public KTVAdXmlException(int v, String s) {
        A.checkNotNullParameter(s, "bodyString");
        super();
        this.responseCode = v;
        this.errorModel = new XmlParser(s).parse();
    }

    public final String getErrorCode() {
        ErrorModel errorModel0 = this.errorModel;
        if(errorModel0 != null) {
            String s = errorModel0.getErrorCode();
            return s == null ? "UnknownError" : s;
        }
        return "UnknownError";
    }

    public final String getErrorMessage() {
        ErrorModel errorModel0 = this.errorModel;
        if(errorModel0 != null) {
            String s = errorModel0.getMessage();
            return s == null ? "" : s;
        }
        return "";
    }

    public final ErrorModel getErrorModel() {
        return this.errorModel;
    }

    public final int getResponseCode() {
        return this.responseCode;
    }
}

