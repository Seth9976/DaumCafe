package cd;

import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.BannerModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.GuidanceModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.LabelItemModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.LatestPostModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.NativeAdModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.NativeAdPlaceholderModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.PopularTableModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.RecommendTablesItemModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.UnknownTableItemModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel;
import net.daum.android.cafe.v5.domain.model.PostForListModel;
import net.daum.android.cafe.v5.domain.model.RecommendTableItemModel;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.OcafeBanner;
import net.daum.android.cafe.v5.presentation.model.OcafeGuidance;
import net.daum.android.cafe.v5.presentation.model.OcafeLabel;
import net.daum.android.cafe.v5.presentation.model.PopularTable;
import net.daum.android.cafe.v5.presentation.model.RankingPopularTable;
import net.daum.android.cafe.v5.presentation.model.RecommendTable.Companion;
import net.daum.android.cafe.v5.presentation.model.RecommendTable;

public abstract class m {
    public static final l toHomeItem(OcafeMainHomeItemModel ocafeMainHomeItemModel0) {
        A.checkNotNullParameter(ocafeMainHomeItemModel0, "<this>");
        if(ocafeMainHomeItemModel0 instanceof BannerModel) {
            return new a(OcafeBanner.Companion.from(((BannerModel)ocafeMainHomeItemModel0)));
        }
        if(ocafeMainHomeItemModel0 instanceof GuidanceModel) {
            return new b(OcafeGuidance.Companion.from(((GuidanceModel)ocafeMainHomeItemModel0)));
        }
        if(ocafeMainHomeItemModel0 instanceof LabelItemModel) {
            return new d(OcafeLabel.Companion.from(((LabelItemModel)ocafeMainHomeItemModel0)));
        }
        if(ocafeMainHomeItemModel0 instanceof LatestPostModel) {
            PostForListModel postForListModel0 = ((LatestPostModel)ocafeMainHomeItemModel0).getData();
            return new g(((LatestPost)net.daum.android.cafe.v5.presentation.base.b.from$default(LatestPost.Companion, postForListModel0, null, 2, null)));
        }
        if(ocafeMainHomeItemModel0 instanceof NativeAdModel) {
            return new e(((NativeAdModel)ocafeMainHomeItemModel0).getNativeAdBinder(), ((NativeAdModel)ocafeMainHomeItemModel0).getId());
        }
        if(ocafeMainHomeItemModel0 instanceof NativeAdPlaceholderModel) {
            return new f(((NativeAdPlaceholderModel)ocafeMainHomeItemModel0).getId());
        }
        if(ocafeMainHomeItemModel0 instanceof PopularTableModel) {
            return ((PopularTableModel)ocafeMainHomeItemModel0).getCategoryPopularTableType() == null ? new j(PopularTable.Companion.from(((PopularTableModel)ocafeMainHomeItemModel0))) : new h(RankingPopularTable.Companion.from(((PopularTableModel)ocafeMainHomeItemModel0)));
        }
        if(ocafeMainHomeItemModel0 instanceof RecommendTablesItemModel) {
            Iterable iterable0 = ((RecommendTablesItemModel)ocafeMainHomeItemModel0).getRecommendTables();
            Companion recommendTable$Companion0 = RecommendTable.Companion;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(recommendTable$Companion0.from(((RecommendTableItemModel)object0)));
            }
            return new i(arrayList0);
        }
        if(!A.areEqual(ocafeMainHomeItemModel0, UnknownTableItemModel.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        return k.INSTANCE;
    }
}

