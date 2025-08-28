package net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter;

import Ib.Y1;
import Q9.g;
import Qb.z;
import Tb.l;
import W7.d;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.emoticon.model.EmoticonViewParam;
import gb.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.X;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.util.E;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.linkable.a;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.v5.presentation.model.BadgeType;
import net.daum.android.cafe.v5.presentation.model.CommentType;
import net.daum.android.cafe.v5.presentation.model.OtableCommentAttachment.Emoticon;
import net.daum.android.cafe.v5.presentation.model.OtableCommentAttachment.Image;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import w0.t;

public final class e {
    public static final int $stable = 8;
    public final Context a;
    public final Y1 b;
    public final long c;
    public final String d;
    public final c e;
    public final int f;

    public e(Context context0, Y1 y10, long v, String s, c c0) {
        A.checkNotNullParameter(context0, "context");
        int v1;
        A.checkNotNullParameter(y10, "binding");
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(c0, "listener");
        super();
        this.a = context0;
        this.b = y10;
        this.c = v;
        this.d = s;
        this.e = c0;
        y10.emoticonView.setChildOfRecyclerView(true);
        switch(SettingManager.getCommentFontSizeSetting()) {
            case 0: {
                v1 = 16;
                break;
            }
            case 2: {
                v1 = 13;
                break;
            }
            default: {
                v1 = 15;
            }
        }
        y10.tvContent.setTextSize(2, ((float)v1));
        a a0 = a.Companion.getInstance(context0);
        y10.tvContent.setMovementMethod(a0);
        this.f = d.roundToInt(TypedValue.applyDimension(2, ((float)(v1 - 1)), context0.getResources().getDisplayMetrics()));
    }

    public static final Y1 access$getBinding$p(e e0) {
        return e0.b;
    }

