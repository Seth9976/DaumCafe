package mb;

import java.util.ArrayList;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Boards;
import net.daum.android.cafe.model.Cafes;
import net.daum.android.cafe.model.SuggestedKeywords;
import net.daum.android.cafe.util.n;
import net.daum.android.cafe.util.setting.SettingManager;

public final class b {
    public final a a;

    public b(a a0) {
        super();
        this.a = a0;
    }

    public void getBoardSuccess(Boards boards0) {
        ArrayList arrayList0 = new ArrayList();
        if(boards0 != null) {
            if(SettingManager.isReadRolecodeSetting()) {
                ArrayList arrayList1 = new ArrayList();
                if(boards0.getMember() != null && !boards0.getBoard().isEmpty()) {
                    int v = Integer.parseInt(boards0.getMember().getRolecode());
                    for(Object object0: boards0.getBoard()) {
                        Board board0 = (Board)object0;
                        if(Integer.parseInt(board0.getReadPerm()) <= v) {
                            arrayList1.add(board0);
                        }
                    }
                }
                boards0.setBoard(arrayList1);
            }
            boards0.trimFolderNames();
            arrayList0.addAll(n.getKeywordNotiEnableBoard(boards0));
        }
        a a0 = this.a;
        if(boards0 != null && !arrayList0.isEmpty()) {
            if(boards0.getMember().isGuest()) {
                a0.onException(ExceptionCode.MCAFE_MEMBER_JOIN_NORMAL_NOTMEMBER);
                return;
            }
            a0.onGetBoardList(boards0.getCafeInfo(), arrayList0);
            return;
        }
        a0.onException(ExceptionCode.BOARD_LIST_NOT_EXISTS);
    }

    public void getCafesSuccess(Cafes cafes0) {
        a a0 = this.a;
        if(cafes0 != null && cafes0.getList().size() > 0) {
            a0.onGetCafeList(cafes0);
            return;
        }
        a0.onException(ExceptionCode.CAFE_LIST_NOT_EXISTS);
    }

    public void getSuggestKeywordsSuccess(SuggestedKeywords suggestedKeywords0) {
        this.a.onGetSuggestKeywords(suggestedKeywords0);
    }

    public void onBoardListFail(Exception exception0) {
        ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(exception0);
        a a0 = this.a;
        if(exception0 instanceof NestedCafeException && "20005".equals(((NestedCafeException)exception0).getNestException().getResultCode())) {
            a0.onException(ExceptionCode.MCAFE_MEMBER_GRADE_MEMBER_ACCESS);
        }
        ExceptionCode exceptionCode1 = ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR;
        if(exceptionCode1.equals(exceptionCode0)) {
            a0.onException(exceptionCode1);
            return;
        }
        ExceptionCode exceptionCode2 = ExceptionCode.MCAFE_CAFE_RESTRICT;
        if(exceptionCode2.equals(exceptionCode0)) {
            a0.onException(exceptionCode2);
            return;
        }
        ExceptionCode exceptionCode3 = ExceptionCode.MCAFE_MEMBER_EXIT_FORCE_FORCE;
        if(exceptionCode3.equals(exceptionCode0)) {
            a0.onException(exceptionCode3);
            return;
        }
        ExceptionCode exceptionCode4 = ExceptionCode.MPRIVATE;
        if(exceptionCode4.equals(exceptionCode0)) {
            a0.onException(exceptionCode4);
            return;
        }
        ExceptionCode exceptionCode5 = ExceptionCode.API_CAFE_NOT_EXISTS;
        if(exceptionCode5.equals(exceptionCode0)) {
            a0.onException(exceptionCode5);
            return;
        }
        ExceptionCode exceptionCode6 = ExceptionCode.MCAFE_LONG_TIME_NO_VISIT;
        if(exceptionCode6.equals(exceptionCode0)) {
            a0.onException(exceptionCode6);
            return;
        }
        a0.onException(ExceptionCode.BOARD_LIST_NOT_EXISTS);
    }

    public void onCafesFail(Exception exception0) {
        ExceptionCode exceptionCode0 = ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR;
        boolean z = exceptionCode0.equals(ExceptionCode.getExceptionCode(exception0));
        a a0 = this.a;
        if(z) {
            a0.onException(exceptionCode0);
            return;
        }
        a0.onException(ExceptionCode.CAFE_LIST_NOT_EXISTS);
    }

    public void onSuggestKeywordsFail(Exception exception0) {
        ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(exception0);
        this.a.onException(exceptionCode0);
    }
}

