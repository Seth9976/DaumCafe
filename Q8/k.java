package Q8;

import A7.g;
import U8.l;
import androidx.fragment.app.O;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.write.WritableBoardListResult;
import net.daum.android.cafe.util.x0;

public final class k implements g {
    public final int b;
    public final m c;
    public final Article d;
    public final O e;

    public k(m m0, Article article0, O o0, int v) {
        this.b = v;
        this.c = m0;
        this.d = article0;
        this.e = o0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        Article article0;
        List list1;
        if(this.b != 0) {
            O o0 = this.e;
            if(((Article)object0) != null) {
                ((Article)object0).setFldname(((Article)object0).getBoardName());
                ((Article)object0).setAnonymous(((Article)object0).getAnonymous() || ((Article)object0).isAnonymousBoard());
                l l0 = this.c.c;
                if(l0 != null) {
                    l0.refreshMovedArticle(this.d, ((Article)object0));
                }
                x0.showToast(o0, Z0.toast_success_move_board);
                return;
            }
            x0.showToast(o0, Z0.toast_fail_move_board);
            return;
        }
        if(((WritableBoardListResult)object0) == null) {
            list1 = h0.emptyList();
        }
        else {
            List list0 = ((WritableBoardListResult)object0).getBoard();
            if(list0 == null) {
                list1 = h0.emptyList();
            }
            else {
                list1 = new ArrayList();
                for(Object object1: list0) {
                    if(!((Board)object1).isIgnoreForWriteableBoardList()) {
                        ((ArrayList)list1).add(object1);
                    }
                }
            }
        }
        Object object2 = null;
        m m0 = this.c;
        m0.getClass();
        ArrayList arrayList0 = new ArrayList();
        Iterator iterator1 = list1.iterator();
        while(true) {
            boolean z = iterator1.hasNext();
            article0 = this.d;
            if(!z) {
                break;
            }
            Object object3 = iterator1.next();
            if(A.areEqual(article0.getFldid(), ((Board)object3).getFldid())) {
                object2 = object3;
                break;
            }
        }
        if(((Board)object2) != null) {
            for(Object object4: list1) {
                Board board0 = (Board)object4;
                if(A.areEqual(((Board)object2).getFldid(), board0.getFldid()) || board0.isMemoBoard()) {
                }
                else if(((Board)object2).isEscrowBoard()) {
                    if(!board0.isEscrowBoard()) {
                        continue;
                    }
                    arrayList0.add(board0);
                }
                else if(((Board)object2).isAlbumBoard()) {
                    if(!board0.isAlbumBoard()) {
                        continue;
                    }
                    arrayList0.add(board0);
                }
                else if(!board0.isAlbumBoard() && !board0.isEscrowBoard()) {
                    arrayList0.add(board0);
                }
            }
        }
        O o1 = this.e;
        if(!arrayList0.isEmpty()) {
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
            for(Object object5: arrayList0) {
                arrayList1.add(((Board)object5).getName());
            }
            String[] arr_s = (String[])arrayList1.toArray(new String[0]);
            new xd.m(o1, 0, 2, null).setTitle(Z0.select_board).setItems(arr_s, new b(m0, o1, article0, arrayList0, 1)).setCancelable(true).show();
            return;
        }
        x0.showToast(o1, Z0.toast_no_correct_move_board);
    }
}

