package cb;

import Xa.C;
import Xa.x;
import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Boards;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.HotplyBoard;
import net.daum.android.cafe.model.HotplyBoards;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.hotply.BoardWithHotply;
import net.daum.android.cafe.model.hotply.BoardWithHotplys;
import net.daum.android.cafe.util.n;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class b extends io.reactivex.subscribers.b {
    public final c c;

    public b(c c0) {
        this.c = c0;
        super();
    }

    @Override  // io.reactivex.subscribers.b
    public void onComplete() {
        c c0 = this.c;
        C c1 = c.access$getView$p(c0);
        if(c1 != null) {
            ((x)c1).setLoadingProgress(false);
        }
        if(c.access$getHotplyBoards$p(c0) != null && c.access$getBoards$p(c0) != null) {
            List list0 = n.getBoardListWithoutIgnoreOrHiddenOrMemoOrApplyOrBlockedOrSchedule(c.access$getBoards$p(c0));
            if(list0.size() == 0) {
                C c2 = c.access$getView$p(c0);
                if(c2 != null) {
                    ((x)c2).showErrorLayout(ErrorLayoutType.SELECTABLE_BOARD_NOT_EXIST);
                }
            }
            else {
                HashMap hashMap0 = new HashMap();
                HotplyBoards hotplyBoards0 = c.access$getHotplyBoards$p(c0);
                String s = null;
                if(hotplyBoards0 != null) {
                    List list1 = hotplyBoards0.getList();
                    if(list1 != null) {
                        for(Object object0: list1) {
                            Cafe cafe0 = c.access$getCafe$p(c0);
                            hashMap0.put((cafe0 == null ? null : cafe0.getGrpid()) + ((HotplyBoard)object0).getFldid(), ((HotplyBoard)object0));
                        }
                    }
                }
                Boards boards0 = c.access$getBoards$p(c0);
                if(boards0 != null) {
                    CafeInfo cafeInfo0 = boards0.getCafeInfo();
                    if(cafeInfo0 != null) {
                        s = cafeInfo0.getGrpid();
                    }
                }
                A.checkNotNull(list0);
                ArrayList arrayList0 = new ArrayList();
                for(Object object1: list0) {
                    BoardWithHotply boardWithHotply0 = new BoardWithHotply(((Board)object1));
                    HotplyBoard hotplyBoard0 = (HotplyBoard)hashMap0.get(s + ((Board)object1).getFldid());
                    if(hotplyBoard0 != null) {
                        boardWithHotply0.setHotplyCount(hotplyBoard0.getCount());
                        boardWithHotply0.setHotplyId(hotplyBoard0.getId());
                    }
                    arrayList0.add(boardWithHotply0);
                }
                BoardWithHotplys boardWithHotplys0 = new BoardWithHotplys();
                boardWithHotplys0.setBoard(arrayList0);
                C c3 = c.access$getView$p(c0);
                if(c3 != null) {
                    ((x)c3).onUpdateData(boardWithHotplys0);
                }
                HotplyBoards hotplyBoards1 = c.access$getHotplyBoards$p(c0);
                A.checkNotNull(hotplyBoards1);
                c.access$getOnHotplaceContentLoadListener$p(c0).onHotplaceContentLoaded(hotplyBoards1);
            }
        }
    }

    @Override  // io.reactivex.subscribers.b
    public void onError(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "error");
        if(throwable0 instanceof CompositeException) {
            Object object0 = ((CompositeException)throwable0).getExceptions().get(0);
            A.checkNotNullExpressionValue(object0, "get(...)");
            throwable0 = (Throwable)object0;
        }
        ErrorLayoutType errorLayoutType0 = ExceptionCode.getErrorLayoutType(throwable0);
        c c0 = this.c;
        if(throwable0 instanceof Exception && throwable0 instanceof NestedCafeException) {
            String s = ((NestedCafeException)throwable0).getNestException().getResultCode();
            A.checkNotNullExpressionValue(s, "getResultCode(...)");
            switch(Integer.parseInt(s)) {
                case 20005: {
                    errorLayoutType0 = ErrorLayoutType.CAFE_STOP_NOT_SELECTABLE;
                    break;
                }
                case 20058: {
                    C c1 = c.access$getView$p(c0);
                    if(c1 != null) {
                        Cafe cafe0 = c.access$getCafe$p(c0);
                        ((x)c1).unLockLongTimeNoVisit((cafe0 == null ? null : cafe0.getGrpcode()));
                    }
                    return;
                }
                case 60072: {
                    errorLayoutType0 = ErrorLayoutType.MCAFE_CAFE_RESTRICT_NOT_SELECTABLE;
                }
            }
        }
        C c2 = c.access$getView$p(c0);
        if(c2 != null) {
            A.checkNotNull(errorLayoutType0);
            ((x)c2).showErrorLayout(errorLayoutType0);
        }
    }

    @Override  // io.reactivex.subscribers.b
    public void onNext(Object object0) {
        this.onNext(((RequestResult)object0));
    }

    public void onNext(RequestResult requestResult0) {
        A.checkNotNullParameter(requestResult0, "requestResult");
        c c0 = this.c;
        if(requestResult0 instanceof Boards) {
            c.access$setBoards$p(c0, ((Boards)requestResult0));
            return;
        }
        if(requestResult0 instanceof HotplyBoards) {
            c.access$setHotplyBoards$p(c0, ((HotplyBoards)requestResult0));
        }
    }
}

