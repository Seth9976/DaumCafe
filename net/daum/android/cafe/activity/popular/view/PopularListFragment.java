package net.daum.android.cafe.activity.popular.view;

import Ib.L0;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import androidx.core.view.G0;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import androidx.navigation.fragment.g;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.collections.x0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.z;
import kotlin.text.N;
import n1.c;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.articleview.article.ArticleViewFragment;
import net.daum.android.cafe.activity.popular.adapter.PopularListAdapter;
import net.daum.android.cafe.activity.popular.adapter.d;
import net.daum.android.cafe.activity.popular.adapter.h;
import net.daum.android.cafe.activity.popular.adapter.j;
import net.daum.android.cafe.activity.popular.table.PopularTableActivity;
import net.daum.android.cafe.activity.popular.usecase.e;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.model.popular.PopularCard;
import net.daum.android.cafe.model.popular.PopularCategory;
import net.daum.android.cafe.model.popular.PopularCategoryType;
import net.daum.android.cafe.model.popular.PopularContentKt;
import net.daum.android.cafe.model.popular.PopularPage;
import net.daum.android.cafe.util.F;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.p;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewType;
import xd.m;
import xd.q;
import yc.f;

@Metadata(d1 = {"\u0000\u009A\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010#\u001A\u00020$2\b\u0010%\u001A\u0004\u0018\u00010&H\u0016J\b\u0010\'\u001A\u00020$H\u0002J\u0012\u0010(\u001A\u0004\u0018\u00010\u001C2\u0006\u0010)\u001A\u00020\u001CH\u0002J\u0012\u0010*\u001A\u0004\u0018\u00010\u001C2\u0006\u0010+\u001A\u00020\u001CH\u0002J\u0010\u0010,\u001A\u00020$2\u0006\u0010+\u001A\u00020\u001CH\u0002J\u0010\u0010-\u001A\u00020$2\u0006\u0010+\u001A\u00020\u001CH\u0002J$\u0010.\u001A\u00020/2\u0006\u00100\u001A\u0002012\b\u00102\u001A\u0004\u0018\u0001032\b\u0010%\u001A\u0004\u0018\u00010&H\u0016J\u001A\u00104\u001A\u00020$2\u0006\u00105\u001A\u00020/2\b\u0010%\u001A\u0004\u0018\u00010&H\u0016J\b\u00106\u001A\u00020$H\u0002J\b\u00107\u001A\u00020$H\u0002J\b\u00108\u001A\u00020$H\u0002J\b\u00109\u001A\u00020$H\u0002J)\u0010:\u001A\b\u0012\u0004\u0012\u00020<0;2\u0006\u0010=\u001A\u00020\u001A2\f\u0010>\u001A\b\u0012\u0004\u0012\u00020\u001C0?H\u0002\u00A2\u0006\u0002\u0010@J\u0016\u0010A\u001A\u00020$2\f\u0010B\u001A\b\u0012\u0004\u0012\u00020\u001C0?H\u0002J)\u0010C\u001A\u00020$2\f\u0010D\u001A\b\u0012\u0004\u0012\u00020<0;2\f\u0010E\u001A\b\u0012\u0004\u0012\u00020\u001C0?H\u0002\u00A2\u0006\u0002\u0010FJ)\u0010G\u001A\u00020$2\f\u0010D\u001A\b\u0012\u0004\u0012\u00020<0;2\f\u0010E\u001A\b\u0012\u0004\u0012\u00020\u001C0?H\u0002\u00A2\u0006\u0002\u0010FJ3\u0010H\u001A\u00020I2\u0006\u0010J\u001A\u00020K2\f\u0010L\u001A\b\u0012\u0004\u0012\u00020<0;2\u0006\u0010M\u001A\u00020\u00052\u0006\u0010N\u001A\u00020<H\u0002\u00A2\u0006\u0002\u0010OJ\u0010\u0010P\u001A\u00020$2\u0006\u0010Q\u001A\u00020RH\u0002J\u0018\u0010S\u001A\u00020$2\u0006\u0010)\u001A\u00020\u001C2\u0006\u0010T\u001A\u00020UH\u0002J\u0018\u0010V\u001A\u00020$2\u0006\u0010)\u001A\u00020\u001C2\u0006\u0010W\u001A\u00020XH\u0002J\u0010\u0010Y\u001A\u00020$2\u0006\u0010Z\u001A\u00020<H\u0002R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0005X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0005X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001B\u0010\b\u001A\u00020\t8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\f\u0010\r\u001A\u0004\b\n\u0010\u000BR\u000E\u0010\u000E\u001A\u00020\u000FX\u0082.\u00A2\u0006\u0002\n\u0000R+\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0010\u001A\u00020\u00118B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000E\u0010\u0019\u001A\u00020\u001AX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u001B\u001A\u0004\u0018\u00010\u001CX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001E\u0010\u001D\u001A\u00020\u001E8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"\u00A8\u0006["}, d2 = {"Lnet/daum/android/cafe/activity/popular/view/PopularListFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "lastMonthIndex", "", "lastWeekIndex", "lastDailyIndex", "viewModel", "Lnet/daum/android/cafe/activity/popular/view/PopularFragmentViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/popular/view/PopularFragmentViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "popularListAdapter", "Lnet/daum/android/cafe/activity/popular/adapter/PopularListAdapter;", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentPopularListBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentPopularListBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentPopularListBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "categoryType", "Lnet/daum/android/cafe/model/popular/PopularCategoryType;", "pageCategory", "Lnet/daum/android/cafe/model/popular/PopularCategory;", "adLoaders", "Lnet/daum/android/cafe/activity/popular/usecase/PopularAdLoader;", "getAdLoaders", "()Lnet/daum/android/cafe/activity/popular/usecase/PopularAdLoader;", "setAdLoaders", "(Lnet/daum/android/cafe/activity/popular/usecase/PopularAdLoader;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initObserveViewModel", "updateCategory", "category", "updateDailyCategory", "popularCategory", "updateHeadBackgroundByCategory", "updateHeadContentViewByCategory", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "clearRecyclerPool", "setHeaderOffsetEvent", "setOnClickEvent", "clickPageTitle", "getDialogItem", "", "", "type", "popularCategoryListByType", "", "(Lnet/daum/android/cafe/model/popular/PopularCategoryType;Ljava/util/List;)[Ljava/lang/String;", "openCategorySelectDailyDialog", "dailyCategories", "openCategorySelectWeekDialog", "menuItems", "popularCategories", "([Ljava/lang/String;Ljava/util/List;)V", "openCategorySelectMonthDialog", "showSelectDialog", "Lnet/daum/android/cafe/widget/FlatCafeDialog;", "cafeLayouthangeListener", "Landroid/content/DialogInterface$OnClickListener;", "items", "position", "title", "(Landroid/content/DialogInterface$OnClickListener;[Ljava/lang/String;ILjava/lang/String;)Lnet/daum/android/cafe/widget/FlatCafeDialog;", "onPopularListAction", "action", "Lnet/daum/android/cafe/activity/popular/adapter/PopularListAction;", "onItemClicked", "card", "Lnet/daum/android/cafe/model/popular/PopularCard;", "openArticleView", "content", "Lnet/daum/android/cafe/model/popular/PopularContent;", "openUrl", "link", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularListFragment extends b {
    public static final int $stable;
    public e adLoaders;
    public int q;
    public int r;
    public int s;
    public final l t;
    public PopularListAdapter u;
    public final i v;
    public PopularCategoryType w;
    public PopularCategory x;
    public static final z[] y;

    static {
        PopularListFragment.y = new z[]{a.z(PopularListFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentPopularListBinding;", 0)};
        PopularListFragment.$stable = 8;
    }

    public PopularListFragment() {
        super();
        net.daum.android.cafe.activity.popular.view.PopularListFragment.special..inlined.viewModels.default.1 popularListFragment$special$$inlined$viewModels$default$10 = new U7.a() {
            final U7.a $ownerProducer;

            {
                this.$ownerProducer = a0;
                super(0);
            }

            public final P0 invoke() {
                return (P0)this.$ownerProducer.invoke();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, popularListFragment$special$$inlined$viewModels$default$10);
        this.t = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(PopularFragmentViewModel.class), new U7.a() {
            final l $owner$delegate;

            {
                this.$owner$delegate = l0;
                super(0);
            }

            public final O0 invoke() {
                return FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate).getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, new U7.a(l0) {
            final U7.a $extrasProducer;
            final l $owner$delegate;

            {
                this.$extrasProducer = a0;
                this.$owner$delegate = l0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    if(c0 != null) {
                        return c0;
                    }
                }
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                return r0 != null ? r0.getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
            }
        }, new U7.a(l0) {
            final l $owner$delegate;
            final J $this_viewModels;

            {
                this.$this_viewModels = j0;
                this.$owner$delegate = l0;
                super(0);
            }

            public final J0 invoke() {
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                if(r0 != null) {
                    J0 j00 = r0.getDefaultViewModelProviderFactory();
                    return j00 == null ? this.$this_viewModels.getDefaultViewModelProviderFactory() : j00;
                }
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.v = k.autoCleared(this);
        this.w = PopularCategoryType.CATEGORY_DAILY;
    }

    public static final L0 access$getBinding(PopularListFragment popularListFragment0) {
        return popularListFragment0.n();
    }

    public static final PopularCategoryType access$getCategoryType$p(PopularListFragment popularListFragment0) {
        return popularListFragment0.w;
    }

    public static final String[] access$getDialogItem(PopularListFragment popularListFragment0, PopularCategoryType popularCategoryType0, List list0) {
        return popularListFragment0.o(popularCategoryType0, list0);
    }

    public static final int access$getLastDailyIndex$p(PopularListFragment popularListFragment0) {
        return popularListFragment0.s;
    }

    public static final PopularCategory access$getPageCategory$p(PopularListFragment popularListFragment0) {
        return popularListFragment0.x;
    }

    public static final PopularFragmentViewModel access$getViewModel(PopularListFragment popularListFragment0) {
        return popularListFragment0.p();
    }

    public static final void access$onPopularListAction(PopularListFragment popularListFragment0, j j0) {
        popularListFragment0.getClass();
        if(j0 instanceof net.daum.android.cafe.activity.popular.adapter.c) {
            PopularCategory popularCategory0 = ((net.daum.android.cafe.activity.popular.adapter.c)j0).getCategory();
            PopularCard popularCard0 = ((net.daum.android.cafe.activity.popular.adapter.c)j0).getCard();
            switch(t.$EnumSwitchMapping$1[popularCard0.getCardType().ordinal()]) {
                case 1: {
                    ArticleMeta articleMeta0 = PopularContentKt.toArticleMeta(popularCard0.getContent(), popularCategory0);
                    Bundle bundle0 = ArticleViewFragment.Companion.bundleForPopular(articleMeta0);
                    g.findNavController(popularListFragment0).navigate(T0.popularArticleViewFragment, bundle0);
                    return;
                }
                case 2: 
                case 3: {
                    String s = popularCard0.getContent().getLink();
                    A.checkNotNull(s);
                    Uri uri0 = Uri.parse(s);
                    if(A.areEqual("app", uri0.getQueryParameter("type"))) {
                        f f0 = f.getCafeScheme(uri0);
                        A.checkNotNullExpressionValue(f0, "getCafeScheme(...)");
                        if(f0.isHandleableSchemeUrl()) {
                            f0.startActivityByScheme(popularListFragment0.requireActivity());
                            return;
                        }
                    }
                    if(!N.startsWith$default(s, "kakaotalk:", false, 2, null) && !N.startsWith$default(s, "kakaoplus:", false, 2, null)) {
                        if(!N.startsWith$default(s, "kakaostory:", false, 2, null) && !N.startsWith$default(s, "storylink:", false, 2, null)) {
                            F.openUrl(popularListFragment0.getActivity(), s);
                            return;
                        }
                        F.openUrlOrMarket(popularListFragment0.getActivity(), s, "com.kakao.story");
                        return;
                    }
                    F.openUrlOrMarket(popularListFragment0.getActivity(), s, "com.kakao.talk");
                    return;
                }
                default: {
                    return;
                }
            }
        }
        if(j0 instanceof d) {
            Context context0 = popularListFragment0.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            Long long0 = ((d)j0).getContent().getTableId();
            A.checkNotNull(long0);
            String s1 = ((d)j0).getContent().getPostId();
            A.checkNotNull(s1);
            popularListFragment0.startActivity(p.newIntentForPost$default(OtableActivity.Companion, context0, ((long)long0), s1, OtablePostViewType.POPULAR_TABLE_POST, null, 16, null));
            return;
        }
        if(j0 instanceof net.daum.android.cafe.activity.popular.adapter.f) {
            Context context1 = popularListFragment0.requireContext();
            A.checkNotNullExpressionValue(context1, "requireContext(...)");
            popularListFragment0.startActivity(PopularTableActivity.Companion.newIntent(context1));
            return;
        }
        if(j0 instanceof net.daum.android.cafe.activity.popular.adapter.g) {
            popularListFragment0.n().fragmentPopularAppbar.setExpanded(true);
            popularListFragment0.n().fragmentPopularList.scrollToPosition(0);
            return;
        }
        if(j0 instanceof net.daum.android.cafe.activity.popular.adapter.e) {
            PopularFragmentViewModel.loadList$default(popularListFragment0.p(), ((net.daum.android.cafe.activity.popular.adapter.e)j0).getCategoryType(), ((net.daum.android.cafe.activity.popular.adapter.e)j0).getCategoryId(), ((net.daum.android.cafe.activity.popular.adapter.e)j0).getCategoryPage(), popularListFragment0.getAdLoaders(), false, 16, null);
            return;
        }
        if(j0 instanceof h) {
            popularListFragment0.p().refreshTableList(((h)j0).getPosition(), ((h)j0).getCategoryType().getIndex());
            return;
        }
        if(!(j0 instanceof net.daum.android.cafe.activity.popular.adapter.i)) {
            throw new NoWhenBranchMatchedException();
        }
        popularListFragment0.p().reloadAd(popularListFragment0.getAdLoaders());
    }

    public static final void access$setLastDailyIndex$p(PopularListFragment popularListFragment0, int v) {
        popularListFragment0.s = v;
    }

    public static final q access$showSelectDialog(PopularListFragment popularListFragment0, DialogInterface.OnClickListener dialogInterface$OnClickListener0, String[] arr_s, int v, String s) {
        return popularListFragment0.q(dialogInterface$OnClickListener0, arr_s, v, s);
    }

    public final e getAdLoaders() {
        e e0 = this.adLoaders;
        if(e0 != null) {
            return e0;
        }
        A.throwUninitializedPropertyAccessException("adLoaders");
        return null;
    }

    public final void m() {
        PopularCategoryType popularCategoryType0 = this.w;
        List list0 = this.p().categoryListByType(popularCategoryType0);
        String[] arr_s = this.o(popularCategoryType0, list0);
        if(PopularCategoryType.CATEGORY_DAILY == popularCategoryType0) {
            this.p().showDailyCategoriesDialog(list0);
            net.daum.android.cafe.external.tiara.t.click$default(Section.top, Page.hot_article, Layer.time_option_btn, null, null, null, 56, null);
            return;
        }
        if(PopularCategoryType.CATEGORY_WEEKLY == popularCategoryType0) {
            net.daum.android.cafe.activity.popular.view.r r0 = new net.daum.android.cafe.activity.popular.view.r(this, list0, 0);
            int v = this.r;
            String s = this.getString(Z0.popular_dialog_weekly_title);
            A.checkNotNullExpressionValue(s, "getString(...)");
            this.q(r0, arr_s, v, s);
            net.daum.android.cafe.external.tiara.t.click$default(Section.top, Page.hot_article, Layer.week_option_btn, null, null, null, 56, null);
            return;
        }
        if(PopularCategoryType.CATEGORY_MONTHLY == popularCategoryType0) {
            net.daum.android.cafe.activity.popular.view.r r1 = new net.daum.android.cafe.activity.popular.view.r(this, list0, 1);
            int v1 = this.q;
            String s1 = this.getString(Z0.popular_dialog_monthly_title);
            A.checkNotNullExpressionValue(s1, "getString(...)");
            this.q(r1, arr_s, v1, s1);
            net.daum.android.cafe.external.tiara.t.click$default(Section.top, Page.hot_article, Layer.month_option_btn, null, null, null, 56, null);
        }
    }

    public final L0 n() {
        return (L0)this.v.getValue(this, PopularListFragment.y[0]);
    }

    public final String[] o(PopularCategoryType popularCategoryType0, List list0) {
        String s;
        if(popularCategoryType0 == PopularCategoryType.CATEGORY_DAILY) {
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            int v = 0;
            for(Object object0: list0) {
                if(v < 0) {
                    h0.throwIndexOverflow();
                }
                if(v == 0) {
                    s = this.getString(Z0.popular_realtime);
                }
                else {
                    Context context0 = this.requireContext();
                    A.checkNotNullExpressionValue(context0, "requireContext(...)");
                    s = ((PopularCategory)object0).getDiffToday(context0);
                }
                arrayList0.add(s);
                ++v;
            }
            return (String[])arrayList0.toArray(new String[0]);
        }
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object1: list0) {
            Context context1 = this.requireContext();
            A.checkNotNullExpressionValue(context1, "requireContext(...)");
            arrayList1.add(((PopularCategory)object1).getCategoryTitle(context1));
        }
        return (String[])arrayList1.toArray(new String[0]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        Bundle bundle1 = this.getArguments();
        int v = bundle1 == null ? 0 : bundle1.getInt("position", 0);
        this.w = PopularCategoryType.Companion.byIndex(v);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        L0 l00 = L0.inflate(layoutInflater0);
        A.checkNotNullExpressionValue(l00, "inflate(...)");
        this.v.setValue(this, PopularListFragment.y[0], l00);
        View view0 = this.n().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        this.u = new PopularListAdapter(this.w, new PopularPage(0, null, null, 7, null), new net.daum.android.cafe.activity.popular.read.b(new U7.l() {
            {
                super(1, object0, PopularFragmentViewModel.class, "contains", "contains(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;)Lkotlinx/coroutines/flow/Flow;", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((ReadUnreadCheckable)object0));
            }

            public final kotlinx.coroutines.flow.h invoke(ReadUnreadCheckable readUnreadCheckable0) {
                A.checkNotNullParameter(readUnreadCheckable0, "p0");
                return ((PopularFragmentViewModel)this.receiver).contains(readUnreadCheckable0);
            }
        }, null, 2, null), new U7.l() {
            {
                super(1, object0, PopularListFragment.class, "onPopularListAction", "onPopularListAction(Lnet/daum/android/cafe/activity/popular/adapter/PopularListAction;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((j)object0));
                return L.INSTANCE;
            }

            public final void invoke(j j0) {
                A.checkNotNullParameter(j0, "p0");
                PopularListFragment.access$onPopularListAction(((PopularListFragment)this.receiver), j0);
            }
        });
        int v = z0.dp2px(54);
        int v1 = z0.getStatusBarHeight() + v;
        this.n().fragmentPopularToolbarLayout.getLayoutParams().height = v1;
        this.n().fragmentPopularToolbarWrapper.getLayoutParams().height = v1;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.n().fragmentPopularHiddenbar.getLayoutParams();
        A.checkNotNull(viewGroup$LayoutParams0, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        ((q0.f)viewGroup$LayoutParams0).topMargin = v1;
        L0 l00 = this.n();
        u u0 = new u();  // 初始化器: Landroidx/core/view/b;-><init>()V
        G0.setAccessibilityDelegate(l00.fragmentPopularAppbarTitleImage, u0);
        RecyclerView recyclerView0 = this.n().fragmentPopularList;
        PopularListAdapter popularListAdapter0 = this.u;
        if(popularListAdapter0 == null) {
            A.throwUninitializedPropertyAccessException("popularListAdapter");
            popularListAdapter0 = null;
        }
        recyclerView0.setAdapter(popularListAdapter0);
        L0 l01 = this.n();
        l01.swiperefreshlayout.setProgressViewOffset(true, -100, 100);
        o o0 = new o(this);
        l01.swiperefreshlayout.setOnRefreshListener(o0);
        L0 l02 = this.n();
        PopularListFragment.setHeaderOffsetEvent.1 popularListFragment$setHeaderOffsetEvent$10 = new PopularListFragment.setHeaderOffsetEvent.1(this);
        l02.fragmentPopularAppbar.addOnOffsetChangedListener(popularListFragment$setHeaderOffsetEvent$10);
        L0 l03 = this.n();
        A.checkNotNullExpressionValue(l03.fragmentPopularAppbarDateTitle, "fragmentPopularAppbarDateTitle");
        net.daum.android.cafe.activity.popular.view.n n0 = new net.daum.android.cafe.activity.popular.view.n(this, 1);
        ViewKt.onClick$default(l03.fragmentPopularAppbarDateTitle, 0L, 0, false, false, false, n0, 0x1F, null);
        L0 l04 = this.n();
        y y0 = new y(this, 3);
        l04.fragmentPopularHiddenbar.setOnClickListener(y0);
        this.p().getPopularPageList().observe(this.getViewLifecycleOwner(), new v(new net.daum.android.cafe.activity.popular.view.p(this, 0)));
        this.p().getPopularCategoryList().observe(this.getViewLifecycleOwner(), new v(new net.daum.android.cafe.activity.popular.view.p(this, 1)));
        FlowKt.launchWithLifecycle$default(this.p().getScrollToTop(), this, null, new PopularListFragment.initObserveViewModel.3(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.p().getEvent(), this, null, new PopularListFragment.initObserveViewModel.4(this, null), 2, null);
    }

    public final PopularFragmentViewModel p() {
        return (PopularFragmentViewModel)this.t.getValue();
    }

    public final q q(DialogInterface.OnClickListener dialogInterface$OnClickListener0, String[] arr_s, int v, String s) {
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        m m0 = new m(context0, 0, 2, null).setTitle(s);
        Context context1 = this.requireContext();
        A.checkNotNullExpressionValue(context1, "requireContext(...)");
        return m0.setAdapter(db.m.Companion.create(context1, arr_s, v), dialogInterface$OnClickListener0).addCancelButtonIfAccessibilityEnabled().show();
    }

    public final PopularCategory r(PopularCategory popularCategory0) {
        String s8;
        String s = popularCategory0.getBg();
        if(s != null) {
            L0 l00 = this.n();
            A.checkNotNullExpressionValue(l00.fragmentPopularAppbarBgAfter, "fragmentPopularAppbarBgAfter");
            String s1 = net.daum.android.cafe.image.c.convertImageSize(s, net.daum.android.cafe.image.h.INSTANCE);
            Qb.z z0 = Qb.z.fadeIn$default(new Qb.z(), 0, 1, null);
            s s2 = new s(this, 0);
            Qb.m.loadImage$default(l00.fragmentPopularAppbarBgAfter, s1, z0, null, s2, null, 20, null);
        }
        String s3 = popularCategory0.getTitlebg();
        if(s3 != null) {
            L0 l01 = this.n();
            A.checkNotNullExpressionValue(l01.fragmentPopularAppbarTitleImage, "fragmentPopularAppbarTitleImage");
            String s4 = net.daum.android.cafe.image.c.convertImageSize(s3, net.daum.android.cafe.image.h.INSTANCE);
            Qb.m.loadImage$default(l01.fragmentPopularAppbarTitleImage, s4, null, null, null, null, 30, null);
        }
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        String s5 = popularCategory0.getCategoryTitle(context0);
        L0 l02 = this.n();
        String s6 = this.getResources().getString(Z0.popular_posts);
        l02.fragmentPopularAppbarTitleImage.setContentDescription(s5 + s6);
        this.n().fragmentPopularAppbarDateTitle.setVisibility(0);
        if(popularCategory0.getCategoryType() == PopularCategoryType.CATEGORY_DAILY) {
            L0 l03 = this.n();
            String s7 = this.getString(Z0.popular_daily_appbar_title);
            l03.fragmentPopularAppbarDateTitle.setText(s7);
            L0 l04 = this.n();
            Spanned spanned0 = net.daum.android.cafe.util.z.getTemplateMessage(this.getContext(), Z0.popular_daily_toolbar_title, new String[]{x.toHexColor(u0.h.getColor(this.requireContext(), Q0.type_red))});
            l04.fragmentPopularHiddenbarCurrentDate.setText(spanned0);
        }
        else {
            this.n().fragmentPopularAppbarDateTitle.setText(s5);
            L0 l05 = this.n();
            Spanned spanned1 = net.daum.android.cafe.util.z.getTemplateMessage(this.getContext(), Z0.popular_weekly_toolbar_title, new String[]{x.toHexColor(u0.h.getColor(this.requireContext(), Q0.type_red)), s5});
            l05.fragmentPopularHiddenbarCurrentDate.setText(spanned1);
        }
        TextView textView0 = this.n().fragmentPopularToolbarTitle;
        switch(t.$EnumSwitchMapping$0[popularCategory0.getCategoryType().ordinal()]) {
            case 1: {
                s8 = j0.p(s5, ", ", this.getString(Z0.popular_posts));
                break;
            }
            case 2: {
                s8 = this.getString(Z0.popular_weekly_title);
                break;
            }
            case 3: {
                s8 = this.getString(Z0.popular_monthly_title);
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        Object object0 = null;
        textView0.setText(s8);
        List list0 = this.p().categoryListByType(popularCategory0.getCategoryType());
        for(Object object1: s0.withIndex(list0)) {
            if(A.areEqual(popularCategory0.getId(), ((PopularCategory)((x0)object1).getValue()).getId())) {
                object0 = object1;
                break;
            }
        }
        Integer integer0 = ((x0)object0) == null ? null : ((x0)object0).getIndex();
        if(integer0 != null) {
            this.s = (int)integer0;
            return (PopularCategory)s0.getOrNull(list0, ((int)integer0) + 1);
        }
        return null;
    }

    public final void setAdLoaders(e e0) {
        A.checkNotNullParameter(e0, "<set-?>");
        this.adLoaders = e0;
    }
}

