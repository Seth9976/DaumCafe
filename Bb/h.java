package Bb;

import Ab.b;
import Ab.k;
import B6.e;
import E9.d;
import E9.l;
import E9.o;
import L8.f;
import U7.a;
import aa.w;
import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import androidx.navigation.M;
import androidx.navigation.w0;
import com.google.android.material.datepicker.s;
import com.kakao.adfit.common.inappbrowser.widget.IABLayout;
import com.kakao.emoticon.ui.widget.EmptyRetryView;
import com.kakao.keditor.plugin.common.LinkFormDialog;
import com.kakao.keditor.plugin.databinding.KeItemTableCellBinding;
import com.kakao.keditor.plugin.itemspec.table.TableItemSpec;
import com.kakao.keditor.plugin.pluginspec.PluginSpec.DefaultImpls;
import com.kakao.keditor.plugin.pluginspec.PluginSpec;
import com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarCheckActivity;
import com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarCheckingDialogFragment;
import com.kakao.keditor.toolbar.KeditorToolbar;
import com.kakao.kphotopicker.picker.item.CameraItemView;
import ia.g;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.P0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.apply.ApplyDetailFragment;
import net.daum.android.cafe.activity.cafe.apply.ApplyDetailHeadView;
import net.daum.android.cafe.activity.cafe.apply.ApplyListFragment;
import net.daum.android.cafe.activity.cafe.apply.ApplyListHeadView;
import net.daum.android.cafe.activity.comment.commentfind.view.CommentFindView;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.util.C0;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.z;
import xd.m;

public final class h implements View.OnClickListener {
    public final int b;
    public final Object c;

