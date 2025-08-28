package Nb;

import C1.d;
import Ib.O2;
import Ib.h1;
import Ib.u;
import La.i;
import Ld.e;
import Md.c;
import U7.a;
import U7.l;
import U7.r;
import Vc.K;
import Yb.g;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.a2;
import androidx.compose.ui.graphics.J1;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.text.input.Y;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.O;
import com.kakao.keditor.plugin.itemspec.opengraph.OpenGraphItem;
import com.kakao.keditor.plugin.pluginspec.image.ImagePluginSpec;
import com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridPluginSpec;
import com.kakao.kphotopicker.PhotoEditor;
import hd.b;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import ka.h;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.home.CafeProfileFragment;
import net.daum.android.cafe.activity.join.JoinActivity;
import net.daum.android.cafe.activity.myfeed.bookmark.BookmarkFragment;
import net.daum.android.cafe.activity.myfeed.state.LoadingStatus;
import net.daum.android.cafe.activity.myfeed.subscribe.j;
import net.daum.android.cafe.activity.myfeed.subscribe.o;
import net.daum.android.cafe.activity.myfeed.subscribe.widget.LockableLinearLayoutManager;
import net.daum.android.cafe.activity.profile.J;
import net.daum.android.cafe.activity.profile.ProfileActivity;
import net.daum.android.cafe.activity.profile.ProfileFollowerViewModel;
import net.daum.android.cafe.activity.profile.ProfileFollowingViewModel;
import net.daum.android.cafe.activity.profile.S;
import net.daum.android.cafe.activity.profile.U;
import net.daum.android.cafe.activity.profile.entity.ProfileTab;
import net.daum.android.cafe.activity.profile.q;
import net.daum.android.cafe.activity.profile.view.D;
import net.daum.android.cafe.activity.search.view.SearchErrorLayout;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.external.tiara.s;
import net.daum.android.cafe.model.LinkInfo;
import net.daum.android.cafe.model.bookmark.Bookmark;
import net.daum.android.cafe.model.profile.Follow;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPost;
import net.daum.android.cafe.v5.presentation.model.OtablePopularPost;
import net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Category;
import net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeItem;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.v;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotFragment;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import net.daum.android.cafe.widget.progressdialog.ProgressLayout;
import xd.m;

