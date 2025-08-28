package net.daum.android.cafe.exception;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.daum.android.cafe.model.BasicInfoRequestResult;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.RequestResult;

public class ExceptionType implements Serializable {
    private Board board;
    private CafeInfo cafeInfo;
    private String endTime;
    private String exceptionCode;
    private String exceptionDesc;
    private Member member;
    private String occurrentNode;
    private String redirectUrl;
    private String resultCode;
    private String resultMessage;
    private String startTime;
    private String type;

    public ExceptionType() {
        super();
    }

    public ExceptionType(String s) {
        super();
        this.exceptionCode = s;
    }

    public ExceptionType(BasicInfoRequestResult basicInfoRequestResult0) {
        super();
        this.exceptionCode = basicInfoRequestResult0.getExceptionCode();
        this.occurrentNode = basicInfoRequestResult0.getOccurrentNode();
        this.exceptionDesc = basicInfoRequestResult0.getExceptionDesc();
        this.resultCode = String.valueOf(basicInfoRequestResult0.getResultCode());
        this.resultMessage = basicInfoRequestResult0.getResultMessage();
        this.redirectUrl = basicInfoRequestResult0.getRedirectUrl();
        this.cafeInfo = basicInfoRequestResult0.getCafeInfo();
        this.member = basicInfoRequestResult0.getMember();
        this.board = basicInfoRequestResult0.getBoard();
    }

    public ExceptionType(RequestResult requestResult0) {
        super();
        this.exceptionCode = requestResult0.getExceptionCode();
        this.occurrentNode = requestResult0.getOccurrentNode();
        this.exceptionDesc = requestResult0.getExceptionDesc();
        this.resultCode = String.valueOf(requestResult0.getResultCode());
        this.resultMessage = requestResult0.getResultMessage();
        this.setStartEndTime(requestResult0);
    }

    public Board getBoard() {
        return this.board;
    }

    public CafeInfo getCafeInfo() {
        return this.cafeInfo;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public String getExceptionCode() {
        return this.exceptionCode;
    }

    public String getExceptionDesc() {
        return this.exceptionDesc;
    }

    public Member getMember() {
        return this.member;
    }

    public String getOccurrentNode() {
        return this.occurrentNode;
    }

    public String getRedirectUrl() {
        return this.redirectUrl;
    }

    public String getResultCode() {
        return this.resultCode == null ? "400" : this.resultCode;
    }

    public String getResultMessage() {
        return this.resultMessage == null ? "" : this.resultMessage;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public String getType() {
        return this.type;
    }

    public void setAdditionalExceptionInfo(CafeInfo cafeInfo0, Board board0, Member member0) {
        this.cafeInfo = cafeInfo0;
        this.board = board0;
        this.member = member0;
    }

    public void setBoard(Board board0) {
        this.board = board0;
    }

    public void setCafeInfo(CafeInfo cafeInfo0) {
        this.cafeInfo = cafeInfo0;
    }

    public void setExceptionCode(String s) {
        this.exceptionCode = s;
    }

    public void setMember(Member member0) {
        this.member = member0;
    }

    public void setRedirectUrl(String s) {
        this.redirectUrl = s;
    }

    public void setResultCode(String s) {
        this.resultCode = s;
    }

    public void setResultMessage(String s) {
        this.resultMessage = s;
    }

    private void setStartEndTime(RequestResult requestResult0) {
        Matcher matcher0 = Pattern.compile("beginDttm=(.*)&endDttm=(.*)").matcher(requestResult0.getExceptionDesc());
        if(matcher0.find()) {
            this.startTime = matcher0.group(1);
            this.endTime = matcher0.group(2);
        }
    }
}

