package net.daum.android.cafe.model;

import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.ExceptionType;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.util.z;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010 \u001A\u00020!H\u0002J\u0010\u0010\"\u001A\u00020#2\u0006\u0010\u0004\u001A\u00020\u0005H\u0002J\b\u0010$\u001A\u00020\u000BH\u0016J\u0006\u0010%\u001A\u00020\u0019R\u001A\u0010\u0004\u001A\u00020\u0005X\u0096\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001A\u0010\n\u001A\u00020\u000BX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000FR\u0014\u0010\u0010\u001A\u00020\u000BX\u0086D¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001A\u00020\u000BX\u0086D¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001A\u00020\u000BX\u0086D¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\rR\u0013\u0010\u0016\u001A\u0004\u0018\u00010\u000B¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\rR\u0011\u0010\u0018\u001A\u00020\u00198F¢\u0006\u0006\u001A\u0004\b\u0018\u0010\u001AR\u0011\u0010\u001B\u001A\u00020\u00198F¢\u0006\u0006\u001A\u0004\b\u001B\u0010\u001AR\u0011\u0010\u001C\u001A\u00020\u001D8F¢\u0006\u0006\u001A\u0004\b\u001E\u0010\u001F¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/model/RequestResult;", "Ljava/io/Serializable;", "<init>", "()V", "resultCode", "", "getResultCode", "()I", "setResultCode", "(I)V", "resultMessage", "", "getResultMessage", "()Ljava/lang/String;", "setResultMessage", "(Ljava/lang/String;)V", "exceptionCode", "getExceptionCode", "occurrentNode", "getOccurrentNode", "exceptionDesc", "getExceptionDesc", "redirectUrl", "getRedirectUrl", "isResultOk", "", "()Z", "isDefinedErrorCode", "exception", "Lnet/daum/android/cafe/exception/NestedCafeException;", "getException", "()Lnet/daum/android/cafe/exception/NestedCafeException;", "createExceptionType", "Lnet/daum/android/cafe/exception/ExceptionType;", "getExcetionCodeUsingResultCode", "Lnet/daum/android/cafe/exception/ExceptionCode;", "toString", "hasExceptionCode", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public class RequestResult implements Serializable {
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001C\u0010\u0004\u001A\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001A\u0010\b\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/model/RequestResult$Companion;", "", "<init>", "()V", "resultCodeMap", "", "", "", "resultExcetionCodeMap", "Lnet/daum/android/cafe/exception/ExceptionCode;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String exceptionCode;
    private final String exceptionDesc;
    private final String occurrentNode;
    private final String redirectUrl;
    private int resultCode;
    private static final transient Map resultCodeMap;
    private static final transient Map resultExcetionCodeMap;
    private String resultMessage;

    static {
        RequestResult.Companion = new Companion(null);
        RequestResult.$stable = 8;
        RequestResult.resultCodeMap = new RequestResult.Companion.resultCodeMap.1();
        RequestResult.resultExcetionCodeMap = new RequestResult.Companion.resultExcetionCodeMap.1();
    }

    public RequestResult() {
        super();
        this.resultMessage = "";
        this.exceptionCode = "";
        this.occurrentNode = "";
        this.exceptionDesc = "";
    }

    private final ExceptionType createExceptionType() {
        ExceptionType exceptionType0 = new ExceptionType(this.getExcetionCodeUsingResultCode(this.getResultCode()).name());
        Integer integer0 = this.getResultCode();
        String s = (String)RequestResult.resultCodeMap.get(integer0);
        if(!z.isNotEmpty(s)) {
            s = this.resultMessage;
        }
        exceptionType0.setResultMessage(s);
        exceptionType0.setResultCode(String.valueOf(this.getResultCode()));
        exceptionType0.setRedirectUrl(this.redirectUrl);
        exceptionType0.setCafeInfo(new CafeInfo());
        exceptionType0.setBoard(new Board());
        exceptionType0.setMember(new Member());
        return exceptionType0;
    }

    public final NestedCafeException getException() {
        return new NestedCafeException("API_RESULT_EXCEPTION", this.createExceptionType());
    }

    public final String getExceptionCode() {
        return this.exceptionCode;
    }

    public final String getExceptionDesc() {
        return this.exceptionDesc;
    }

    private final ExceptionCode getExcetionCodeUsingResultCode(int v) {
        ExceptionCode exceptionCode0 = (ExceptionCode)RequestResult.resultExcetionCodeMap.get(v);
        return exceptionCode0 == null ? ExceptionCode.API_RESULT_EXCEPTION : exceptionCode0;
    }

    public final String getOccurrentNode() {
        return this.occurrentNode;
    }

    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    public int getResultCode() {
        return this.resultCode;
    }

    public final String getResultMessage() {
        return this.resultMessage;
    }

    public final boolean hasExceptionCode() {
        return z.isNotEmpty(this.exceptionCode);
    }

    public final boolean isDefinedErrorCode() {
        Integer integer0 = this.getResultCode();
        return RequestResult.resultCodeMap.get(integer0) != null;
    }

    public final boolean isResultOk() {
        return this.getResultCode() == 200;
    }

    public void setResultCode(int v) {
        this.resultCode = v;
    }

    public final void setResultMessage(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.resultMessage = s;
    }

    @Override
    public String toString() {
        return "RequestResult{resultCode=" + this.getResultCode() + ", resultMessage=\'" + this.resultMessage + "\'}";
    }
}

