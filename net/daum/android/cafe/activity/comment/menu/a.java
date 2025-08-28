package net.daum.android.cafe.activity.comment.menu;

import Id.d;
import Q3.K;
import U4.p;
import X9.b;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.function.Consumer;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.a1;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.Member;

public final class a {
    public static final int $stable = 8;
    public Comment a;
    public Article b;
    public Board c;
    public Member d;
    public CommentMenuOpenType e;
    public Consumer f;

    public a() {
        super();
    }

    public final p buildBottomSheetDialog(Context context0) {
        A.checkNotNullParameter(context0, "context");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: CommentMenu.getEntries()) {
            CommentMenu commentMenu0 = (CommentMenu)object0;
            CommentMenuOpenType commentMenuOpenType0 = this.e;
            A.checkNotNull(commentMenuOpenType0);
            Comment comment0 = this.a;
            A.checkNotNull(comment0);
            Article article0 = this.b;
            A.checkNotNull(article0);
            Board board0 = this.c;
            A.checkNotNull(board0);
            Member member0 = this.d;
            A.checkNotNull(member0);
            if(commentMenu0.getActionChecker().canPerform(commentMenuOpenType0, comment0, article0, board0, member0)) {
                arrayList0.add(commentMenu0);
            }
        }
        p p0 = new b(context0, a1.Theme_Cafe_BottomSheetDialog_NoPeek);
        xd.b b0 = new xd.b();
        boolean z = arrayList0.size() >= 3;
        Group commentMenu$Group0 = null;
        for(Object object1: arrayList0) {
            CommentMenu commentMenu1 = (CommentMenu)object1;
            if(z && commentMenu1.getGroup() != commentMenu$Group0) {
                if(commentMenu$Group0 != null) {
                    b0.addDivider();
                }
                commentMenu$Group0 = commentMenu1.getGroup();
            }
            b0.addItem(commentMenu1.getIconResId(), commentMenu1.getTitleResId(), commentMenu1.getAlert(), new K(p0, 2, this, commentMenu1));
        }
        View view0 = b0.build(context0);
        view0.addOnLayoutChangeListener(new d(view0, 1));
        p0.setContentView(view0);
        return p0;
    }

    public final a setArticle(Article article0) {
        A.checkNotNullParameter(article0, "article");
        this.b = article0;
        return this;
    }

    public final a setBoard(Board board0) {
        A.checkNotNullParameter(board0, "board");
        this.c = board0;
        return this;
    }

    public final a setCallback(Consumer consumer0) {
        A.checkNotNullParameter(consumer0, "callback");
        this.f = consumer0;
        return this;
    }

    public final a setComment(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        this.a = comment0;
        return this;
    }

    public final a setMember(Member member0) {
        A.checkNotNullParameter(member0, "member");
        this.d = member0;
        return this;
    }

    public final a setOpenType(CommentMenuOpenType commentMenuOpenType0) {
        A.checkNotNullParameter(commentMenuOpenType0, "openType");
        this.e = commentMenuOpenType0;
        return this;
    }
}

