package b9;

import A7.o;
import java.util.ArrayList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.x;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.apply.ApplyDetailResult;
import net.daum.android.cafe.model.apply.ApplyFormResult;
import net.daum.android.cafe.model.apply.ApplyListResult;
import net.daum.android.cafe.model.apply.ApplyProgressResult;
import net.daum.android.cafe.model.apply.ApplyWriteResult;
import net.daum.android.cafe.model.cafesearch.SuggestResult;
import net.daum.android.cafe.model.write.WritableBoardListResult;

public final class b implements o {
    public final int b;

    public b(int v) {
        this.b = v;
        super();
    }

    public b(net.daum.android.cafe.activity.write.article.o o0) {
        this.b = 10;
        super();
    }

    @Override  // A7.o
    public final Object apply(Object object0) {
        switch(this.b) {
            case 0: {
                ArrayList arrayList0 = new ArrayList();
                for(Object object1: ((WritableBoardListResult)object0).getBoard()) {
                    Board board0 = (Board)object1;
                    if(!board0.isIgnoreForWriteableBoardList()) {
                        arrayList0.add(board0);
                    }
                }
                ((WritableBoardListResult)object0).setBoard(arrayList0);
                return (WritableBoardListResult)object0;
            }
            case 1: {
                ((Articles)object0).trimFolderNames();
                return (Articles)object0;
            }
            case 2: {
                ((Articles)object0).trimFolderNames();
                return (Articles)object0;
            }
            case 3: {
                return (ApplyDetailResult)x.validate(((ApplyDetailResult)object0));
            }
            case 4: {
                return (RequestResult)x.validate(((RequestResult)object0));
            }
            case 5: {
                return (ApplyListResult)x.validate(((ApplyListResult)object0));
            }
            case 6: {
                return (ApplyProgressResult)x.validate(((ApplyProgressResult)object0));
            }
            case 7: {
                return (ApplyFormResult)x.validate(((ApplyFormResult)object0));
            }
            case 8: {
                return (ApplyWriteResult)x.validate(((ApplyWriteResult)object0));
            }
            case 9: {
                return (SuggestResult)x.validate(((SuggestResult)object0));
            }
            default: {
                A.checkNotNullParameter(object0, "p0");
                return x.validate(object0);
            }
        }
    }
}