    public final void bind(r r0, boolean z, boolean z1) {
        A.checkNotNullParameter(r0, "item");
        OtablePostComment otablePostComment0 = r0.getComment();
        CommentType commentType0 = CommentType.REPLY;
        Y1 y10 = this.b;
        ViewKt.setVisibleOrGone(y10.itemCommentReply, otablePostComment0.getCommentType() == commentType0);
        y10.getRoot().setBackgroundResource((otablePostComment0.getDidIWrite() ? S0.shape_rectangle_solid_bgmyitem : S0.shape_rectangle_solid_bg_1));
        ConstraintLayout constraintLayout0 = y10.getRoot();
        A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
        ViewKt.onClick$default(constraintLayout0, 0L, 0, false, false, false, new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.d(this, 1), 23, null);
        ViewKt.setVisibleOrGone(y10.vCommentHighlight, z);
        Context context0 = this.a;
        Resources resources0 = context0.getResources();
        y10.vCommentHighlight.setBackgroundColor(t.getColor(resources0, (otablePostComment0.getDidIWrite() ? Q0.bg_my_item_press : Q0.bg_2), context0.getTheme()));
        y10.vCommentHighlight.setAlpha(0.0f);
        L l0 = null;
        if(z) {
            y10.vCommentHighlight.animate().alpha(1.0f).setDuration(300L).setListener(new net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.d(this));
            if(j.isAccessibilityEnabled(context0)) {
                y10.getRoot().postDelayed(new m(this, 14), 500L);
            }
        }
        else {
            y10.vCommentHighlight.animate().setListener(null).cancel();
        }
        ViewKt.setVisibleOrGone(y10.itemCommentReply, otablePostComment0.getCommentType() == commentType0);
        A.checkNotNullExpressionValue(y10.sivImage, "sivImage");
        String s = otablePostComment0.getWriter().getImage().getSmall();
        z z2 = z.Companion.getBorderCropKeepRatio().placeholder(S0.image_default);
        Qb.m.loadImage$default(y10.sivImage, s, z2, null, null, null, 28, null);
        y10.tvAuthor.setText(otablePostComment0.getWriter().getNickname());
        String s1 = K.formatTimeline(y10.getRoot().getContext(), l.toDate(otablePostComment0.getUpdatedAt()));
        y10.tvCreatedAt.setText(s1);
        ViewKt.setVisibleOrGone(y10.flPostAuthorBadge, otablePostComment0.isPostWriter());
        ViewKt.setVisibleOrGone(y10.ivIsBotCommentBadge, otablePostComment0.getBadgeType() == BadgeType.BOT);
        boolean z3 = otablePostComment0.getHasBadge();
        y10.tvAuthor.setTypeface(null, ((int)z3));
        y10.tvRecommendCount.setText(String.valueOf(otablePostComment0.getRecommendCount()));
        ViewKt.setVisibleOrGone(y10.ivNew, otablePostComment0.isNew());
        boolean z4 = otablePostComment0.getDidIRecommend();
        y10.ivRecommendCount.setSelected(z4);
        y10.tvRecommendCount.setSelected(z4);
        A.checkNotNullExpressionValue(y10.tvAuthor, "tvAuthor");
        A.checkNotNullExpressionValue(y10.sivImage, "sivImage");
        A.checkNotNullExpressionValue(y10.tvCreatedAt, "tvCreatedAt");
        for(Object object0: h0.listOf(new View[]{y10.tvAuthor, y10.sivImage, y10.tvCreatedAt})) {
            ViewKt.onClick$default(((View)object0), 0L, 0, false, false, false, new b(this, otablePostComment0, 0), 0x1F, null);
        }
        A.checkNotNullExpressionValue(y10.llRecommend, "llRecommend");
        b b0 = new b(this, otablePostComment0, 1);
        ViewKt.onClick$default(y10.llRecommend, 800L, 0, false, false, false, b0, 30, null);
        A.checkNotNullExpressionValue(y10.llReply, "llReply");
        b b1 = new b(this, otablePostComment0, 2);
        ViewKt.onClick$default(y10.llReply, 0L, 0, false, false, false, b1, 0x1F, null);
        E e0 = new E();
        if(otablePostComment0.isFirstComment()) {
            e0.appendVerticalCenteredIcon(context0, S0.badge_first_comment);
            e0.appendSpaceDp(context0, 2);
        }
        String s2 = otablePostComment0.getMentionedNickname();
        if(net.daum.android.cafe.util.z.isNotEmpty(s2)) {
            e0.appendBoldAndSized("@" + s2, this.f);
            e0.appendSpaceDp(context0, 4);
        }
        String s3 = otablePostComment0.getContent();
        if(net.daum.android.cafe.util.z.isNotEmpty(s3)) {
            e0.append(s3);
        }
        Pair pair0 = new Pair(e0.build(), (otablePostComment0.isFirstComment() ? androidx.compose.ui.contentcapture.a.p(context0.getString(Z0.acc_first_comment), ",") : "") + " " + s3);
        CharSequence charSequence0 = (CharSequence)pair0.component1();
        A.checkNotNullExpressionValue(y10.tvContent, "tvContent");
        X.setTextWithCafeLinkify(y10.tvContent, charSequence0);
        boolean z5 = charSequence0.length() > 0;
        ViewKt.setVisibleOrGone(y10.tvContent, z5);
        int v = otablePostComment0.isFirstComment() ? z0.dp2px(20) : 0;
        y10.tvContent.setMinHeight(v);
        net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.a a0 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.a(this, 1);
        y10.tvContent.setOnClickListener(a0);
        y10.tvContent.setContentDescription(((String)pair0.component2()));
        List list0 = otablePostComment0.getAttachments();
        ViewKt.setGone(y10.clAttach);
        ViewKt.setGone(y10.emoticonView);
        ViewKt.setGone(y10.layoutPhoto);
        ArrayList arrayList0 = new ArrayList();
        for(Object object1: list0) {
            if(object1 instanceof Emoticon) {
                arrayList0.add(object1);
            }
        }
        Emoticon otableCommentAttachment$Emoticon0 = (Emoticon)s0.firstOrNull(arrayList0);
        if(otableCommentAttachment$Emoticon0 != null) {
            ViewKt.setVisible(y10.clAttach);
            ViewKt.setVisible(y10.emoticonView);
            EmoticonViewParam emoticonViewParam0 = Pb.d.urlToParam(otableCommentAttachment$Emoticon0.getImage().getOrigin());
            if(emoticonViewParam0 != null) {
                y10.emoticonView.loadEmoticon(emoticonViewParam0, null);
                g g0 = new g(this, emoticonViewParam0);
                y10.emoticonView.setOnLongClickListener(g0);
            }
            y10.emoticonView.setImageResource(S0.emoticon_loading);
            net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.a a1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.a(this, 0);
            y10.emoticonView.setOnClickListener(a1);
            l0 = L.INSTANCE;
        }
        if(l0 == null) {
            ViewKt.setVisible(y10.clAttach);
            OtableCommentPhotoLayout otableCommentPhotoLayout0 = y10.layoutPhoto;
            ArrayList arrayList1 = new ArrayList();
            for(Object object2: list0) {
                if(object2 instanceof Image) {
                    arrayList1.add(object2);
                }
            }
            otableCommentPhotoLayout0.setPhoto(this.c, this.d, arrayList1);
        }
        this.bindCommentMenu(otablePostComment0, z1);
    }

    public final void bindCommentMenu(OtablePostComment otablePostComment0, boolean z) {
        A.checkNotNullParameter(otablePostComment0, "postComment");
        boolean z1 = LoginFacade.INSTANCE.isLoggedIn() && otablePostComment0.isShowMoreButtons();
        ViewKt.setVisibleOrGone(this.b.ivMore, z1);
        A.checkNotNullExpressionValue(this.b.ivMore, "ivMore");
        Tc.e e0 = new Tc.e(this, otablePostComment0, z, 3);
        ViewKt.onClick$default(this.b.ivMore, 0L, 0, false, false, false, e0, 0x1F, null);
    }

    public final View itemView() {
        View view0 = this.b.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }
}

