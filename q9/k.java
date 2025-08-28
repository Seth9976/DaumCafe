package Q9;

import Ib.q1;
import android.content.Context;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.BackgroundColorSpan;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.kakao.emoticon.model.EmoticonViewParam;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import kotlin.text.T;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.util.E;
import net.daum.android.cafe.util.p0;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.util.z;
import w0.t;
import wc.e;

public final class k extends m {
    public static final int $stable;
    public static final j Companion;
    public final q1 b;
    public final a c;
    public final Integer d;
    public final View e;

    static {
        k.Companion = new j(null);
        k.$stable = 8;
    }

    public k(q1 q10, a a0, Integer integer0) {
        A.checkNotNullParameter(q10, "binding");
        A.checkNotNullParameter(a0, "clickListener");
        RelativeLayout relativeLayout0 = q10.getRoot();
        A.checkNotNullExpressionValue(relativeLayout0, "getRoot(...)");
        super(relativeLayout0, null);
        this.b = q10;
        this.c = a0;
        this.d = integer0;
        A.checkNotNullExpressionValue(q10.vHighlight, "vHighlight");
        this.e = q10.vHighlight;
    }

    public k(q1 q10, a a0, Integer integer0, int v, s s0) {
        if((v & 4) != 0) {
            integer0 = null;
        }
        this(q10, a0, integer0);
    }

    public static void a(View view0, boolean z) {
        view0.setVisibility((z ? 0 : 8));
    }

