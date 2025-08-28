package Bb;

import Ab.w;
import Fb.a;
import android.view.View;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.P0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.write.memo.WriteMemoActivity;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.write.WriteArticleSettingInfo;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.setting.general.GeneralSettingCheckBoxItemView;
import net.daum.android.cafe.widget.setting.general.GeneralSettingValueItemView;

public final class j extends a {
    public static final int $stable = 8;
    public g d;
    public CafeLayout e;
    public GeneralSettingValueItemView f;
    public GeneralSettingCheckBoxItemView g;
    public GeneralSettingCheckBoxItemView h;
    public WriteArticleSettingInfo i;
    public Board j;
    public Member k;

    public j(O o0, View view0) {
        super(o0, view0);
        CafeLayout cafeLayout0 = this.e;
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView0 = null;
        if(cafeLayout0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
            cafeLayout0 = null;
        }
        cafeLayout0.setOnClickNavigationBarMenuListener(new c(this, 1));
        GeneralSettingValueItemView generalSettingValueItemView0 = this.f;
        if(generalSettingValueItemView0 == null) {
            A.throwUninitializedPropertyAccessException("noticeLayout");
            generalSettingValueItemView0 = null;
        }
        generalSettingValueItemView0.setOnClickListener(new h(this, 0));
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView1 = this.g;
        if(generalSettingCheckBoxItemView1 == null) {
            A.throwUninitializedPropertyAccessException("mustReadLayout");
            generalSettingCheckBoxItemView1 = null;
        }
        generalSettingCheckBoxItemView1.setOnCheckChanged(new i(this, 0));
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView2 = this.h;
        if(generalSettingCheckBoxItemView2 == null) {
            A.throwUninitializedPropertyAccessException("secretViewLayout");
        }
        else {
            generalSettingCheckBoxItemView0 = generalSettingCheckBoxItemView2;
        }
        generalSettingCheckBoxItemView0.setOnCheckChanged(new i(this, 1));
    }

    @Override  // Fb.a
    public final void a() {
        J j0 = this.c.getSupportFragmentManager().findFragmentByTag(g.TAG);
        A.checkNotNull(j0, "null cannot be cast to non-null type net.daum.android.cafe.activity.write.memo.view.WriteArticleSettingFragment");
        this.d = (g)j0;
        View view0 = this.b.findViewById(T0.fragment_write_article_setting_cafe_layout);
        A.checkNotNull(view0, "null cannot be cast to non-null type net.daum.android.cafe.widget.cafelayout.CafeLayout");
        this.e = (CafeLayout)view0;
        View view1 = this.b.findViewById(T0.fragment_write_article_setting_layout_notice);
        A.checkNotNull(view1, "null cannot be cast to non-null type net.daum.android.cafe.widget.setting.general.GeneralSettingValueItemView");
        this.f = (GeneralSettingValueItemView)view1;
        View view2 = this.b.findViewById(T0.fragment_write_article_setting_layout_must_read_notice);
        A.checkNotNull(view2, "null cannot be cast to non-null type net.daum.android.cafe.widget.setting.general.GeneralSettingCheckBoxItemView");
        this.g = (GeneralSettingCheckBoxItemView)view2;
        View view3 = this.b.findViewById(T0.fragment_write_article_setting_layout_secret);
        A.checkNotNull(view3, "null cannot be cast to non-null type net.daum.android.cafe.widget.setting.general.GeneralSettingCheckBoxItemView");
        this.h = (GeneralSettingCheckBoxItemView)view3;
    }

    public final void b(boolean z) {
        String[] arr_s = this.b.getContext().getResources().getStringArray(P0.notice_type);
        A.checkNotNullExpressionValue(arr_s, "getStringArray(...)");
        String s = arr_s[z];
        GeneralSettingValueItemView generalSettingValueItemView0 = this.f;
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView0 = null;
        if(generalSettingValueItemView0 == null) {
            A.throwUninitializedPropertyAccessException("noticeLayout");
            generalSettingValueItemView0 = null;
        }
        A.checkNotNull(s);
        generalSettingValueItemView0.setValue(s);
        WriteArticleSettingInfo writeArticleSettingInfo0 = this.i;
        if(writeArticleSettingInfo0 == null) {
            A.throwUninitializedPropertyAccessException("writeArticleSettingInfo");
            writeArticleSettingInfo0 = null;
        }
        writeArticleSettingInfo0.setNotice(z);
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView1 = this.g;
        if(generalSettingCheckBoxItemView1 == null) {
            A.throwUninitializedPropertyAccessException("mustReadLayout");
            generalSettingCheckBoxItemView1 = null;
        }
        generalSettingCheckBoxItemView1.setEnabled(z);
        if(!z) {
            GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView2 = this.g;
            if(generalSettingCheckBoxItemView2 == null) {
                A.throwUninitializedPropertyAccessException("mustReadLayout");
            }
            else {
                generalSettingCheckBoxItemView0 = generalSettingCheckBoxItemView2;
            }
            generalSettingCheckBoxItemView0.setChecked(false);
        }
    }