public final class f implements l {
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public f(Object object0, int v, Object object1, Object object2) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        this.e = object2;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Float float1;
        Float float0;
        String s = "";
        EditText editText0 = null;
        int v = 0;
        Object object1 = this.e;
        Object object2 = this.d;
        Object object3 = this.c;
        switch(this.b) {
            case 0: {
                if(((File)object0) != null) {
                    List list0 = f0.listOf(((File)object0).getAbsolutePath());
                    File file0 = ((Activity)object2).getCacheDir();
                    if(file0 != null) {
                        String s4 = file0.getAbsolutePath();
                        if(s4 != null) {
                            s = s4;
                        }
                    }
                    ((Activity)object2).startActivityForResult(((PhotoEditor)object3).newIntent(((Activity)object2), list0, s), ((ImageGridPluginSpec)object1).getCellEditorRequestCode());
                }
                return L.INSTANCE;
            }
            case 1: {
                if(((File)object0) != null) {
                    List list1 = f0.listOf(((File)object0).getAbsolutePath());
                    File file1 = ((Activity)object2).getCacheDir();
                    if(file1 != null) {
                        String s5 = file1.getAbsolutePath();
                        if(s5 != null) {
                            s = s5;
                        }
                    }
                    ((Activity)object2).startActivityForResult(((PhotoEditor)object3).newIntent(((Activity)object2), list1, s), ((ImagePluginSpec)object1).getEditorRequestCode());
                }
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((Category)object0), "it");
                ((l)object3).invoke(new K(((HomeCategoryPopularArticleItem)(((HomeItem)object2))).getDate(), ((Category)object0)));
                TiaraSectionKt.clickCode$default(((n)object1), Layer.category_more, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((d)object0), "db");
                return ((d)object0).delete(((String)object3), ((String)object2), ((Object[])object1));
            }
            case 4: {
                A.checkNotNullParameter(((Context)object0), "context");
                Object object4 = new SearchErrorLayout(((Context)object0), null, 0, 6, null);
                ((SearchErrorLayout)object4).setListener(new b(((a)object3), ((a)object2), ((a)object1)));
                return object4;
            }
            case 5: {
                A.checkNotNullParameter(((g)object0), "it");
                Intent intent0 = JoinActivity.Companion.newIntent(((O)object3), ((String)object2));
                ((CafeProfileFragment)object1).requireActivity().startActivityForResult(intent0, RequestCode.JOIN_ACTIVITY.getCode());
                return L.INSTANCE;
            }
            case 6: {
                A.checkNotNull(((Set)object0));
                ((ka.f)object3).submitSelectedIds(((Set)object0));
                ((ka.b)object2).submitSelectedPositions(((Set)object0));
                ((BookmarkFragment)object1).o(((BookmarkFragment)object1).getBinding());
                ((BookmarkFragment)object1).m().enableEditTabBarButton(((Set)object0).isEmpty());
                return L.INSTANCE;
            }
            case 7: {
                ((ka.f)object3).submitList(((List)object0));
                A.checkNotNull(((List)object0));
                ((h)object2).setAboveAdapterHasItem(!((List)object0).isEmpty());
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(((List)object0), 10));
                for(Object object5: ((List)object0)) {
                    arrayList0.add(((Bookmark)object5).getId());
                }
                ((ka.b)object1).submitPinedIds(s0.toSet(arrayList0));
                return L.INSTANCE;
            }
            case 8: {
                ((ka.b)object3).submitList(((List)object0), new Q3.K(((e)object2), 11, ((List)object0), ((BookmarkFragment)object1)));
                return L.INSTANCE;
            }
            case 9: {
                int v1 = ((LoadingStatus)object0) == null ? -1 : o.$EnumSwitchMapping$0[((LoadingStatus)object0).ordinal()];
                if(v1 == 1 || v1 == 2) {
                    if(((h1)object3).swipeRefreshLayout.isRefreshing()) {
                        ((h1)object3).swipeRefreshLayout.setRefreshing(false);
                    }
                    else {
                        ViewKt.setGone(((h1)object3).progressLayout);
                    }
                    ((LockableLinearLayoutManager)object2).setScrollEnabled(true);
                }
                else {
                    switch(v1) {
                        case 3: {
                            goto label_123;
                        }
                        case 4: {
                            goto label_117;
                        }
                        case 5: {
                            goto label_120;
                        }
                    }
                    return L.INSTANCE;
                label_117:
                    j j0 = new j(((e)object1), 0);
                    ((h1)object3).recyclerView.post(j0);
                    return L.INSTANCE;
                label_120:
                    j j1 = new j(((e)object1), 1);
                    ((h1)object3).recyclerView.post(j1);
                    return L.INSTANCE;
                label_123:
                    ((LockableLinearLayoutManager)object2).setScrollEnabled(false);
                    if(!((h1)object3).swipeRefreshLayout.isRefreshing()) {
                        ViewKt.setVisible(((h1)object3).progressLayout);
                        return L.INSTANCE;
                    }
                }
                return L.INSTANCE;
            }
            case 10: {
                if(((La.j)object0) instanceof La.f) {
                    ProgressLayout progressLayout0 = ((u)object3).progressLayout;
                    A.checkNotNullExpressionValue(progressLayout0, "progressLayout");
                    if(!((La.f)(((La.j)object0))).isShow()) {
                        v = 8;
                    }
                    progressLayout0.setVisibility(v);
                    return L.INSTANCE;
                }
                if(((La.j)object0) instanceof La.e) {
                    Qa.b.show(((ProfileActivity)object2), ((La.e)(((La.j)object0))).getThrowable());
                    return L.INSTANCE;
                }
                if(((La.j)object0) instanceof La.d) {
                    Qa.b.INSTANCE.showActStopDialog(((ProfileActivity)object2));
                    return L.INSTANCE;
                }
                if(((La.j)object0) instanceof La.g) {
                    int v2 = ((La.g)(((La.j)object0))).getTabCount();
                    ((D)object1).updateTabLayoutCount(ProfileTab.ARTICLE, v2);
                    return L.INSTANCE;
                }
                if(((La.j)object0) instanceof i) {
                    int v3 = ((i)(((La.j)object0))).getTabCount();
                    ((D)object1).updateTabLayoutCount(ProfileTab.FRIEND, v3);
                    ((D)object1).setFriendAndBlockTabVisible(((i)(((La.j)object0))).isFriendAndBlockTabVisible());
                    return L.INSTANCE;
                }
                if(!(((La.j)object0) instanceof La.h)) {
                    throw new NoWhenBranchMatchedException();
                }
                int v4 = ((La.h)(((La.j)object0))).getTabCount();
                ((D)object1).updateTabLayoutCount(ProfileTab.BLOCK, v4);
                ((D)object1).setFriendAndBlockTabVisible(((La.h)(((La.j)object0))).isFriendAndBlockTabVisible());
                return L.INSTANCE;
            }
            case 11: {
                ((c)object3).setIgnorePosition(h0.mutableListOf(new Integer[]{((List)object0).size()}));
                ((Ja.g)object2).submitList(((List)object0), new q(((e)object1), 1));
                return L.INSTANCE;
            }
            case 12: {
                A.checkNotNullParameter(((Follow)object0), "it");
                J j2 = new J(((ProfileFollowerViewModel)object1), ((Follow)object0), 0);
                ((net.daum.android.cafe.activity.profile.O)object3).getClass();
                new m(((Context)object2), 0, 2, null).setMessage(Z0.FollowerView_delete_message).setPositiveButton(Z0.confirmation, new Ab.b(j2, 17)).setNegativeButton(Z0.cancel, new g9.e(28)).show();
                return L.INSTANCE;
            }
            case 13: {
                A.checkNotNullParameter(((net.daum.android.cafe.favorite.d)object0), "it");
                ((U)object3).getClass();
                new net.daum.android.cafe.favorite.q(((Context)object2), ((net.daum.android.cafe.favorite.d)object0), new S(((ProfileFollowingViewModel)object1), ((net.daum.android.cafe.favorite.d)object0))).execute();
                return L.INSTANCE;
            }
            case 14: {
                A.checkNotNullParameter(((w)object0), "$this$clearAndSetSemantics");
                ArrayList arrayList1 = new ArrayList();
                for(Object object6: ((List)object3)) {
                    String s6 = ((net.daum.android.cafe.extension.h)object6).description(((Context)object2));
                    if(s6 != null) {
                        arrayList1.add(s6);
                    }
                }
                SemanticsPropertiesKt.setContentDescription(((w)object0), s0.joinToString$default(arrayList1, ", ", null, null, 0, null, null, 62, null));
                ArrayList arrayList2 = new ArrayList();
                for(Object object7: ((List)object3)) {
                    androidx.compose.ui.semantics.e e0 = ((net.daum.android.cafe.extension.h)object7).customAction(((Context)object2), ((l)object1));
                    if(e0 != null) {
                        arrayList2.add(e0);
                    }
                }
                SemanticsPropertiesKt.setCustomActions(((w)object0), arrayList2);
                return L.INSTANCE;
            }
            case 15: {
                A.checkNotNullParameter(((FrameLayout)object0), "layout");
                ((FrameLayout)object0).removeAllViews();
                View view0 = ((ErrorLayoutType)object3).createContent(((Context)object2), new net.daum.android.cafe.v5.presentation.screen.composable.cafe.c(((l)object1), 0));
                if(view0 != null) {
                    ((FrameLayout)object0).addView(view0);
                }
                return L.INSTANCE;
            }
            case 16: {
                A.checkNotNullParameter(((x0)object0), "$this$graphicsLayer");
                ((q1)(((x0)object0))).setScaleX(((Number)((a2)object2).getValue()).floatValue());
                ((q1)(((x0)object0))).setScaleY(((Number)((a2)object2).getValue()).floatValue());
                ((q1)(((x0)object0))).setAlpha(((Number)((a2)object1).getValue()).floatValue());
                ((q1)(((x0)object0))).setTransformOrigin-__ExYCQ(((J1)((D0)object3).getValue()).unbox-impl());
                return L.INSTANCE;
            }
            case 17: {
                A.checkNotNullParameter(((Context)object0), "it");
                O2 o20 = O2.inflate(LayoutInflater.from(((Context)object3)));
                A.checkNotNullExpressionValue(o20.numberPicker, "numberPicker");
                ((l)object2).invoke(o20.numberPicker);
                A.checkNotNullExpressionValue(o20.numberPicker, "numberPicker");
                View view1 = ViewGroupKt.get(o20.numberPicker, 0);
                if(view1 instanceof EditText) {
                    editText0 = (EditText)view1;
                }
                if(editText0 != null) {
                    net.daum.android.cafe.extension.j.applyAccessibilityInfo$default(editText0, G.getOrCreateKotlinClass(EditText.class), new net.daum.android.cafe.v5.presentation.screen.composable.common.c(2, ((String)object1), o20), ((Context)object3).getString(Z0.acc_explanation_swipe_up_down_to_change_value), null, null, null, 56, null);
                }
                return o20.getRoot();
            }
            case 18: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$CafeLazyRow");
                net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt.CafeLazyRow.lambda.2.lambda.1..inlined.items.default.1 cafeLazyRowKt$CafeLazyRow$lambda$2$lambda$1$$inlined$items$default$10 = net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt.CafeLazyRow.lambda.2.lambda.1..inlined.items.default.1.INSTANCE;
                int v5 = ((List)object3).size();
                if(((l)object2) != null) {
                    editText0 = new net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt.CafeLazyRow.lambda.2.lambda.1..inlined.items.default.2(((l)object2), ((List)object3));
                }
                ((LazyListIntervalContent)(((LazyListScope)object0))).items(v5, ((l)editText0), new net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt.CafeLazyRow.lambda.2.lambda.1..inlined.items.default.3(cafeLazyRowKt$CafeLazyRow$lambda$2$lambda$1$$inlined$items$default$10, ((List)object3)), androidx.compose.runtime.internal.b.composableLambdaInstance(0xDA480CDF, true, new net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt.CafeLazyRow.lambda.2.lambda.1..inlined.items.default.4(((List)object3), ((r)object1))));
                return L.INSTANCE;
            }
            case 19: {
                A.checkNotNullParameter(((LatestPost)object0), "it");
                ((l)object3).invoke(((LatestPost)object0));
                net.daum.android.cafe.external.tiara.c c0 = new net.daum.android.cafe.external.tiara.c(null, null, null, null, null, null, null, null, null, String.valueOf(((LatestPost)(((LatestPostItem)object1))).getTableId()), ((LatestPost)(((LatestPostItem)object1))).getPostId(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFF9FF, null);
                s.clickUserAction$default(((n)object2), null, Layer.post_recommend_btn, c0, 1, null);
                return L.INSTANCE;
            }
            case 20: {
                A.checkNotNullParameter(((String)object0), "it");
                if(A.areEqual(((String)object0), ((v)object3).getSearchQuery())) {
                    ((a)object2).invoke();
                    return L.INSTANCE;
                }
                ((l)object1).invoke(((String)object0));
                return L.INSTANCE;
            }
            case 21: {
                A.checkNotNullParameter(((String)object0), "it");
                ((f)object3).invoke(((String)object0));
                TiaraSectionKt.clickCode$default(((n)object2), Layer.shot_keyword_btn, null, null, null, 14, null);
                net.daum.android.cafe.external.tiara.c c1 = new net.daum.android.cafe.external.tiara.c(null, null, null, null, null, null, null, null, null, String.valueOf(((OcafeShotSearchPost)object1).getTableId()), ((OcafeShotSearchPost)object1).getPostId(), "search_post_shot", ((String)object0), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFE1FF, null);
                s.clickUserAction$default(((n)object2), null, Layer.shot_keyword_btn, c1, 1, null);
                return L.INSTANCE;
            }
            case 22: {
                if(((Integer)object0) != null && ((int)(((Integer)object0))) == T0.error_layout_button_search) {
                    ((net.daum.android.cafe.v5.presentation.screen.composable.util.l)object3).navigate(new net.daum.android.cafe.v5.presentation.screen.composable.util.f(((v)object2).getSearchQuery()));
                    return L.INSTANCE;
                }
                if(((Integer)object0) != null && ((int)(((Integer)object0))) == T0.error_layout_button_retry) {
                    ((a)object1).invoke();
                    return L.INSTANCE;
                }
                if(((Integer)object0) != null && ((int)(((Integer)object0))) == T0.error_layout_button_back) {
                    ((net.daum.android.cafe.v5.presentation.screen.composable.util.l)object3).navigate(net.daum.android.cafe.v5.presentation.screen.composable.util.d.INSTANCE);
                }
                return L.INSTANCE;
            }
            case 23: {
                A.checkNotNullParameter(((OtablePopularPost)object0), "it");
                ((l)object3).invoke(new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.D(((OtablePopularPost)object2)));
                net.daum.android.cafe.external.tiara.c c2 = new net.daum.android.cafe.external.tiara.c(null, null, null, null, null, null, null, null, null, String.valueOf(((OtablePopularPost)object2).getTableId()), ((OtablePopularPost)object2).getPostId(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFF9FF, null);
                s.clickUserAction$default(((n)object1), null, Layer.post_recommend_btn, c2, 1, null);
                return L.INSTANCE;
            }
            case 24: {
                A.checkNotNullParameter(((Y)object0), "value");
                ((sd.a)object3).setQuery(((Y)object0));
                ((OtableAddShotFragment)object2).p().setSuggestShotQuery(((sd.a)object3).getQuery().getText());
                if(!((Boolean)((a2)object1).getValue()).booleanValue()) {
                    ((OtableAddShotFragment)object2).p().clearErrorType();
                }
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((Ob.h)object0), "it");
                if(((Ob.h)object0) instanceof Ob.e) {
                    ((OpenGraphItem)object3).succeedLoading();
                    String s1 = ((Ob.e)(((Ob.h)object0))).getSourceUrl();
                    LinkInfo linkInfo0 = ((Ob.e)(((Ob.h)object0))).getLinkInfo();
                    ((tb.d)object1).getClass();
                    OpenGraphItem openGraphItem0 = new OpenGraphItem();
                    openGraphItem0.setUrl(linkInfo0.getUrl());
                    openGraphItem0.setSourceUrl(s1);
                    openGraphItem0.setHost(linkInfo0.getHost());
                    openGraphItem0.setTitle(linkInfo0.getTitle());
                    openGraphItem0.setImage(linkInfo0.getImageUrl());
                    openGraphItem0.setDesc(linkInfo0.getDescription());
                    ((l)object2).invoke(openGraphItem0);
                    return L.INSTANCE;
                }
                if(((Ob.h)object0) instanceof Ob.f) {
                    ((OpenGraphItem)object3).succeedLoading();
                    LinkInfo linkInfo1 = ((Ob.f)(((Ob.h)object0))).getLinkInfo();
                    ((tb.d)object1).getClass();
                    Uri uri0 = Uri.parse(linkInfo1.getImageUrl());
                    String s2 = uri0.getQueryParameter("width");
                    String s3 = uri0.getQueryParameter("height");
                    OpenGraphItem openGraphItem1 = new OpenGraphItem();
                    openGraphItem1.setUrl(linkInfo1.getVideoUrl());
                    openGraphItem1.setHost(linkInfo1.getHost());
                    openGraphItem1.setResourceType("video");
                    openGraphItem1.setTitle(linkInfo1.getTitle());
                    openGraphItem1.setImage(linkInfo1.getImageUrl());
                    openGraphItem1.setDesc(linkInfo1.getDescription());
                    if(s2 == null) {
                        float0 = 1280.0f;
                    }
                    else {
                        float0 = kotlin.text.L.toFloatOrNull(s2);
                        if(float0 == null) {
                            float0 = 1280.0f;
                        }
                    }
                    openGraphItem1.setVideoWidth(float0);
                    if(s3 == null) {
                        float1 = 720.0f;
                    }
                    else {
                        float1 = kotlin.text.L.toFloatOrNull(s3);
                        if(float1 == null) {
                            float1 = 720.0f;
                        }
                    }
                    openGraphItem1.setVideoHeight(float1);
                    ((l)object2).invoke(openGraphItem1);
                    return L.INSTANCE;
                }
                if(((Ob.h)object0) instanceof Ob.d) {
                    ((OpenGraphItem)object3).succeedLoading();
                    ((l)object2).invoke(((OpenGraphItem)object3));
                    return L.INSTANCE;
                }
                if(!(((Ob.h)object0) instanceof Ob.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                ((OpenGraphItem)object3).failedLoading();
                ((l)object2).invoke(((OpenGraphItem)object3));
                ((tb.d)object1).b.invoke(((OpenGraphItem)object3));
                return L.INSTANCE;
            }
        }
    }
}

