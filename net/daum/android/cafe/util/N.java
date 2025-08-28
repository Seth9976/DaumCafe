package net.daum.android.cafe.util;

import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Boards;
import net.daum.android.cafe.model.Member;

public final class n {
    public n() {
        super();
    }

    // 去混淆评级： 低(20)
    public static boolean a(Board board0, Member member0) {
        return board0.isDisplay() || member0.isAdmin();
    }

    public static void b(ArrayList arrayList0, Board board0) {
        int v = arrayList0.size();
        if((board0.isTitle() || board0.isSeparator()) && v - 1 > -1 && (((Board)arrayList0.get(v - 1)).isTitle() || ((Board)arrayList0.get(v - 1)).isSeparator())) {
            arrayList0.remove(v - 1);
        }
    }

    public static void c(ArrayList arrayList0) {
        if(arrayList0.size() > 0) {
            int v = arrayList0.size();
            if(((Board)arrayList0.get(v - 1)).isTitle() || ((Board)arrayList0.get(v - 1)).isSeparator()) {
                arrayList0.remove(v - 1);
            }
        }
    }

    public static List getBoardListWithoutIgnoreOrApplyOrHiddenFolder(Boards boards0) {
        List list0 = new ArrayList();
        for(Object object0: boards0.getBoard()) {
            Board board0 = (Board)object0;
            if(!board0.isIgnore() && n.a(board0, boards0.getMember()) && !board0.isApplyBoard()) {
                n.b(((ArrayList)list0), board0);
                ((ArrayList)list0).add(board0);
            }
        }
        int v = ((ArrayList)list0).size();
        if(v > 2 && ((Board)((ArrayList)list0).get(v - 1)).isTitle()) {
            ((ArrayList)list0).remove(v - 1);
        }
        n.c(((ArrayList)list0));
        return list0;
    }

    public static List getBoardListWithoutIgnoreOrHiddenOrMemoOrApplyOrBlockedOrSchedule(Boards boards0) {
        List list0 = new ArrayList();
        for(Object object0: boards0.getBoard()) {
            Board board0 = (Board)object0;
            if(!board0.isIgnore() && n.a(board0, boards0.getMember()) && !board0.isMemoBoard() && !board0.isLinkBoard() && !board0.isBlocked() && !board0.isApplyBoard() && !board0.isSchedule() && p0.hasRole(board0.getReadPerm(), boards0.getMember().getRolecode())) {
                n.b(((ArrayList)list0), board0);
                ((ArrayList)list0).add(board0);
            }
        }
        int v = ((ArrayList)list0).size();
        if(v > 2 && ((Board)((ArrayList)list0).get(v - 1)).isTitle()) {
            ((ArrayList)list0).remove(v - 1);
        }
        if(((ArrayList)list0).size() > 0 && ((Board)((ArrayList)list0).get(0)).isSeparator()) {
            ((ArrayList)list0).remove(0);
        }
        n.c(((ArrayList)list0));
        return list0;
    }

    public static List getDisplayBoards(Boards boards0) {
        List list0 = new ArrayList();
        for(Object object0: boards0.getBoard()) {
            Board board0 = (Board)object0;
            if(n.a(board0, boards0.getMember())) {
                ((ArrayList)list0).add(board0);
            }
        }
        return list0;
    }

    public static List getKeywordNotiEnableBoard(Boards boards0) {
        List list0 = new ArrayList();
        if(boards0.getBoard().size() == 0) {
            return list0;
        }
        for(Object object0: boards0.getBoard()) {
            Board board0 = (Board)object0;
            if(!board0.isIgnoreForWriteableBoardList() && !board0.isBlocked() && n.a(board0, boards0.getMember()) && !board0.isSchedule() && p0.hasRole(board0.getReadPerm(), boards0.getMember().getRolecode())) {
                ((ArrayList)list0).add(board0);
            }
        }
        if(!((ArrayList)list0).isEmpty()) {
            Board board1 = new Board();
            board1.setName("전체 게시판");
            board1.setFldid("_all");
            ((ArrayList)list0).add(0, board1);
        }
        return list0;
    }

    public static List getNotIgnoreBoards(Boards boards0) {
        List list0 = new ArrayList();
        for(Object object0: boards0.getBoard()) {
            Board board0 = (Board)object0;
            if(!board0.isIgnore() && p0.hasRole(board0.getReadPerm(), boards0.getMember().getRolecode())) {
                ((ArrayList)list0).add(board0);
            }
        }
        return list0;
    }
}

