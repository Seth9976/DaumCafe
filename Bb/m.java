package Bb;

import Ab.w;
import Bd.c;
import C9.i;
import D9.e;
import Ed.d;
import Nb.f;
import P9.b;
import U7.a;
import U7.l;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.util.Patterns;
import android.view.View;
import android.webkit.JsPromptResult;
import android.widget.EditText;
import androidx.fragment.app.O;
import com.kakao.kphotopicker.util.PermissionUtil;
import e9.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.activity.cafe.home.CafeProfileFragment;
import net.daum.android.cafe.activity.cafe.menu.view.CafeMenuLayout;
import net.daum.android.cafe.activity.cafe.search.SearchContentsFragment;
import net.daum.android.cafe.activity.join.JoinActivity;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.FilterType;
import net.daum.android.cafe.activity.myfeed.subscribe.s;
import net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubTabFragment;
import net.daum.android.cafe.activity.search.result.name.IntegratedNameSearchFilter.SearchTarget;
import net.daum.android.cafe.activity.search.result.name.IntegratedNameSearchFilter.SortOrder;
import net.daum.android.cafe.activity.search.result.name.SearchNameResultFragment;
import net.daum.android.cafe.activity.search.result.post.IntegratedPostSearchFilter.SearchTarget;
import net.daum.android.cafe.activity.search.result.post.IntegratedPostSearchFilter.SortOrder;
import net.daum.android.cafe.activity.search.result.post.SearchPostResultFragment;
import net.daum.android.cafe.activity.select.SelectHotplaceActivity;
import net.daum.android.cafe.activity.setting.SettingActivity;
import net.daum.android.cafe.activity.setting.z;
import net.daum.android.cafe.activity.write.memo.WriteFragment;
import net.daum.android.cafe.dao.base.CafeServerType;
import net.daum.android.cafe.download.CafeDownloadManager;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.UnSubscribed;
import net.daum.android.cafe.favorite.FavoriteToggleType;
import net.daum.android.cafe.favorite.k;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.model.commentwrite.CommentInputData;
import net.daum.android.cafe.model.interest.InterestArticle;
import net.daum.android.cafe.model.interest.InterestArticleResult;
import net.daum.android.cafe.model.openchat.list.OpenChatRoom;
import net.daum.android.cafe.model.schedule.ScheduleData;
import net.daum.android.cafe.model.write.WriteArticleEntity;
import net.daum.android.cafe.schedule.detail.ScheduleDetailActivity;
import net.daum.android.cafe.util.H;
import net.daum.android.cafe.util.Permission;
import net.daum.android.cafe.util.k0;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.v5.domain.model.SuspendProfileModel;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.base.J;
import net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.post.N0;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostFragment;
import pa.u;
import pa.x;
import xd.q;

public final class m implements DialogInterface.OnClickListener {
    public final int b;
    public final Object c;
    public final Object d;