    public final void completeWriteArticleSetting() {
        A.checkNotNull(this.c, "null cannot be cast to non-null type net.daum.android.cafe.activity.write.memo.WriteMemoActivity");
        WriteMemoActivity writeMemoActivity0 = (WriteMemoActivity)this.c;
        WriteArticleSettingInfo writeArticleSettingInfo0 = this.i;
        if(writeArticleSettingInfo0 == null) {
            A.throwUninitializedPropertyAccessException("writeArticleSettingInfo");
            writeArticleSettingInfo0 = null;
        }
        writeMemoActivity0.applyWriteArticleSetting(writeArticleSettingInfo0);
    }

    public final void doAfterViews(WriteArticleSettingInfo writeArticleSettingInfo0) {
        boolean z2;
        A.checkNotNullParameter(writeArticleSettingInfo0, "info");
        this.i = writeArticleSettingInfo0;
        Board board0 = writeArticleSettingInfo0.getBoard();
        A.checkNotNullExpressionValue(board0, "getBoard(...)");
        this.j = board0;
        Member member0 = writeArticleSettingInfo0.getMember();
        A.checkNotNullExpressionValue(member0, "getMember(...)");
        this.k = member0;
        WriteArticleSettingInfo writeArticleSettingInfo1 = null;
        if(member0 == null) {
            A.throwUninitializedPropertyAccessException("member");
            member0 = null;
        }
        boolean z = member0.isAdmin();
        Member member1 = this.k;
        if(member1 == null) {
            A.throwUninitializedPropertyAccessException("member");
            member1 = null;
        }
        Board board1 = this.j;
        if(board1 == null) {
            A.throwUninitializedPropertyAccessException("board");
            board1 = null;
        }
        boolean z1 = false;
        if(!z && !w.isBoardManager(member1, board1.getUserid())) {
            z2 = false;
        }
        else {
            Board board2 = this.j;
            if(board2 == null) {
                A.throwUninitializedPropertyAccessException("board");
                board2 = null;
            }
            if(board2.isAlbumBoard()) {
                z2 = false;
            }
            else {
                WriteArticleSettingInfo writeArticleSettingInfo2 = this.i;
                if(writeArticleSettingInfo2 == null) {
                    A.throwUninitializedPropertyAccessException("writeArticleSettingInfo");
                    writeArticleSettingInfo2 = null;
                }
                z2 = writeArticleSettingInfo2.isDisableNotice() ? false : true;
            }
        }
        GeneralSettingValueItemView generalSettingValueItemView0 = this.f;
        if(generalSettingValueItemView0 == null) {
            A.throwUninitializedPropertyAccessException("noticeLayout");
            generalSettingValueItemView0 = null;
        }
        ViewKt.setVisibleOrGone(generalSettingValueItemView0, z2);
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView0 = this.g;
        if(generalSettingCheckBoxItemView0 == null) {
            A.throwUninitializedPropertyAccessException("mustReadLayout");
            generalSettingCheckBoxItemView0 = null;
        }
        ViewKt.setVisibleOrGone(generalSettingCheckBoxItemView0, z2);
        WriteArticleSettingInfo writeArticleSettingInfo3 = this.i;
        if(writeArticleSettingInfo3 == null) {
            A.throwUninitializedPropertyAccessException("writeArticleSettingInfo");
            writeArticleSettingInfo3 = null;
        }
        if(writeArticleSettingInfo3.isNotice() && z2) {
            z1 = true;
        }
        this.b(z1);
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView1 = this.g;
        if(generalSettingCheckBoxItemView1 == null) {
            A.throwUninitializedPropertyAccessException("mustReadLayout");
            generalSettingCheckBoxItemView1 = null;
        }
        WriteArticleSettingInfo writeArticleSettingInfo4 = this.i;
        if(writeArticleSettingInfo4 == null) {
            A.throwUninitializedPropertyAccessException("writeArticleSettingInfo");
            writeArticleSettingInfo4 = null;
        }
        generalSettingCheckBoxItemView1.setChecked(writeArticleSettingInfo4.isMustreadnoti());
        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView2 = this.h;
        if(generalSettingCheckBoxItemView2 == null) {
            A.throwUninitializedPropertyAccessException("secretViewLayout");
            generalSettingCheckBoxItemView2 = null;
        }
        WriteArticleSettingInfo writeArticleSettingInfo5 = this.i;
        if(writeArticleSettingInfo5 == null) {
            A.throwUninitializedPropertyAccessException("writeArticleSettingInfo");
        }
        else {
            writeArticleSettingInfo1 = writeArticleSettingInfo5;
        }
        generalSettingCheckBoxItemView2.setChecked(writeArticleSettingInfo1.isHiddenyn());
    }
}

