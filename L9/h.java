package l9;

import Qb.m;
import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.g1;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.articlelist.read.a;
import net.daum.android.cafe.activity.cafe.articlelist.read.i;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.image.ProfileImageType;
import net.daum.android.cafe.image.j;
import net.daum.android.cafe.model.Addfiles.Addfile;
import net.daum.android.cafe.model.Addfiles;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.d0;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.u0;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.MemoArticleImageView;
import net.daum.android.cafe.widget.UrlSpanRemoveLink;
import vd.f;
import y9.b;

public final class h extends LinearLayout implements a, f {
    public static final int $stable;
    public static final g Companion;
    public final y9.a b;
    public final b c;
    public Article d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final View j;
    public final ImageView k;
    public final TextView l;
    public final TextView m;
    public final TextView n;
    public final TextView o;
    public final MemoArticleImageView p;
    public final int q;
    public final int r;

    static {
        h.Companion = new g(null);
        h.$stable = 8;
    }

    public h(Context context0, y9.a a0, b b0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a0, "onArticleClickListener");
        A.checkNotNullParameter(b0, "onArticleLongClickListener");
        super(context0);
        this.b = a0;
        this.c = b0;
        this.q = context0.getColor(Q0.type_3);
        this.r = context0.getColor(Q0.type_1);
        l9.f f0 = new l9.f(this, 0);
        D9.b b1 = new D9.b(this, 3);
        View.inflate(this.getContext(), V0.item_article_memo_board, this);
        this.setLayoutParams(new g1(-1, -2));
        View view0 = this.findViewById(T0.item_memo_article);
        A.checkNotNullExpressionValue(view0, "findViewById(...)");
        this.j = view0;
        View view1 = this.findViewById(T0.item_memo_article_profile);
        A.checkNotNullExpressionValue(view1, "findViewById(...)");
        this.k = (ImageView)view1;
        View view2 = this.findViewById(T0.item_memo_article_text_nickname);
        A.checkNotNullExpressionValue(view2, "findViewById(...)");
        this.l = (TextView)view2;
        View view3 = this.findViewById(T0.item_memo_article_text_extra_info);
        A.checkNotNullExpressionValue(view3, "findViewById(...)");
        this.m = (TextView)view3;
        View view4 = this.findViewById(T0.item_memo_article_button_comment);
        A.checkNotNullExpressionValue(view4, "findViewById(...)");
        this.n = (TextView)view4;
        View view5 = this.findViewById(T0.item_memo_article_text_title);
        A.checkNotNullExpressionValue(view5, "findViewById(...)");
        this.o = (TextView)view5;
        View view6 = this.findViewById(T0.item_memo_article_image);
        A.checkNotNullExpressionValue(view6, "findViewById(...)");
        this.p = (MemoArticleImageView)view6;
        View view7 = this.j;
        MemoArticleImageView memoArticleImageView0 = null;
        if(view7 == null) {
            A.throwUninitializedPropertyAccessException("layout");
            view7 = null;
        }
        view7.setOnClickListener(f0);
        ImageView imageView0 = this.k;
        if(imageView0 == null) {
            A.throwUninitializedPropertyAccessException("profile");
            imageView0 = null;
        }
        imageView0.setOnClickListener(f0);
        TextView textView0 = this.l;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("nickname");
            textView0 = null;
        }
        textView0.setOnClickListener(f0);
        TextView textView1 = this.m;
        if(textView1 == null) {
            A.throwUninitializedPropertyAccessException("info");
            textView1 = null;
        }
        textView1.setOnClickListener(f0);
        TextView textView2 = this.n;
        if(textView2 == null) {
            A.throwUninitializedPropertyAccessException("comment");
            textView2 = null;
        }
        textView2.setOnClickListener(f0);
        MemoArticleImageView memoArticleImageView1 = this.p;
        if(memoArticleImageView1 == null) {
            A.throwUninitializedPropertyAccessException("attachImage");
            memoArticleImageView1 = null;
        }
        memoArticleImageView1.setOnClickListener(f0);
        View view8 = this.j;
        if(view8 == null) {
            A.throwUninitializedPropertyAccessException("layout");
            view8 = null;
        }
        view8.setOnLongClickListener(b1);
        MemoArticleImageView memoArticleImageView2 = this.p;
        if(memoArticleImageView2 == null) {
            A.throwUninitializedPropertyAccessException("attachImage");
            memoArticleImageView2 = null;
        }
        memoArticleImageView2.setOnLongClickListener(b1);
        MemoArticleImageView memoArticleImageView3 = this.p;
        if(memoArticleImageView3 == null) {
            A.throwUninitializedPropertyAccessException("attachImage");
        }
        else {
            memoArticleImageView0 = memoArticleImageView3;
        }
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = memoArticleImageView0.getLayoutParams();
        A.checkNotNull(viewGroup$LayoutParams0, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams)viewGroup$LayoutParams0).height = (int)(((float)(z0.getDeviceSize(this.getContext()).getWidth() - z0.dp2px(84))) * 0.75f);
    }

    public final void a(Spannable spannable0) {
        for(Object object0: ((URLSpan[])spannable0.getSpans(0, spannable0.length(), URLSpan.class))) {
            int v = spannable0.getSpanStart(((URLSpan)object0));
            int v1 = spannable0.getSpanEnd(((URLSpan)object0));
            spannable0.removeSpan(((URLSpan)object0));
            spannable0.setSpan(new UrlSpanRemoveLink(((URLSpan)object0).getURL(), this.getTextColor()), v, v1, 0);
        }
    }

    public final void bind(Article article0) {
        A.checkNotNullParameter(article0, "item");
        this.d = article0;
        this.setProfile(article0);
        this.setImage(article0);
        this.setContent(article0);
        this.setComment(article0);
        View view0 = this.j;
        if(view0 == null) {
            A.throwUninitializedPropertyAccessException("layout");
            view0 = null;
        }
        view0.setBackgroundResource((this.g ? S0.ripple_item_bgmyitem : S0.ripple_item_btnwhite));
    }

    @Override  // vd.f
    public void bind(vd.a a0, Object object0, int v) {
        this.bind(a0, ((Article)object0), v);
    }

    public void bind(vd.a a0, Article article0, int v) {
        if(article0 != null) {
            this.setProfile(article0);
            this.setImage(article0);
            this.setContent(article0);
            this.setComment(article0);
            View view0 = this.j;
            if(view0 == null) {
                A.throwUninitializedPropertyAccessException("layout");
                view0 = null;
            }
            view0.setBackgroundResource((this.g ? S0.ripple_item_bgmyitem : S0.ripple_item_btnwhite));
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.a
    public View getReadStateComment() {
        View view0 = this.n;
        if(view0 == null) {
            A.throwUninitializedPropertyAccessException("comment");
            return null;
        }
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.a
    public i getReadStateViewTarget() {
        return a.super.getReadStateViewTarget();
    }

    // 去混淆评级： 低(20)
    private final int getTextColor() {
        return this.i ? this.r : this.q;
    }

    public final void setArticleInfo(Member member0, boolean z, String s, boolean z1) {
        A.checkNotNullParameter(s, "articleUserId");
        boolean z2 = false;
        this.e = member0 == null ? false : member0.isAdmin();
        this.f = d0.INSTANCE.hasModifyOrDeletePerm(member0);
        this.h = z1;
        boolean z3 = A.areEqual((member0 == null ? null : member0.getUserid()), s);
        this.g = z3;
        if(!z1 || this.e || z3 || d0.INSTANCE.hasReadPerm(member0) || z) {
            z2 = true;
        }
        this.i = z2;
    }

    private final void setComment(Article article0) {
        TextView textView0 = this.n;
        TextView textView1 = null;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("comment");
            textView0 = null;
        }
        textView0.setVisibility((A.areEqual("", article0.getVldstatus()) ? 0 : 8));
        TextView textView2 = this.n;
        if(textView2 == null) {
            A.throwUninitializedPropertyAccessException("comment");
        }
        else {
            textView1 = textView2;
        }
        textView1.setText(String.valueOf(article0.getCommentCount()));
    }

    private final void setContent(Article article0) {
        TextView textView0 = this.o;
        TextView textView1 = null;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("title");
            textView0 = null;
        }
        textView0.setTextColor(this.getTextColor());
        Spanned spanned0 = U.fromHtml$default(N.replace$default(N.replace$default(article0.getContent(), "<b>", "", false, 4, null), "</b>", "", false, 4, null), null, 1, null);
        if(this.h) {
            net.daum.android.cafe.util.A a0 = new net.daum.android.cafe.util.A(this.getContext());
            a0.addVerticalCenteredIcon(S0.ico_h_30_secret);
            a0.addSpace();
            a0.addText(spanned0);
            TextView textView2 = this.o;
            if(textView2 == null) {
                A.throwUninitializedPropertyAccessException("title");
            }
            else {
                textView1 = textView2;
            }
            SpannableStringBuilder spannableStringBuilder0 = a0.build();
            A.checkNotNullExpressionValue(spannableStringBuilder0, "build(...)");
            this.a(spannableStringBuilder0);
            textView1.setText(spannableStringBuilder0);
            return;
        }
        TextView textView3 = this.o;
        if(textView3 == null) {
            A.throwUninitializedPropertyAccessException("title");
        }
        else {
            textView1 = textView3;
        }
        SpannableString spannableString0 = new SpannableString(spanned0);
        this.a(spannableString0);
        textView1.setText(spannableString0);
    }

    private final void setImage(Article article0) {
        Addfiles addfiles0 = article0.getAddfiles();
        MemoArticleImageView memoArticleImageView0 = null;
        String s = (addfiles0 == null || !addfiles0.isHasImage()) && (addfiles0 == null || !addfiles0.isHasMovie()) ? null : ((Addfile)addfiles0.getAddfile().get(0)).getDownurl();
        if(this.i && z.isNotEmpty(s)) {
            int v = SettingManager.getArticleImageSize() == 0 ? 800 : 400;
            MemoArticleImageView memoArticleImageView1 = this.p;
            if(memoArticleImageView1 == null) {
                A.throwUninitializedPropertyAccessException("attachImage");
                memoArticleImageView1 = null;
            }
            memoArticleImageView1.update(article0.getAddfiles(), new j(v, 0).stillImage());
            MemoArticleImageView memoArticleImageView2 = this.p;
            if(memoArticleImageView2 == null) {
                A.throwUninitializedPropertyAccessException("attachImage");
            }
            else {
                memoArticleImageView0 = memoArticleImageView2;
            }
            memoArticleImageView0.setVisibility(0);
            return;
        }
        MemoArticleImageView memoArticleImageView3 = this.p;
        if(memoArticleImageView3 == null) {
            A.throwUninitializedPropertyAccessException("attachImage");
        }
        else {
            memoArticleImageView0 = memoArticleImageView3;
        }
        memoArticleImageView0.setVisibility(8);
    }

    public final void setProfile(Article article0) {
        ImageView imageView1;
        A.checkNotNullParameter(article0, "item");
        TextView textView0 = null;
        if(!this.i || !z.isNotEmpty(article0.getUserProfileImg())) {
            ImageView imageView2 = this.k;
            if(imageView2 == null) {
                A.throwUninitializedPropertyAccessException("profile");
                imageView2 = null;
            }
            imageView2.setImageResource(S0.ico_38_secret_profile);
        }
        else {
            ImageView imageView0 = this.k;
            if(imageView0 == null) {
                A.throwUninitializedPropertyAccessException("profile");
                imageView1 = null;
            }
            else {
                imageView1 = imageView0;
            }
            m.loadBitmap$default(imageView1, ProfileImageType.SMALL_STILL.getProfileImageUrl(article0.getUserProfileImg()), Qb.z.Companion.getProfileCircleIcon(), null, null, 12, null);
        }
        if(this.i) {
            TextView textView1 = this.l;
            if(textView1 == null) {
                A.throwUninitializedPropertyAccessException("nickname");
                textView1 = null;
            }
            textView1.setText(U.fromHtml$default(article0.getUsername(), null, 1, null));
        }
        else {
            TextView textView2 = this.l;
            if(textView2 == null) {
                A.throwUninitializedPropertyAccessException("nickname");
                textView2 = null;
            }
            textView2.setText(Z0.ArticleListFragment_memo_anonymous);
        }
        u0 u00 = new u0(this.getContext());
        String s = K.formatArticleList(K.parse(article0.getRegDateTime()));
        A.checkNotNullExpressionValue(s, "formatArticleList(...)");
        u0.addText$default(u00, s, false, null, 6, null);
        if(article0.isNewArticle()) {
            u0.addNewBadge$default(u00, true, 0, 2, null);
        }
        TextView textView3 = this.m;
        if(textView3 == null) {
            A.throwUninitializedPropertyAccessException("info");
        }
        else {
            textView0 = textView3;
        }
        textView0.setText(u00.build());
    }
}

