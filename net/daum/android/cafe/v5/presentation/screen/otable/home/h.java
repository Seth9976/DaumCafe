package net.daum.android.cafe.v5.presentation.screen.otable.home;

import Ib.D0;
import Qb.m;
import Qb.z;
import U7.l;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.A0;
import androidx.fragment.app.O;
import androidx.navigation.fragment.g;
import kd.c;
import kd.d;
import kd.e;
import kd.f;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.select.fragment.adapter.type.a;
import net.daum.android.cafe.extension.C;
import net.daum.android.cafe.extension.K;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.X;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.f0;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.favorite.FavoriteToggleType;
import net.daum.android.cafe.favorite.k;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.OtableDetailsKt;
import net.daum.android.cafe.v5.presentation.model.OtableHome;
import net.daum.android.cafe.v5.presentation.model.TableRestrictedType;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.screen.drawer.b;
import net.daum.android.cafe.v5.presentation.screen.drawer.q;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel;
import net.daum.android.cafe.widget.FavoriteButton;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public final class h implements l {
    public final int b;
    public final OtableHomeFragment c;

    public h(OtableHomeFragment otableHomeFragment0, int v) {
        this.b = v;
        this.c = otableHomeFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        int v1;
        boolean z = false;
        b b0 = null;
        OtableHomeFragment otableHomeFragment0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((kd.h)object0), "it");
                otableHomeFragment0.getClass();
                d d0 = d.INSTANCE;
                if(A.areEqual(((kd.h)object0), d0)) {
                    OtableHomeFragment.m(Layer.quickmenu_btn);
                }
                else {
                    if(A.areEqual(((kd.h)object0), f.INSTANCE)) {
                        K.navigateSafely$default(g.findNavController(otableHomeFragment0), T0.action_otableHomeFragment_to_otableSearchFragment, null, null, 6, null);
                        OtableHomeFragment.m(Layer.search_btn);
                        otableHomeFragment0.getMainTabBarController().toggleOrGone(A.areEqual(((kd.h)object0), d0));
                        return L.INSTANCE;
                    }
                    if(A.areEqual(((kd.h)object0), kd.g.INSTANCE)) {
                        otableHomeFragment0.p().requestWrite();
                        OtableHomeFragment.m(Layer.write_btn);
                        otableHomeFragment0.getMainTabBarController().toggleOrGone(A.areEqual(((kd.h)object0), d0));
                        return L.INSTANCE;
                    }
                    if(A.areEqual(((kd.h)object0), e.INSTANCE)) {
                        otableHomeFragment0.p().otableHomeTabRefreshed();
                        OtableHomeFragment.m(Layer.refresh_btn_3);
                    }
                    else if(A.areEqual(((kd.h)object0), c.INSTANCE)) {
                        nd.c c0 = new nd.c();
                        c0.setOnSelectInviteToKakaoTalk(new OtableHomeFragment.onOtableHomeTabAction.1.1(otableHomeFragment0));
                        c0.setOnSelectShareUrl(new OtableHomeFragment.onOtableHomeTabAction.1.2(otableHomeFragment0));
                        c0.setOnSelectReportTestNotAllowed(new OtableHomeFragment.onOtableHomeTabAction.1.3(otableHomeFragment0));
                        A0 a00 = otableHomeFragment0.getChildFragmentManager();
                        A.checkNotNullExpressionValue(a00, "getChildFragmentManager(...)");
                        c0.show(a00, nd.c.Companion.getTAG());
                        OtableHomeFragment.m(Layer.more_btn_3);
                    }
                    else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                otableHomeFragment0.getMainTabBarController().toggleOrGone(A.areEqual(((kd.h)object0), d0));
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                O o0 = otableHomeFragment0.getActivity();
                if(o0 instanceof b) {
                    b0 = (b)o0;
                }
                if(b0 != null) {
                    b0.openDrawer(0x800005);
                }
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                otableHomeFragment0.getClass();
                ((OcafeFavoriteViewModel)otableHomeFragment0.s.getValue(otableHomeFragment0, OtableHomeFragment.y[0])).toggleNewPostAlim(otableHomeFragment0.n().getTableId(), ((FavoriteState)((i)otableHomeFragment0.p().getFavoriteStateFlow()).getValue()));
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                long v = this.c.n().getTableId();
                Object object1 = ((i)this.c.p().getFavoriteStateFlow()).getValue();
                k k0 = new k(new net.daum.android.cafe.favorite.e(((FavoriteState)object1), FavoriteToggleType.Favorite, v));
                Context context0 = this.c.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                k0.checkThenAction(context0, new q(this.c, v, ((FavoriteState)object1), 2));
                return L.INSTANCE;
            }
            case 4: {
                otableHomeFragment0.n().updateJoinedProfile();
                A.checkNotNull(((OtableHome)object0));
                boolean z1 = ((OtableHome)object0).isNotRestricted();
                View view0 = otableHomeFragment0.o().navigationBar.findButtonByType(NavigationButtonType.FAVORITE);
                if(view0 instanceof FavoriteButton) {
                    b0 = (FavoriteButton)view0;
                }
                if(b0 != null) {
                    ViewKt.setVisibleOrGone(((View)b0), z1);
                }
                ViewKt.setVisibleOrGone(otableHomeFragment0.o().ctlProfileInfo, z1);
                ViewKt.setVisibleOrGone(otableHomeFragment0.o().ctlProfileRestricted, !z1);
                if(((OtableHome)object0).isNotRestricted()) {
                    D0 d00 = otableHomeFragment0.o();
                    Context context1 = otableHomeFragment0.requireContext();
                    A.checkNotNullExpressionValue(context1, "requireContext(...)");
                    String s = ((OtableHome)object0).getTable().tableName(context1);
                    d00.navigationBar.setTitleText(s);
                    D0 d01 = otableHomeFragment0.o();
                    A.checkNotNullExpressionValue(d01.ivTableProfileIcon, "ivTableProfileIcon");
                    String s1 = ((OtableHome)object0).getTable().getImage().getMedium();
                    z z2 = z.Companion.getBorderCircle().placeholder(S0.img_placeholder_table_oval_75_75);
                    m.loadImage$default(d01.ivTableProfileIcon, s1, z2, null, null, null, 28, null);
                    ImageView imageView0 = otableHomeFragment0.o().ivBadgeCertified;
                    if(((OtableHome)object0).getTable().getTableType() == TableType.Certified) {
                        z = true;
                    }
                    ViewKt.setVisibleOrGone(imageView0, z);
                    D0 d02 = otableHomeFragment0.o();
                    Context context2 = otableHomeFragment0.requireContext();
                    A.checkNotNullExpressionValue(context2, "requireContext(...)");
                    String s2 = ((OtableHome)object0).getTable().tableName(context2);
                    d02.tvTableName.setText(s2);
                    D0 d03 = otableHomeFragment0.o();
                    A.checkNotNullExpressionValue(d03.tvTableDescription, "tvTableDescription");
                    String s3 = ((OtableHome)object0).getTable().getDescription();
                    X.setTextWithCafeLinkify(d03.tvTableDescription, s3);
                    D0 d04 = otableHomeFragment0.o();
                    String s4 = otableHomeFragment0.getString(Z0.table_guest_count, new Object[]{x.getFormattedCountWithMaxAppendUnit(((OtableHome)object0).getTable().getGuestCount(), 0x98967F)});
                    d04.tvTableCountInfoGuest.setText(s4);
                    D0 d05 = otableHomeFragment0.o();
                    String s5 = otableHomeFragment0.getString(Z0.table_favorite_user_count, new Object[]{x.getFormattedCountWithMax(((OtableHome)object0).getTable().getFavoriteUserCount(), 0x98967F)});
                    d05.tvTableCountInfoFavoriteUser.setText(s5);
                    D0 d06 = otableHomeFragment0.o();
                    String s6 = otableHomeFragment0.getString(Z0.table_post_count, new Object[]{C.getFormattedCount(((OtableHome)object0).getTable().getPostCount())});
                    d06.tvTableCountInfoPost.setText(s6);
                    return L.INSTANCE;
                }
                TableRestrictedType tableRestrictedType0 = ((OtableHome)object0).getRestrictedType();
                A.checkNotNull(tableRestrictedType0);
                boolean z3 = OtableDetailsKt.isCreator(((OtableHome)object0).getUserTableSettings());
                otableHomeFragment0.o().navigationBar.setTitleText(Z0.OtableHomeFragment_restricted_table_I2_title);
                TextView textView0 = otableHomeFragment0.o().tvProfileRestrictedDesc;
                if(tableRestrictedType0.isTemporaryRestricted()) {
                    v1 = Z0.OtableHomeFragment_restricted_table_I1_desc;
                }
                else {
                    v1 = z3 ? Z0.OtableHomeFragment_restricted_table_I2_desc_creator : Z0.OtableHomeFragment_restricted_table_I2_desc;
                }
                textView0.setText(v1);
                boolean z4 = !tableRestrictedType0.isTemporaryRestricted() && z3;
                ViewKt.setVisibleOrGone(otableHomeFragment0.o().btnGoToModify, z4);
                D0 d07 = otableHomeFragment0.o();
                int v2 = d07.btnGoToRelatedContent.getPaintFlags();
                d07.btnGoToRelatedContent.setPaintFlags(v2 | 8);
                ViewKt.setVisibleOrGone(d07.btnGoToRelatedContent, !z4);
                A.checkNotNull(d07.btnGoToRelatedContent);
                a a0 = new a(29, otableHomeFragment0, tableRestrictedType0);
                ViewKt.onClick$default(d07.btnGoToRelatedContent, 0L, 0, false, false, false, a0, 0x1F, null);
                otableHomeFragment0.p().setBottomTabBarMoreEnabled(false);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((net.daum.android.cafe.v5.presentation.screen.otable.home.q)object0), "factory");
                return ((f0)(((net.daum.android.cafe.v5.presentation.screen.otable.home.q)object0))).create(otableHomeFragment0.requireTableId());
            }
        }
    }
}

