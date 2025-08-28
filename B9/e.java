package b9;

import e9.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.write.WritableBoardListResult;
import v7.N;

public final class e implements a {
    public final String a;
    public final g b;
    public final RetrofitManager c;
    public final c9.a d;
    public Article e;
    public Articles f;
    public boolean g;
    public Article h;
    public WritableBoardListResult i;
    public final d j;

    public e(String s, String s1, g g0) {
        super();
        this.j = new d(this);
        this.a = s;
        this.b = g0;
        this.c = new RetrofitManager();
        this.d = v.getManagementApi();
    }

    public static ArrayList a(Article article0, WritableBoardListResult writableBoardListResult0) {
        List list0 = writableBoardListResult0.getBoard();
        Board board0 = new Board();
        for(Object object0: list0) {
            Board board1 = (Board)object0;
            if(board1.getFldid().equals(article0.getFldid())) {
                board0 = board1;
            }
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object1: list0) {
            Board board2 = (Board)object1;
            if(board2.getFldid().equals(board0.getFldid()) || board2.isMemoBoard()) {
            }
            else if(board0.isEscrowBoard()) {
                if(!board2.isEscrowBoard()) {
                    continue;
                }
                arrayList0.add(board2);
            }
            else if(board0.isAlbumBoard()) {
                if(!board2.isAlbumBoard()) {
                    continue;
                }
                arrayList0.add(board2);
            }
            else if(!board2.isAlbumBoard() && !board2.isEscrowBoard()) {
                arrayList0.add(board2);
            }
        }
        return arrayList0;
    }

    @Override  // b9.a
    public void getBoardList() {
        WritableBoardListResult writableBoardListResult0 = this.i;
        if(writableBoardListResult0 != null) {
            ArrayList arrayList0 = e.a(this.h, writableBoardListResult0);
            this.b.showBoardSelectDialog(arrayList0);
            return;
        }
        N n0 = this.d.getBoardList(this.a).map(new b(0));
        c c0 = new c(this, 0);
        Bd.d d0 = new Bd.d(2);
        this.c.subscribe(n0, c0, d0);
    }

    @Override  // b9.a
    public void initMoreListListener() {
        this.b.setMoreListviewListener(this.j);
    }

    @Override  // b9.a
    public void loadManagementArticles() {
        this.g = false;
        this.b.startProgress();
        HashMap hashMap0 = new HashMap();
        hashMap0.put("isApp", "true");
        N n0 = this.d.getManagementArticles(this.a, hashMap0).map(new b(2));
        c c0 = new c(this, 3);
        c c1 = new c(this, 4);
        this.c.subscribe(n0, c0, c1);
    }

    @Override  // b9.a
    public void loadMoreManagementArticles() {
        if(this.e != null) {
            HashMap hashMap0 = new HashMap();
            hashMap0.put("moreFldid", this.e.getFldid());
            hashMap0.put("moreDataid", String.valueOf(this.e.getDataid()));
            hashMap0.put("moreRegDt", this.e.getRegDttm());
            hashMap0.put("isApp", "true");
            N n0 = this.d.getManagementArticles(this.a, hashMap0).map(new b(1));
            c c0 = new c(this, 1);
            c c1 = new c(this, 2);
            this.c.subscribe(n0, c0, c1);
        }
    }

    @Override  // b9.a
    public void moveArticle(String s) {
        Article article0 = this.h;
        if(article0 == null) {
            return;
        }
        N n0 = this.d.moveArticle(this.a, article0.getFldid(), this.h.getDataidToString(), s);
        c c0 = new c(this, 5);
        c c1 = new c(this, 6);
        this.c.subscribe(n0, c0, c1);
    }

    @Override  // b9.a
    public void setMoveArticle(Article article0) {
        this.h = article0;
    }
}

