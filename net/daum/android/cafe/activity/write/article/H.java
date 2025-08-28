package net.daum.android.cafe.activity.write.article;

import Ab.w;
import Ca.c;
import Ib.z;
import Q8.e;
import U7.l;
import android.content.Intent;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.kakao.keditor.KeditorBuilder;
import com.kakao.keditor.plugin.itemspec.paragraph.ParagraphItemSpec;
import com.kakao.keditor.util.eventbus.ItemSpecRequest.UpdateItemSpec;
import com.kakao.keditor.util.eventbus.KeEvent;
import java.io.Serializable;
import java.util.List;
import kotlin.L;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import net.daum.android.cafe.Y;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.activity.webbrowser.i;
import net.daum.android.cafe.activity.write.article.data.NotValidCause;
import net.daum.android.cafe.activity.write.article.data.WriteType;
import net.daum.android.cafe.activity.write.article.data.dto.BoardHasCDMTemplate;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.u;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.push.NotificationController;
import net.daum.android.cafe.util.x0;
import xd.m;

public final class h implements l {
    public final int b;
    public final CafeWriteArticleActivity c;

    public h(CafeWriteArticleActivity cafeWriteArticleActivity0, int v) {
        this.b = v;
        this.c = cafeWriteArticleActivity0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        int v = 8;
        int v1 = -1;
        z z0 = null;
        CafeWriteArticleActivity cafeWriteArticleActivity0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((KeditorBuilder)object0), "$this$keditor");
                ((KeditorBuilder)object0).config(new c(24));
                ((KeditorBuilder)object0).imageLoader(new c(25));
                ((KeditorBuilder)object0).itemSpecList(new j(cafeWriteArticleActivity0, 8));
                ((KeditorBuilder)object0).pluginSpecs(new j(cafeWriteArticleActivity0, 9));
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNull(((Board)object0));
                cafeWriteArticleActivity0.getClass();
                String s2 = net.daum.android.cafe.util.z.replaceFullSpaceToHalfSpace(((Board)object0).getName());
                z z1 = cafeWriteArticleActivity0.x;
                if(z1 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    z1 = null;
                }
                z1.writeArticleSelectedBoardName.setText(s2);
                z z2 = cafeWriteArticleActivity0.x;
                if(z2 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    z2 = null;
                }
                String s3 = cafeWriteArticleActivity0.getString(Z0.acc_change_board, new Object[]{s2});
                z2.llSelectBoard.setContentDescription(s3);
                UpdateItemSpec itemSpecRequest$UpdateItemSpec0 = new UpdateItemSpec(new v(((Board)object0), 1), G.getOrCreateKotlinClass(ParagraphItemSpec.class));
                KeEvent.INSTANCE.postInScope(itemSpecRequest$UpdateItemSpec0);
                z z3 = cafeWriteArticleActivity0.x;
                if(z3 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    z0 = z3;
                }
                EditText editText0 = z0.subjectField;
                if(editText0.hasFocus()) {
                    editText0.clearFocus();
                    editText0.requestFocus();
                }
                return L.INSTANCE;
            }
            case 2: {
                BoardHasCDMTemplate boardHasCDMTemplate0 = (BoardHasCDMTemplate)((Pair)object0).getFirst();
                String s4 = (String)((Pair)object0).getSecond();
                if(cafeWriteArticleActivity0.k().isEmpty()) {
                    cafeWriteArticleActivity0.h(boardHasCDMTemplate0, s4);
                    return L.INSTANCE;
                }
                int v2 = boardHasCDMTemplate0.getTemplate().length() <= 0 ? Z0.WriteFragment_overwrite_nickcover_message : Z0.WriteFragment_overwrite_template_article_message;
                new m(cafeWriteArticleActivity0, 0, 2, null).setTitle(v2).setPositiveButton(Z0.ok, new e(5, s4, cafeWriteArticleActivity0, boardHasCDMTemplate0)).setNegativeButton(Z0.cancel, new net.daum.android.cafe.activity.profile.view.G(7)).show();
                return L.INSTANCE;
            }
            case 3: {
                z z4 = cafeWriteArticleActivity0.x;
                if(z4 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    z0 = z4;
                }
                LinearLayout linearLayout0 = z0.btnSelectHead;
                if(!((List)object0).isEmpty()) {
                    v = 0;
                }
                linearLayout0.setVisibility(v);
                return L.INSTANCE;
            }
            case 4: {
                x0.showToast(cafeWriteArticleActivity0, ((NotValidCause)object0).getResString());
                switch(t.$EnumSwitchMapping$1[((NotValidCause)object0).ordinal()]) {
                    case 1: {
                        z z5 = cafeWriteArticleActivity0.x;
                        if(z5 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                        }
                        else {
                            z0 = z5;
                        }
                        z0.appbar.setExpanded(true);
                        cafeWriteArticleActivity0.k().scrollToPosition(0);
                        return L.INSTANCE;
                    }
                    case 2: {
                        z z6 = cafeWriteArticleActivity0.x;
                        if(z6 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                            z6 = null;
                        }
                        z6.appbar.setExpanded(true);
                        cafeWriteArticleActivity0.k().scrollToPosition(0);
                        z z7 = cafeWriteArticleActivity0.x;
                        if(z7 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                        }
                        else {
                            z0 = z7;
                        }
                        z0.subjectField.requestFocus();
                        return L.INSTANCE;
                    }
                    case 3: {
                        cafeWriteArticleActivity0.finish();
                        return L.INSTANCE;
                    }
                    default: {
                        return L.INSTANCE;
                    }
                }
            }
            case 5: {
                if(((Throwable)object0) instanceof NestedCafeException) {
                    String s5 = ((NestedCafeException)(((Throwable)object0))).getNestException().getResultCode();
                    if(A.areEqual("20056", s5) && net.daum.android.cafe.util.z.isUrlPattern(((NestedCafeException)(((Throwable)object0))).getInternalRedirectUrl())) {
                        String s6 = ((NestedCafeException)(((Throwable)object0))).getInternalRedirectUrl();
                        cafeWriteArticleActivity0.getClass();
                        new i(cafeWriteArticleActivity0).type(WebBrowserType.Default).url(s6).start();
                        return L.INSTANCE;
                    }
                    if(A.areEqual("60085", s5)) {
                        cafeWriteArticleActivity0.getClass();
                        new m(cafeWriteArticleActivity0, 0, 2, null).setTitle(Z0.toast_fail_contain_banned_word).setPositiveButton(Z0.ok, new net.daum.android.cafe.activity.write.article.i(cafeWriteArticleActivity0, 3)).setCancelable(false).setOnCancelListener(new n(cafeWriteArticleActivity0)).show();
                        return L.INSTANCE;
                    }
                    if(A.areEqual("60092", s5)) {
                        x0.showToast(cafeWriteArticleActivity0, Z0.toast_fail_move_board_banned_post);
                        return L.INSTANCE;
                    }
                    if(A.areEqual("60094", s5)) {
                        int v3 = Z0.toast_fail_publish_posts_60094;
                        cafeWriteArticleActivity0.getClass();
                        new m(cafeWriteArticleActivity0, 0, 2, null).setTitle(v3).setPositiveButton(Z0.ok, new net.daum.android.cafe.activity.profile.view.G(5)).show();
                        return L.INSTANCE;
                    }
                    if(A.areEqual("60095", s5)) {
                        int v4 = Z0.toast_fail_publish_posts_60095;
                        cafeWriteArticleActivity0.getClass();
                        new m(cafeWriteArticleActivity0, 0, 2, null).setTitle(v4).setPositiveButton(Z0.ok, new net.daum.android.cafe.activity.profile.view.G(5)).show();
                        return L.INSTANCE;
                    }
                    x0.showToast(cafeWriteArticleActivity0, Z0.error_toast_request_fail);
                    return L.INSTANCE;
                }
                x0.showToast(cafeWriteArticleActivity0, Z0.error_toast_request_fail);
                return L.INSTANCE;
            }
            case 6: {
                A.checkNotNullParameter(((ImageView)object0), "it");
                cafeWriteArticleActivity0.r();
                return L.INSTANCE;
            }
            case 7: {
                if(((DraftEvent)object0) != null) {
                    v1 = t.$EnumSwitchMapping$2[((DraftEvent)object0).ordinal()];
                }
                if(v1 == 1) {
                    x0.showToast(cafeWriteArticleActivity0, Z0.WriteArticleActivity_success_post_draft);
                }
                return L.INSTANCE;
            }
            case 8: {
                if(((Article)object0) != null) {
                    cafeWriteArticleActivity0.getClass();
                    WriteType writeType0 = cafeWriteArticleActivity0.l().getWriteType();
                    Page page0 = Page.Companion.getWritePageType(writeType0);
                    u.pageViewWithQuery(Section.cafe, page0, ((Article)object0));
                    if(w.isIntentFromShare(cafeWriteArticleActivity0.getIntent().getAction())) {
                        NotificationController.INSTANCE.show(((Article)object0));
                    }
                    else {
                        Intent intent2 = new Intent();
                        intent2.putExtra("WriteArticleInfo", ((Article)object0));
                        cafeWriteArticleActivity0.setResult(-1, intent2);
                        x0.showToast(cafeWriteArticleActivity0, Z0.WriteFragment_toast_success);
                    }
                }
                Kd.c c0 = cafeWriteArticleActivity0.y;
                if(c0 == null) {
                    A.throwUninitializedPropertyAccessException("progressDialog");
                }
                else {
                    z0 = c0;
                }
                ((Kd.c)z0).dismiss();
                cafeWriteArticleActivity0.finish();
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((K)object0), "it");
                String s = cafeWriteArticleActivity0.getIntent().getStringExtra("GRPCODE");
                A.checkNotNull(s);
                String s1 = cafeWriteArticleActivity0.getIntent().getStringExtra("FLDID");
                if(s1 == null) {
                    s1 = "";
                }
                Intent intent0 = cafeWriteArticleActivity0.getIntent();
                A.checkNotNullExpressionValue(intent0, "getIntent(...)");
                Serializable serializable0 = y.getSerializableExtraCompat(intent0, "WRITE_TYPE", WriteType.class);
                A.checkNotNull(serializable0);
                Intent intent1 = cafeWriteArticleActivity0.getIntent();
                A.checkNotNullExpressionValue(intent1, "getIntent(...)");
                return ((Y)(((K)object0))).create(s, s1, ((WriteType)serializable0), ((Article)y.getSerializableExtraCompat(intent1, "ARTICLE", Article.class)));
            }
        }
    }
}

