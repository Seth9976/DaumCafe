package net.daum.android.cafe.v5.presentation.screen.otable.search;

import U7.l;
import android.content.Context;
import androidx.navigation.fragment.g;
import java.util.ArrayList;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.i0;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.N;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.search.result.post.y;
import net.daum.android.cafe.extension.K;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.M;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.b;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.c;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.d;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.e;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.f;
import xd.m;

public final class k implements l {
    public final int b;
    public final OtableSearchCommentsResultFragment c;

    public k(OtableSearchCommentsResultFragment otableSearchCommentsResultFragment0, int v) {
        this.b = v;
        this.c = otableSearchCommentsResultFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        OtableSearchCommentsResultFragment otableSearchCommentsResultFragment0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((j)object0), "it");
                if(((j)object0).getNeedFirstLoad()) {
                    otableSearchCommentsResultFragment0.refresh();
                }
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((f)object0), "it");
                OtableSearchCommentsResultFragment otableSearchCommentsResultFragment1 = this.c;
                if(((f)object0) instanceof e) {
                    OcafeCommentSearchFilter.SortOrder ocafeCommentSearchFilter$SortOrder0 = ((e)(((f)object0))).getSortOrder();
                    otableSearchCommentsResultFragment1.getClass();
                    a a0 = OcafeCommentSearchFilter.SortOrder.getEntries();
                    ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(a0, 10));
                    for(Object object1: a0) {
                        arrayList0.add(otableSearchCommentsResultFragment1.getString(((OcafeCommentSearchFilter.SortOrder)object1).getDescRes()));
                    }
                    String[] arr_s = (String[])arrayList0.toArray(new String[0]);
                    Context context0 = otableSearchCommentsResultFragment1.requireContext();
                    A.checkNotNullExpressionValue(context0, "requireContext(...)");
                    m m0 = new m(context0, 0, 2, null).setTitle(Z0.OtableSearchFragment_select_order);
                    Context context1 = otableSearchCommentsResultFragment1.requireContext();
                    A.checkNotNullExpressionValue(context1, "requireContext(...)");
                    m0.setAdapter(db.m.Companion.create(context1, arr_s, ocafeCommentSearchFilter$SortOrder0.ordinal()), new I(otableSearchCommentsResultFragment1, 2)).show();
                    CafeBaseFragment.clickCode$default(otableSearchCommentsResultFragment1, Layer.comment_sorting_option_2, null, null, null, 14, null);
                    return L.INSTANCE;
                }
                if(((f)object0) instanceof net.daum.android.cafe.v5.presentation.screen.otable.search.composable.a) {
                    y y0 = ((net.daum.android.cafe.v5.presentation.screen.otable.search.composable.a)(((f)object0))).getSearchedComment();
                    otableSearchCommentsResultFragment1.getClass();
                    K.navigateSafely$default(g.findNavController(otableSearchCommentsResultFragment1), T0.action_otableSearchResultFragment_to_otableCommentsFragment, M.bundle$default(OtableCommentsFragment.Companion, y0.getPostId(), y0.getCommentId(), null, null, 12, null), null, 4, null);
                    CafeBaseFragment.clickCode$default(otableSearchCommentsResultFragment1, Layer.search_comment, null, null, null, 14, null);
                    return L.INSTANCE;
                }
                if(((f)object0) instanceof c) {
                    ((OtableSearchResultViewModel)otableSearchCommentsResultFragment1.w.getValue()).requestVerification();
                    return L.INSTANCE;
                }
                if(((f)object0) instanceof b) {
                    ((OtableSearchResultViewModel)otableSearchCommentsResultFragment1.w.getValue()).requestLogin();
                    return L.INSTANCE;
                }
                if(!(((f)object0) instanceof d)) {
                    throw new NoWhenBranchMatchedException();
                }
                otableSearchCommentsResultFragment1.refresh();
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((p)object0), "factory");
                long v = otableSearchCommentsResultFragment0.requireTableId();
                String s = otableSearchCommentsResultFragment0.requireArguments().getString("EXTRA_SEARCH_KEYWORD");
                A.checkNotNull(s);
                return ((N)(((p)object0))).create(v, s);
            }
        }
    }
}