    public m(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        String s = "";
        Object object0 = this.d;
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                w.startWriteArticleActivity(((n)object1).c, ((n)object1).h, ((Board)object0).getFldid(), null, RequestCode.WRITE_ACTIVITY.getCode());
                ((n)object1).c.finish();
                return;
            }
            case 1: {
                A.checkNotNullParameter(dialogInterface0, "dialog");
                ((c)object1).getClass();
                String s1 = ((CommentInputData)object0).getGrpcode();
                A.checkNotNullExpressionValue(s1, "getGrpcode(...)");
                ((c)object1).a(s1);
                d d0 = ((c)object1).e;
                if(d0 != null) {
                    d0.setInputData(((CommentInputData)object0));
                }
                ((c)object1).b.setDefaultState(((CommentInputData)object0), true);
                dialogInterface0.dismiss();
                return;
            }
            case 2: {
                ((i)object1).getClass();
                String s2 = ((String[])object0)[v];
                boolean z = ((i)object1).getString(Z0.open_chat_create_select_secret_code_off).equals(s2);
                if(z) {
                    ((i)object1).v.setText("");
                    ((i)object1).v.setVisibility(8);
                }
                else {
                    ((i)object1).v.setVisibility(0);
                }
                ((i)object1).u.setText(s2);
                ((i)object1).u.setTag(((int)(!z)));
                dialogInterface0.dismiss();
                return;
            }
            case 3: {
                int v1 = ((e)object1).k.findContainingViewHolder(((View)object0)).getAdapterPosition();
                OpenChatRoom openChatRoom0 = (OpenChatRoom)((e)object1).l.e.get(v1);
                ((e)object1).h.hideChatRoom(v1, openChatRoom0);
                t.click(Section.cafe, Page.openchat_list, Layer.exclude_btn);
                dialogInterface0.dismiss();
                return;
            }
            case 4: {
                ((b)object1).getClass();
                dialogInterface0.dismiss();
                H.copy(((Context)object0), ((b)object1).c.getContent(), Z0.chat_message_action_copy_done);
                return;
            }
            case 5: {
                switch(v) {
                    case 0: {
                        Activity activity0 = ((U8.c)object1).a;
                        A.checkNotNull(activity0, "null cannot be cast to non-null type android.app.Activity");
                        if(k0.hasPermissionOrRequest(activity0, Permission.READ_WRITE_SHARED_STORAGE, RequestCode.IMAGE_VIEWER_ACTIVITY.getCode())) {
                            CafeDownloadManager.Companion.newInstance(activity0).download(net.daum.android.cafe.image.c.convertImageSize(((String)object0), net.daum.android.cafe.image.i.INSTANCE));
                        }
                        break;
                    }
                    case 1: {
                        ((U8.c)object1).getClass();
                        CafeDownloadManager.Companion.newInstance(((U8.c)object1).a).downloadAndShareImage(net.daum.android.cafe.image.c.convertImageSize(((String)object0), net.daum.android.cafe.image.i.INSTANCE));
                    }
                }
                dialogInterface0.dismiss();
                return;
            }
            case 6: {
                PermissionUtil.showPermissionDialog$lambda$5(((Context)object1), ((a)object0), dialogInterface0, v);
                return;
            }
            case 7: {
                ((g)object1).m.moveArticle(((Board)((List)object0).get(v)).getFldid());
                dialogInterface0.dismiss();
                return;
            }
            case 8: {
                ((ScheduleDetailActivity)object1).getClass();
                dialogInterface0.dismiss();
                boolean z1 = ((q)dialogInterface0).isChecked();
                ((ScheduleDetailActivity)object1).t.removeItem(z1, ((ScheduleData)object0));
                return;
            }
            case 9: {
                ((ib.e)object1).getClass();
                dialogInterface0.dismiss();
                InterestArticleResult interestArticleResult0 = new InterestArticleResult(((InterestArticle)object0).getGrpcode(), ((InterestArticle)object0).getFldid(), ((InterestArticle)object0).getDataid(), false);
                ((ib.e)object1).j.deleteInterestArticleList(interestArticleResult0);
                return;
            }
            case 10: {
                A.checkNotNullParameter(dialogInterface0, "dialog");
                if(v == 0) {
                    t.click$default(Section.cafe, Page.cafe_profile, Layer.keyword, null, null, null, 56, null);
                    Context context0 = ((CafeProfileFragment)object1).getContext();
                    SettingActivity.Companion.intent(context0).fragmentType(CafeFragmentType.KEYWORD_NOTI_SETTING).grpCode(((CafeDataModel)object0).getCafeInfo().getGrpcode()).start();
                }
                else {
                    t.click$default(Section.cafe, Page.cafe_profile, Layer.hotplace, null, null, null, 56, null);
                    Context context1 = ((CafeProfileFragment)object1).getContext();
                    SelectHotplaceActivity.Companion.intent(context1).flags(0x24000000).setPushOffAlert(true).setCafe(((CafeDataModel)object0).toCafe()).startForResult(RequestCode.SELECT_HOTPLY.getCode());
                }
                dialogInterface0.dismiss();
                return;
            }
            case 11: {
                A.checkNotNullParameter(dialogInterface0, "innerDialog");
                O o0 = ((CafeProfileFragment)object1).getActivity();
                if(o0 != null) {
                    f f0 = new f(o0, 5, ((String)object0), ((CafeProfileFragment)object1));
                    Aa.b b0 = new Aa.b(24, ((CafeProfileFragment)object1), ((String)object0));
                    LoginFacade.INSTANCE.startLoginWithShowDialogWhenError(o0, f0, b0);
                }
                dialogInterface0.dismiss();
                return;
            }
            case 12: {
                String s3 = ((net.daum.android.cafe.favorite.a)object1).getGrpCode();
                String s4 = ((net.daum.android.cafe.favorite.a)object1).getGrpId();
                String s5 = ((net.daum.android.cafe.favorite.a)object1).getFldId();
                net.daum.android.cafe.favorite.a a0 = new net.daum.android.cafe.favorite.a(UnSubscribed.INSTANCE, FavoriteToggleType.Subscribe, s3, s4, s5);
                ((CafeMenuLayout)object0).getClass();
                k k0 = new k(a0);
                Context context2 = ((CafeMenuLayout)object0).getContext();
                A.checkNotNullExpressionValue(context2, "getContext(...)");
                k0.checkThenAction(context2, new Aa.b(25, ((CafeMenuLayout)object0), a0));
                k0.sendTiara();
                dialogInterface0.dismiss();
                return;
            }
            case 13: {
                O o1 = ((SearchContentsFragment)object1).getActivity();
                if(o1 != null) {
                    String s6 = SearchContentsFragment.access$getGrpCode(((SearchContentsFragment)object1));
                    o1.startActivityForResult(JoinActivity.Companion.newIntent(((Context)object0), s6), RequestCode.JOIN_ACTIVITY.getCode());
                }
                dialogInterface0.dismiss();
                return;
            }
            case 14: {
                dialogInterface0.dismiss();
                ((NoticeCafeActionSubTabFragment)object1).m().deleteAction(((ArrayList)object0), ((NoticeCafeActionSubTabFragment)object1).getAdapter().isSelectedAll());
                return;
            }
            case 15: {
                dialogInterface0.dismiss();
                ((net.daum.android.cafe.activity.notice.ocafe.n)object1).deleteList(((ArrayList)object0));
                return;
            }
            case 16: {
                IntegratedNameSearchFilter.SortOrder integratedNameSearchFilter$SortOrder0 = (IntegratedNameSearchFilter.SortOrder)((IntegratedNameSearchFilter.SearchTarget)object0).getUsedSortOrders().get(v);
                ((SearchNameResultFragment)object1).n().setSearchSortOrder(integratedNameSearchFilter$SortOrder0);
                CafeBaseFragment.clickCode$default(((SearchNameResultFragment)object1), integratedNameSearchFilter$SortOrder0.toLayer(), null, null, null, 14, null);
                dialogInterface0.dismiss();
                return;
            }
            case 17: {
                IntegratedPostSearchFilter.SortOrder integratedPostSearchFilter$SortOrder0 = (IntegratedPostSearchFilter.SortOrder)((IntegratedPostSearchFilter.SearchTarget)object0).getUsedSortOrders().get(v);
                ((SearchPostResultFragment)object1).n().setSearchSortOrder(integratedPostSearchFilter$SortOrder0);
                Layer layer0 = integratedPostSearchFilter$SortOrder0.toLayer();
                if(layer0 != null) {
                    CafeBaseFragment.clickCode$default(((SearchPostResultFragment)object1), layer0, null, null, null, 14, null);
                }
                dialogInterface0.dismiss();
                return;
            }
            case 18: {
                String s7 = ((EditText)object1).getText().toString();
                if(!Patterns.WEB_URL.matcher("https://" + s7 + ".daum.net/mcafe/api/").matches()) {
                    x0.showToast(((z)object0).getContext(), "URL 형식이 잘못 되었습니다.");
                    ((z)object0).o();
                    return;
                }
                net.daum.android.cafe.dao.base.b.INSTANCE.setCustomCafeServerPrefix(s7);
                ((z)object0).m(CafeServerType.CUSTOM.ordinal());
                ((z)object0).n();
                return;
            }
            case 19: {
                A.checkNotNullParameter(dialogInterface0, "dialog");
                dialogInterface0.dismiss();
                x0.showToast(((Context)object1), Z0.WriteFragment_toast_cancel);
                ((WriteFragment)object0).m();
                return;
            }
            case 20: {
                A.checkNotNullParameter(dialogInterface0, "dialog");
                ((WriteFragment)object1).getClass();
                ((WriteFragment)object1).x = ((WriteArticleEntity)object0).getTempArticleId();
                v v2 = ((WriteFragment)object1).s;
                if(v2 != null) {
                    v2.setContents(((WriteArticleEntity)object0));
                }
                v v3 = ((WriteFragment)object1).s;
                if(v3 != null) {
                    v3.setTemporaryArticle(true);
                }
                dialogInterface0.dismiss();
                return;
            }
            case 21: {
                A.checkNotNullParameter(dialogInterface0, "dialog");
                ((CafeDownloadManager)object1).a(((List)object0), true);
                dialogInterface0.dismiss();
                return;
            }
            case 22: {
                ((l)object1).invoke(((E)object0).getOnOk());
                dialogInterface0.dismiss();
                return;
            }
            case 23: {
                ((l)object1).invoke(((J)object0));
                dialogInterface0.dismiss();
                return;
            }
            case 24: {
                ((OtableSuspendProfileListFragment)object1).p().unsuspendProfile(((SuspendProfileModel)object0));
                dialogInterface0.dismiss();
                return;
            }
            case 25: {
                OtablePostFragment.access$getViewModel(((OtablePostFragment)object1)).requestNoticePost(!((N0)object0).isRegisteredInThisPost());
                dialogInterface0.dismiss();
                return;
            }
            case 26: {
                A.checkNotNullParameter(((Vd.a)object0), "$binding");
                ((JsPromptResult)object1).confirm(((Vd.a)object0).description.getText().toString());
                return;
            }
            case 27: {
                ((s)((u)object1).c).onDeleteFromMyFeedClicked(((qa.g)object0));
                dialogInterface0.dismiss();
                return;
            }
            case 28: {
                FilterType filterType0 = FilterType.KEYWORD;
                if(v != 0) {
                    s = ((String[])object1)[v];
                }
                ((x)object0).c.invoke(filterType0, s);
                dialogInterface0.dismiss();
                return;
            }
            default: {
                if(((DialogInterface.OnClickListener)object1) != null) {
                    ((DialogInterface.OnClickListener)object1).onClick(dialogInterface0, ((xd.m)object0).c.getCheckedItem());
                }
            }
        }
    }
}