    public final void bind(Comment comment0, Article article0, Board board0, Member member0, boolean z, boolean z1, String s, boolean z2) {
        SpannableString spannableString0;
        boolean z11;
        A.checkNotNullParameter(comment0, "comment");
        boolean z3 = A.areEqual(comment0.userid, (member0 == null ? null : member0.getUserid()));
        q1 q10 = this.b;
        q10.getRoot().setBackgroundResource((z3 ? Q0.bg_my_item : Q0.bg_1_white));
        q10.getRoot().setOnClickListener(new d(this, 0));
        boolean z4 = board0 != null && board0.isAnonymous() || z.isEmpty(comment0.username);
        A.checkNotNullExpressionValue(q10.ivReply, "ivReply");
        boolean z5 = comment0.isReply();
        k.a(q10.ivReply, z5);
        boolean z6 = z4 || comment0.isInvalidated() || comment0.getHidden() && z.isEmpty(comment0.username);
        A.checkNotNullExpressionValue(q10.ivProfile, "ivProfile");
        k.a(q10.ivProfile, !z6 && !comment0.getNickcover());
        A.checkNotNullExpressionValue(q10.ivProfile, "ivProfile");
        String s1 = c.convertImageSize(comment0.userProfileImg, new g(100, 100).stillImage());
        Qb.z z7 = Qb.z.Companion.getProfileCircleIcon();
        Qb.m.loadBitmap$default(q10.ivProfile, s1, z7, null, null, 12, null);
        A.checkNotNullExpressionValue(q10.ivProfile, "ivProfile");
        A.checkNotNullExpressionValue(q10.tvName, "tvName");
        A.checkNotNullExpressionValue(q10.tvDate, "tvDate");
        h0.listOf(new View[]{q10.ivProfile, q10.tvName, q10.tvDate}).forEach(new f(0, this, comment0));
        A.checkNotNullExpressionValue(q10.tlNameWrapper, "tlNameWrapper");
        boolean z8 = !z6 || comment0.getArticleOwner() && !comment0.isInvalidated();
        k.a(q10.tlNameWrapper, z8);
        if(!comment0.getArticleOwner() || !z4) {
            A.checkNotNullExpressionValue(q10.tvName, "tvName");
            k.a(q10.tvName, true);
            A.checkNotNullExpressionValue(q10.flWriterBadge, "flWriterBadge");
            k.a(q10.flWriterBadge, comment0.getArticleOwner() && comment0.getReadable());
            int v = z0.dp2px(2);
            q10.tlNameWrapper.setPadding(0, v, 0, 0);
            Spanned spanned0 = Html.fromHtml(comment0.username);
            q10.tvName.setText(spanned0);
        }
        else {
            A.checkNotNullExpressionValue(q10.tvName, "tvName");
            q10.tvName.setVisibility(8);
            A.checkNotNullExpressionValue(q10.flWriterBadge, "flWriterBadge");
            k.a(q10.flWriterBadge, comment0.getReadable());
            q10.tlNameWrapper.setPadding(0, 0, 0, 0);
        }
        boolean z9 = comment0.isInvalidated();
        A.checkNotNullExpressionValue(q10.tvDate, "tvDate");
        k.a(q10.tvDate, !z9);
        Spanned spanned1 = Html.fromHtml(comment0.getFormattedDate());
        q10.tvDate.setText(spanned1);
        A.checkNotNullExpressionValue(q10.ivNew, "ivNew");
        k.a(q10.ivNew, !z9 && comment0.getNew());
        A.checkNotNullExpressionValue(q10.llDateAndNewBadge, "llDateAndNewBadge");
        k.a(q10.llDateAndNewBadge, !z9);
        Context context0 = q10.getRoot().getContext();
        boolean z10 = p0.isOwner(comment0.userid, member0);
        int v1 = (!comment0.getHidden() || !z.isEmpty(comment0.username) || z10) && !comment0.isInvalidated() ? Q0.type_1 : Q0.type_4;
        int v2 = t.getColor(context0.getResources(), v1, context0.getTheme());
        q10.tvContent.setTextColor(v2);
        Context context1 = q10.getRoot().getContext();
        E e0 = new E();
        E e1 = new E();
        if(!z1 || comment0.isInvalidated()) {
            z11 = false;
        }
        else {
            e0.appendVerticalCenteredIcon(context1, S0.badge_first_comment);
            e0.appendSpaceDp(context1, 2);
            e1.append(context1.getString(Z0.acc_first_comment) + ",");
            z11 = true;
        }
        if(comment0.getHidden() && !comment0.isInvalidated()) {
            e0.appendVerticalCenteredIcon(context1, S0.ico_28_secret);
            e1.append(context1.getString(Z0.acc_secret_comment) + ",");
            z11 = true;
        }
        if(z11) {
            int v3 = z0.dp2px(20);
            q10.tvContent.setMinHeight(v3);
        }
        else {
            q10.tvContent.setMinHeight(0);
        }
        String s2 = comment0.mentionNickname;
        if(z.isNotEmpty(s2)) {
            Integer integer0 = this.d;
            if(integer0 != null) {
                e0.appendBoldAndSized(Html.fromHtml(("@" + s2)), Math.round(TypedValue.applyDimension(2, ((float)(((int)integer0) - 1)), q10.getRoot().getResources().getDisplayMetrics())));
            }
            e0.appendSpaceDp(context1, 4);
            e1.append("@" + s2 + " ");
        }
        String s3 = comment0.getContent();
        if(z.isNotEmpty(s3)) {
            if(z.isEmpty(s) || z2 && !z10 || comment0.isInvalidated() || comment0.getHidden() && !comment0.getReadable()) {
                spannableString0 = new SpannableString(Html.fromHtml(N.replace$default(N.replace$default(s3, "\n", "<br/>", false, 4, null), "&num", "&amp;num", false, 4, null)));
                e.addWebLinks(spannableString0, true);
            }
            else {
                String s4 = Html.fromHtml(N.replace$default(N.replace$default(s3, "\n", "<br/>", false, 4, null), "&num", "&amp;num", false, 4, null)).toString();
                SpannableString spannableString1 = new SpannableString(s4);
                if(s != null) {
                    int v4 = s4.length();
                    int v5 = s.length();
                    int v6 = 0;
                    while(v6 < v4) {
                        Locale locale0 = Locale.getDefault();
                        A.checkNotNullExpressionValue(locale0, "getDefault(...)");
                        String s5 = s4.toLowerCase(locale0);
                        A.checkNotNullExpressionValue(s5, "toLowerCase(...)");
                        Locale locale1 = Locale.getDefault();
                        A.checkNotNullExpressionValue(locale1, "getDefault(...)");
                        String s6 = s.toLowerCase(locale1);
                        A.checkNotNullExpressionValue(s6, "toLowerCase(...)");
                        int v7 = T.indexOf$default(s5, s6, v6, false, 4, null);
                        if(v7 == -1) {
                            break;
                        }
                        v6 = v7 + v5;
                        spannableString1.setSpan(new BackgroundColorSpan(q10.getRoot().getResources().getColor(Q0.highlight)), v7, v6, 33);
                    }
                }
                e.addWebLinks(spannableString1, true);
                spannableString0 = spannableString1;
            }
            e0.append(spannableString0);
            e1.append(s3);
        }
        Pair pair0 = new Pair(e0.build(), e1.build());
        q10.tvContent.setText(((CharSequence)pair0.component1()));
        q10.tvContent.setContentDescription(((CharSequence)pair0.component2()));
        A.checkNotNullExpressionValue(q10.tvContent, "tvContent");
        boolean z12 = q10.tvContent.length() > 0;
        k.a(q10.tvContent, z12);
        d d0 = new d(this, 1);
        q10.tvContent.setOnClickListener(d0);
        A.checkNotNullExpressionValue(q10.vContentSpace, "vContentSpace");
        boolean z13 = q10.tvContent.length() > 0 && (comment0.hasEmoticon() || comment0.hasSticker() || comment0.hasImage() || comment0.hasMovie());
        k.a(q10.vContentSpace, z13);
        boolean z14 = comment0.hasEmoticon();
        boolean z15 = comment0.hasSticker();
        boolean z16 = comment0.hasImage();
        boolean z17 = z16 && z15 && z14;
        boolean z18 = z16 && z15 && !z14;
        boolean z19 = z16 && !z15 && !z14;
        boolean z20 = !z16 && comment0.hasMovie();
        A.checkNotNullExpressionValue(q10.evAttachEmoticon, "evAttachEmoticon");
        k.a(q10.evAttachEmoticon, z17);
        EmoticonViewParam emoticonViewParam0 = Pb.d.urlToParam(comment0.getFileKey());
        if(z17 && emoticonViewParam0 != null) {
            q10.evAttachEmoticon.loadEmoticon(emoticonViewParam0, null);
        }
        q10.evAttachEmoticon.setImageResource(S0.emoticon_loading);
        d d1 = new d(this, 2);
        q10.evAttachEmoticon.setOnClickListener(d1);
        Q9.g g0 = new Q9.g(emoticonViewParam0, this);
        q10.evAttachEmoticon.setOnLongClickListener(g0);
        A.checkNotNullExpressionValue(q10.ivAttachSticker, "ivAttachSticker");
        k.a(q10.ivAttachSticker, z18);
        String s7 = z18 ? comment0.getDownUrl() : null;
        A.checkNotNullExpressionValue(q10.ivAttachSticker, "ivAttachSticker");
        Qb.m.loadImage$default(q10.ivAttachSticker, s7, null, null, null, null, 30, null);
        A.checkNotNullExpressionValue(q10.ivAttachImage, "ivAttachImage");
        k.a(q10.ivAttachImage, z19);
        A.checkNotNullExpressionValue(q10.ivAttachImageGif, "ivAttachImageGif");
        q10.ivAttachImageGif.setVisibility(8);
        A.checkNotNullExpressionValue(q10.vAttachImageBorder, "vAttachImageBorder");
        k.a(q10.vAttachImageBorder, z19);
        String s8 = z19 ? c.convertImageSize(comment0.getDownUrl(), new g(220, 220).stillImage()) : null;
        A.checkNotNullExpressionValue(q10.ivAttachImage, "ivAttachImage");
        int v8 = S0.img_placeholder_commentimg;
        h h0 = new h(this, z19, comment0, 0);
        Qb.z z21 = new Qb.z().placeholder(v8).centerCrop();
        Ea.d d2 = new Ea.d(h0, 2);
        Qb.m.loadBitmap$default(q10.ivAttachImage, s8, z21, d2, null, 8, null);
        Q9.e e2 = z19 ? new Q9.e(this, comment0, 2) : null;
        q10.ivAttachImage.setOnClickListener(e2);
        A.checkNotNullExpressionValue(q10.ivAttachMovie, "ivAttachMovie");
        k.a(q10.ivAttachMovie, z20);
        A.checkNotNullExpressionValue(q10.ivAttachMoviePlay, "ivAttachMoviePlay");
        q10.ivAttachMoviePlay.setVisibility(8);
        A.checkNotNullExpressionValue(q10.vAttachMovieBorder, "vAttachMovieBorder");
        k.a(q10.vAttachMovieBorder, z20);
        String s9 = z20 ? comment0.getDownUrl() : null;
        A.checkNotNullExpressionValue(q10.ivAttachMovie, "ivAttachMovie");
        int v9 = S0.img_placeholder_commentmov;
        boolean z22 = false;
        i i0 = new i(this, z20, 0);
        Qb.z z23 = new Qb.z().placeholder(v9).centerCrop();
        Ea.d d3 = new Ea.d(i0, 2);
        Qb.m.loadBitmap$default(q10.ivAttachMovie, s9, z23, d3, null, 8, null);
        Q9.e e3 = z20 ? new Q9.e(this, comment0, 3) : null;
        q10.ivAttachMovie.setOnClickListener(e3);
        ImageView imageView0 = q10.ivMenu;
        A.checkNotNullExpressionValue(imageView0, "ivMenu");
        if(p0.isEnableShowCommentMenu(board0, comment0, member0, (article0 == null ? null : article0.getUserid())) && (!p0.isOwner(comment0.userid, member0) || !z)) {
            z22 = true;
        }
        k.a(imageView0, z22);
        Q9.e e4 = new Q9.e(this, comment0, 1);
        q10.ivMenu.setOnClickListener(e4);
    }

    public final q1 getBinding() {
        return this.b;
    }

    @Override  // Q9.m
    public View getHighlight() {
        return this.e;
    }
}