    public h(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        d d0 = null;
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                String[] arr_s = ((j)object0).b.getContext().getResources().getStringArray(P0.notice_type);
                A.checkNotNullExpressionValue(arr_s, "getStringArray(...)");
                List list0 = b0.toMutableList(arr_s);
                list0.remove(h0.getLastIndex(list0));
                ArrayAdapter arrayAdapter0 = new ArrayAdapter(((j)object0).b.getContext(), V0.item_cafe_flatdialog_list, 0x1020014, list0);
                Context context0 = ((j)object0).b.getContext();
                A.checkNotNullExpressionValue(context0, "getContext(...)");
                new m(context0, 0, 2, null).setTitle(Z0.setting_item_notice_title).setAdapter(arrayAdapter0, new b(((j)object0), 2)).setCancelable(true).show();
                return;
            }
            case 1: {
                d d1 = ((o)object0).c;
                if(d1 == null) {
                    A.throwUninitializedPropertyAccessException("presenter");
                }
                else {
                    d0 = d1;
                }
                ((l)d0).requestInnerSearch();
                return;
            }
            case 2: {
                ((net.daum.android.cafe.activity.cafe.search.j)((G9.o)object0).c).displayStateSearchResult(false);
                ((G9.o)object0).postDelayed(new k(((G9.o)object0), 3), 100L);
                ((G9.o)object0).d.etSearchInput.setCursorVisible(true);
                return;
            }
            case 3: {
                ((f)object0).a.startImageActivity();
                return;
            }
            case 4: {
                a a1 = ((Ld.d)object0).e;
                if(a1 != null) {
                    a1.invoke();
                }
                ((Ld.d)object0).b.getRoot().showLoadingBar();
                ((Ld.d)object0).d.invoke();
                return;
            }
            case 5: {
                int v = view0.getId();
                if(v == T0.comment_find_check_mine) {
                    t.click$default(((CommentFindView)object0).g, Page.comment_search, Layer.my_comment, null, null, null, 56, null);
                    ((CommentFindView)object0).d.toggleMyComment();
                    if(((CommentFindView)object0).d.needRequest()) {
                        String s = ((CommentFindView)object0).d.getQuery();
                        boolean z = ((CommentFindView)object0).d.isMine();
                        S9.a a2 = ((CommentFindView)object0).f;
                        if(a2 != null) {
                            ((S9.f)a2).requestSearch(s, z, new k(((CommentFindView)object0), 5));
                            return;
                        }
                    }
                    else {
                        S9.a a3 = ((CommentFindView)object0).f;
                        if(a3 != null) {
                            ((S9.f)a3).resetSearchViews();
                            return;
                        }
                    }
                }
                else if(v == T0.btn_search) {
                    t.click$default(((CommentFindView)object0).g, Page.comment_search, Layer.search_btn, null, null, null, 56, null);
                    String s1 = ((CommentFindView)object0).d.getQuery();
                    boolean z1 = ((CommentFindView)object0).d.isMine();
                    S9.a a4 = ((CommentFindView)object0).f;
                    if(a4 != null) {
                        ((S9.f)a4).requestSearch(s1, z1, new k(((CommentFindView)object0), 5));
                        return;
                    }
                }
                else if(v == T0.button_clear_edittext) {
                    ((CommentFindView)object0).d.requestFocusSearchEdit();
                }
                return;
            }
            case 6: {
                n n0 = ((U8.j)object0).h;
                if(n0 != null) {
                    t.click$default(n0.getSection(), n0.getPage(), Layer.top_btn, null, null, null, 56, null);
                }
                return;
            }
            case 7: {
                ((w)object0).hideSoftKeyboard();
                return;
            }
            case 8: {
                A.checkNotNullParameter(((M)object0), "$directions");
                A.checkNotNullExpressionValue(view0, "view");
                w0.findNavController(view0).navigate(((M)object0));
                return;
            }
            case 9: {
                ((s)object0).g();
                throw null;
            }
            case 10: {
                IABLayout.a(((IABLayout)object0), view0);
                return;
            }
            case 11: {
                ((EmptyRetryView)object0).findViewById(e.iv_reload).setBackgroundResource(B6.d.loading_smile);
                ImageView imageView0 = (ImageView)((EmptyRetryView)object0).findViewById(e.loading_image);
                ((EmptyRetryView)object0).c = imageView0;
                imageView0.setVisibility(0);
                Animation animation0 = AnimationUtils.loadAnimation(((EmptyRetryView)object0).getContext(), B6.a.loading_reload_anim);
                ((EmptyRetryView)object0).c.startAnimation(animation0);
                com.kakao.emoticon.controller.f f0 = ((EmptyRetryView)object0).d;
                if(f0 != null) {
                    ((com.kakao.emoticon.controller.k)f0).onReloadClicked();
                }
                return;
            }
            case 12: {
                LinkFormDialog.onViewCreated$lambda$3(((LinkFormDialog)object0), view0);
                return;
            }
            case 13: {
                TableItemSpec.onItemBound$lambda$24$lambda$23$lambda$22$lambda$19(((KeItemTableCellBinding)object0), view0);
                return;
            }
            case 14: {
                DefaultImpls.initPluginSpec$lambda$3$lambda$2(((PluginSpec)object0), view0);
                return;
            }
            case 15: {
                GrammarCheckActivity.onCreate$lambda$0(((GrammarCheckActivity)object0), view0);
                return;
            }
            case 16: {
                GrammarCheckingDialogFragment.onCreateView$lambda$0(((GrammarCheckingDialogFragment)object0), view0);
                return;
            }
            case 17: {
                KeditorToolbar.readAttributes$lambda$5(((KeditorToolbar)object0), view0);
                return;
            }
            case 18: {
                CameraItemView._init_$lambda$1(((CameraItemView)object0), view0);
                return;
            }
            case 19: {
                C0.performItemClick(((e9.b)object0).getParent(), view0, -1, -1L);
                return;
            }
            case 20: {
                if(((da.b)object0) != null) {
                    ((da.b)object0).onSingleTap();
                }
                return;
            }
            case 21: {
                ((ApplyDetailFragment)object0).getClass();
                int v1 = view0.getId();
                if(v1 == T0.error_layout_button_retry) {
                    ((ApplyDetailFragment)object0).m();
                    return;
                }
                if(v1 == T0.error_layout_button_back) {
                    ((ApplyDetailFragment)object0).j();
                }
                return;
            }
            case 22: {
                ((g9.d)((ApplyDetailHeadView)object0).m).onClickProfileImageView(((ApplyDetailHeadView)object0).j.getUserId());
                return;
            }
            case 23: {
                ((ApplyListFragment)object0).getClass();
                int v2 = view0.getId();
                if(v2 == T0.error_layout_button_retry) {
                    ((ApplyListFragment)object0).o();
                    return;
                }
                if(v2 == T0.error_layout_button_back) {
                    ((ApplyListFragment)object0).j();
                }
                return;
            }
            case 24: {
                ApplyListHeadView.a(((ApplyListHeadView)object0));
                return;
            }
            case 25: {
                ((gb.o)object0).getClass();
                SettingManager.setHotplyTutorialClosed(true);
                ((gb.o)object0).c.notifyDataSetChanged();
                return;
            }
            case 26: {
                ((ha.h)object0).a();
                return;
            }
            case 27: {
                Object object1 = view0.getTag();
                A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.String");
                ((LockScreenActivity)object0).getClass();
                if(!z.isEmpty(((String)object1))) {
                    if(A.areEqual("back_key", ((String)object1))) {
                        g g0 = ((LockScreenActivity)object0).y;
                        if(g0 != null) {
                            ((ia.a)g0).deleteKeyAction();
                            return;
                        }
                    }
                    else {
                        if(A.areEqual("cancel_key", ((String)object1))) {
                            ((LockScreenActivity)object0).getOnBackPressedDispatcher().onBackPressed();
                            return;
                        }
                        g g1 = ((LockScreenActivity)object0).y;
                        if(g1 != null) {
                            ((ia.a)g1).addKeyAction(((String)object1));
                        }
                    }
                }
                return;
            }
            case 28: {
                A.checkNotNullParameter(view0, "v");
                if(view0.getId() == T0.view_memo_board_header_button_notice) {
                    ((k9.h)object0).onClickButtonNotice(view0);
                }
                return;
            }
            default: {
                y9.a a0 = ((l9.e)object0).b;
                if(a0 != null) {
                    a0.onClick(view0, ((l9.e)object0).k);
                }
            }
        }
    }
}

