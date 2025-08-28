package net.daum.android.cafe.exception;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import net.daum.android.cafe.dao.base.DAOException;
import net.daum.android.cafe.model.BasicInfoRequestResult;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.util.p0;
import net.daum.android.cafe.util.z;

public class NestedCafeException extends DAOException {
    private final ExceptionType cafeException;
    private static final long serialVersionUID = 0x4358DF66E1F461DL;

    public NestedCafeException(String s, ExceptionType exceptionType0) {
        super(s, exceptionType0.getExceptionDesc());
        this.cafeException = exceptionType0;
        ExceptionCode exceptionCode0 = this.initExceptionCode(exceptionType0);
        this.exceptionCode = exceptionCode0;
        this.updateCafeExceptionCode(exceptionCode0, exceptionType0.getExceptionCode());
    }

    public NestedCafeException(BasicInfoRequestResult basicInfoRequestResult0) {
        super(ExceptionCode.API_RESULT_EXCEPTION.name(), basicInfoRequestResult0.getExceptionDesc());
        ExceptionType exceptionType0 = new ExceptionType(basicInfoRequestResult0);
        this.cafeException = exceptionType0;
        ExceptionCode exceptionCode0 = this.initExceptionCode(exceptionType0);
        this.exceptionCode = exceptionCode0;
        this.updateCafeExceptionCode(exceptionCode0, basicInfoRequestResult0.getExceptionCode());
        exceptionType0.setCafeInfo(basicInfoRequestResult0.getCafeInfo());
        exceptionType0.setMember(basicInfoRequestResult0.getMember());
        exceptionType0.setBoard(basicInfoRequestResult0.getBoard());
    }

    public NestedCafeException(RequestResult requestResult0) {
        super(ExceptionCode.API_RESULT_EXCEPTION.name(), requestResult0.getExceptionDesc());
        ExceptionType exceptionType0 = new ExceptionType(requestResult0);
        this.cafeException = exceptionType0;
        ExceptionCode exceptionCode0 = this.initExceptionCode(exceptionType0);
        this.exceptionCode = exceptionCode0;
        this.updateCafeExceptionCode(exceptionCode0, requestResult0.getExceptionCode());
    }

    public Board getBoard() {
        return this.cafeException.getBoard();
    }

    public CafeInfo getCafeInfo() {
        return this.cafeException.getCafeInfo();
    }

    public String getExceptionLog() {
        String s = this.getInternalExceptionCode();
        String s1 = this.getInternalOccurrentNode();
        String s2 = this.getInternalExceptionDesc();
        return j0.r(a.w("ExceptionType=(", s, "|", s1, "|"), s2, ")");
    }

    public String getInternalExceptionCode() {
        String s = this.cafeException.getExceptionCode();
        return z.isNotEmpty(s) ? s : "DEFAULT";
    }

    public String getInternalExceptionDesc() {
        return z.nullToEmpty(this.cafeException.getExceptionDesc());
    }

    public String getInternalOccurrentNode() {
        String s = this.cafeException.getOccurrentNode();
        return z.isNotEmpty(s) ? s : "UNKNOWN";
    }

    public String getInternalRedirectUrl() {
        return this.cafeException.getRedirectUrl();
    }

    public String getInternalResultCode() {
        return this.cafeException.getResultCode();
    }

    public String getInternalResultMessage() {
        return this.cafeException.getResultMessage();
    }

    public Member getMember() {
        return this.cafeException.getMember();
    }

    public ExceptionType getNestException() {
        return this.cafeException;
    }

    private ExceptionCode initExceptionCode(ExceptionType exceptionType0) {
        ExceptionCode exceptionCode0 = this.parseCode(exceptionType0.getExceptionCode());
        if(this.isErrorLayoutForGuest(exceptionCode0, exceptionType0.getMember())) {
            exceptionCode0 = ExceptionCode.MCAFE_NOT_AUTHENTICATED_FOR_GUEST;
        }
        exceptionCode0.setLayoutDesc(exceptionType0);
        exceptionCode0.setBoard(exceptionType0.getBoard());
        exceptionCode0.setMember(exceptionType0.getMember());
        exceptionCode0.setCafeInfo(exceptionType0.getCafeInfo());
        return exceptionCode0;
    }

    // 去混淆评级： 低(20)
    private boolean isErrorLayoutForGuest(ExceptionCode exceptionCode0, Member member0) {
        return exceptionCode0.equals(ExceptionCode.MCAFE_NOT_AUTHENTICATED) && p0.isGuest(member0);
    }

    private void updateCafeExceptionCode(ExceptionCode exceptionCode0, String s) {
        if(!ExceptionCode.MCAFE_INTERNAL_ERROR.equals(exceptionCode0)) {
            this.cafeException.setExceptionCode(exceptionCode0.name());
        }
    }
}

