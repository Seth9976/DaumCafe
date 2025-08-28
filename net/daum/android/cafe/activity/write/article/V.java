package net.daum.android.cafe.activity.write.article;

import U7.l;
import Xa.B;
import Xa.c;
import Yb.g;
import androidx.fragment.app.Q0;
import androidx.lifecycle.V;
import bc.a;
import com.kakao.keditor.R.string;
import com.kakao.keditor.plugin.itemspec.paragraph.ParagraphItemSpec;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.BooleanRef;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.select.fragment.adapter.type.k;
import net.daum.android.cafe.model.Board.HeadConts;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafesAndFavoriteTables;

public final class v implements l {
    public final int b;
    public final Object c;

    public v(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        List list0;
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                return CafeWriteArticleActivity.hasHtmlItemInEditor.1.invokeSuspend$lambda$1(((Ref.BooleanRef)object1), ((List)object0));
            }
            case 1: {
                A.checkNotNullParameter(((ParagraphItemSpec)object0), "it");
                ((ParagraphItemSpec)object0).setPlaceholderRes((((Board)object1).isNickcover() ? Z0.setting_item_nickcover_board_desc : string.common_input_hint));
                return L.INSTANCE;
            }
            case 2: {
                Throwable throwable0 = (Throwable)object0;
                ((CafeWriteArticleViewModel)object1).tryEmit(((CafeWriteArticleViewModel)object1).M, d.INSTANCE);
                return L.INSTANCE;
            }
            case 3: {
                if(((Board)object0) == null) {
                    list0 = h0.emptyList();
                }
                else {
                    HeadConts board$HeadConts0 = ((Board)object0).getHeadConts();
                    if(board$HeadConts0 == null) {
                        list0 = h0.emptyList();
                    }
                    else {
                        list0 = board$HeadConts0.getHeadCont();
                        if(list0 == null) {
                            list0 = h0.emptyList();
                        }
                    }
                }
                ((V)object1).setValue(list0);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((g)object0), "it");
                ((WriteCafeSelectActivity)object1).getClass();
                B b0 = B.Companion.builder().build(CafesAndFavoriteTables.class);
                A.checkNotNull(b0, "null cannot be cast to non-null type net.daum.android.cafe.activity.select.fragment.CafesAndTableSearchableSelectFragment");
                ((c)b0).setTitle(((WriteCafeSelectActivity)object1).getResources().getString(Z0.WriteFragment_select_cafe_and_tables));
                ((c)b0).setSearchFieldHint(((WriteCafeSelectActivity)object1).getResources().getString(Z0.HotplyNotiSettingFragment_search_cafe));
                ((c)b0).setLoaderAndAdapter(((f0)((WriteCafeSelectActivity)object1).x.getValue(((WriteCafeSelectActivity)object1), WriteCafeSelectActivity.z[0])), new k(new X(((c)b0), ((WriteCafeSelectActivity)object1), 0), new X(((c)b0), ((WriteCafeSelectActivity)object1), 1)));
                Q0 q00 = ((WriteCafeSelectActivity)object1).getSupportFragmentManager().beginTransaction();
                A.checkNotNullExpressionValue(q00, "beginTransaction(...)");
                q00.replace(T0.activity_write_cafe_select, ((c)b0), "cafeSearchableSelectFragment");
                try {
                    q00.commitAllowingStateLoss();
                }
                catch(Exception exception0) {
                    a.e(exception0);
                }
                return L.INSTANCE;
            }
        }
    }
}

