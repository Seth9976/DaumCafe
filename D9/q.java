package D9;

import A7.g;
import Na.c;
import P8.p;
import Pa.f;
import Q8.r;
import Q8.t;
import U7.a;
import U7.l;
import android.content.Context;
import androidx.fragment.app.O;
import androidx.lifecycle.X;
import androidx.recyclerview.widget.LinearLayoutManager;
import ib.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.M;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.PendingJoinActivity;
import net.daum.android.cafe.activity.cafe.articlelist.ArticleListViewModel;
import net.daum.android.cafe.activity.cafe.home.base.CafeHomeViewModel;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.j;
import net.daum.android.cafe.activity.myfeed.bookmark.BookmarkViewModel;
import net.daum.android.cafe.activity.myfeed.bookmark.DeleteApiSuccess;
import net.daum.android.cafe.activity.myfeed.state.LoadingStatus;
import net.daum.android.cafe.activity.profile.C;
import net.daum.android.cafe.activity.profile.v;
import net.daum.android.cafe.activity.search.suggest.i;
import net.daum.android.cafe.activity.write.article.data.dto.DeleteDraftsResult;
import net.daum.android.cafe.activity.write.article.draftlist.Mode;
import net.daum.android.cafe.activity.write.article.draftlist.m;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.block.AddBlockResult;
import net.daum.android.cafe.model.block.Block;
import net.daum.android.cafe.model.block.BlockMember;
import net.daum.android.cafe.model.block.entity.Unblock;
import net.daum.android.cafe.model.bookmark.Bookmark;
import net.daum.android.cafe.model.bookmark.ListBookmarksResult;
import net.daum.android.cafe.model.bookmark.ListTagsResult;
import net.daum.android.cafe.model.bookmark.TagBookmark;
import net.daum.android.cafe.model.cafesearch.SuggestResult;
import net.daum.android.cafe.model.interest.InterestArticleResult;
import net.daum.android.cafe.model.legacy.SavedBoard;
import net.daum.android.cafe.model.myfeed.MyFeedResult;
import net.daum.android.cafe.model.openchat.list.OpenChatJoinRequestResult;
import net.daum.android.cafe.model.openchat.list.OpenChatRoom;
import net.daum.android.cafe.model.profile.Member;
import net.daum.android.cafe.model.schedule.ScheduleCategory;
import net.daum.android.cafe.model.schedule.ScheduleCategoryList;
import net.daum.android.cafe.model.schedule.ScheduleData;
import net.daum.android.cafe.model.schedule.ScheduleInfo;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class q implements g {
    public final int b;
    public final Object c;
    public final Object d;

    public q(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        ArrayList arrayList1;
        ArrayList arrayList0;
        Integer integer0 = null;
        Object object1 = this.d;
        Object object2 = this.c;
        switch(this.b) {
            case 0: {
                ((s)object2).getClass();
                String s = ((OpenChatJoinRequestResult)object0).getOpenChatJoin().getAosJoinKey();
                ((s)object2).a.launchOpenChat(((OpenChatRoom)object1).getAosUrl() + s);
                return;
            }
            case 1: {
                RequestResult requestResult0 = (RequestResult)object0;
                ((c)object2).c.onUpdateProfileImage(((String)object1));
                ((c)object2).b.dismiss();
                return;
            }
            case 2: {
                RequestResult requestResult1 = (RequestResult)object0;
                ((c)object2).c.onUpdateMemberInfo(((Member)object1));
                ((c)object2).b.dismiss();
                return;
            }
            case 3: {
                A.checkNotNull(((Throwable)object0));
                x0.showToast(((Context)object2), ((p)object1).a.getRequestFailureResId(((Throwable)object0)));
                return;
            }
            case 4: {
                A.checkNotNull(((Throwable)object0));
                ((l)object2).invoke(((Throwable)object0));
                ((Pa.c)object1).c.set(true);
                return;
            }
            case 5: {
                A.checkNotNull(((Throwable)object0));
                ((l)object2).invoke(((Throwable)object0));
                ((f)object1).c.set(true);
                return;
            }
            case 6: {
                A.checkNotNull(((Throwable)object0));
                ((l)object2).invoke(((Throwable)object0));
                ((Pa.g)object1).c.set(true);
                return;
            }
            case 7: {
                if(((U8.l)object2) != null) {
                    ((U8.l)object2).blockMemberFromArticleSuccess(((Article)object1).getUserid(), new Block(((AddBlockResult)object0).getBlockId()));
                }
                return;
            }
            case 8: {
                Articles articles0 = (Articles)object0;
                x0.showToast(((O)object2), Z0.DeleteArticleExecutor_toast_delete_success);
                ((a)object1).invoke();
                return;
            }
            case 9: {
                if(((Throwable)object0) instanceof NestedCafeException) {
                    String s1 = ((NestedCafeException)(((Throwable)object0))).getInternalResultCode();
                    A.checkNotNullExpressionValue(s1, "getInternalResultCode(...)");
                    Integer integer1 = M.toIntOrNull(s1);
                    if(integer1 != null && ((int)integer1) == 60100) {
                        int v = Z0.article_spam_process_fail_admin;
                        ((r)object2).getClass();
                        r.a(((O)object1), v);
                        return;
                    }
                    if((integer1 == null || ((int)integer1) != 60006) && (integer1 == null || ((int)integer1) != 60008)) {
                        int v1 = Z0.spam_process_fail_common;
                        ((r)object2).getClass();
                        r.a(((O)object1), v1);
                        return;
                    }
                    int v2 = Z0.article_spam_process_fail_aleady_removed;
                    ((r)object2).getClass();
                    r.a(((O)object1), v2);
                    return;
                }
                int v3 = Z0.spam_process_fail_common;
                ((r)object2).getClass();
                r.a(((O)object1), v3);
                return;
            }
            case 10: {
                A.checkNotNull(((Throwable)object0));
                x0.showToast(((O)object2), ((t)object1).a.getRequestFailureResId(((Throwable)object0)));
                return;
            }
            case 11: {
                ((g)object2).accept(((Articles)object0));
                List list1 = ((Articles)object0).getArticle();
                A.checkNotNullExpressionValue(list1, "getArticle(...)");
                Article article0 = (Article)s0.lastOrNull(list1);
                if(article0 != null) {
                    integer0 = article0.getDataid();
                }
                ((i9.c)object1).h = integer0;
                return;
            }
            case 12: {
                RequestResult requestResult2 = (RequestResult)object0;
                ((b)object2).b.dismiss();
                String s2 = ((InterestArticleResult)object1).getDisplayToastMessage(((b)object2).a);
                x0.showToast(((b)object2).a, s2);
                jb.a a0 = ((b)object2).c;
                if(a0 != null) {
                    a0.onDeleteInterestArticle(((InterestArticleResult)object1));
                }
                return;
            }
            case 13: {
                ((kc.f)object2).n = (ScheduleInfo)object0;
                List list2 = ((ScheduleInfo)object0).getCategories();
                ((kc.f)object2).o = list2;
                list2.add(0, ((kc.f)object2).p);
                ((lc.l)((kc.f)object2).g).updateScheduleInfo(((ScheduleInfo)object0));
                if(((Runnable)object1) != null) {
                    ((Runnable)object1).run();
                }
                String s3 = ((kc.f)object2).c;
                if(!z.isEmpty(s3)) {
                    SavedBoard savedBoard0 = new SavedBoard();
                    savedBoard0.setUserid(((ScheduleInfo)object0).getUserid());
                    savedBoard0.setGrpcode(((kc.f)object2).a);
                    savedBoard0.setFldid(((kc.f)object2).b);
                    savedBoard0.setFldname(s3);
                    savedBoard0.setFldtype("Q");
                    kc.c c0 = new kc.c(((kc.f)object2), 3);
                    ((kc.f)object2).j.addRecentBoard(savedBoard0, c0);
                }
                return;
            }
            case 14: {
                RequestResult requestResult3 = (RequestResult)object0;
                ((PendingJoinActivity)object2).s.dismiss();
                ((PendingJoinActivity)object2).h();
                if("allow".equals(((String)object1))) {
                    x0.showToast(((PendingJoinActivity)object2), Z0.PendingJoinActivity_allow);
                    return;
                }
                x0.showToast(((PendingJoinActivity)object2), Z0.PendingJoinActivity_deny);
                return;
            }
            case 15: {
                RequestResult requestResult4 = (RequestResult)object0;
                ((ArticleListViewModel)object2).removeBlockMapThenUpdate(((Unblock)object1).getUserId());
                return;
            }
            case 16: {
                RequestResult requestResult5 = (RequestResult)object0;
                String s4 = ((Unblock)object1).getUserId();
                ((CafeHomeViewModel)object2).getClass();
                net.daum.android.cafe.activity.cafe.home.base.a a1 = new net.daum.android.cafe.activity.cafe.home.base.a(s4);
                ((CafeHomeViewModel)object2).tryEmit(((CafeHomeViewModel)object2).w, a1);
                return;
            }
            case 17: {
                A.checkNotNullParameter(((androidx.core.util.g)object0), "result");
                A.checkNotNullExpressionValue(((androidx.core.util.g)object0).second, "second");
                ((j)object2).a(((Articles)((androidx.core.util.g)object0).second));
                A.checkNotNullExpressionValue(((androidx.core.util.g)object0).first, "first");
                A.checkNotNullExpressionValue(((androidx.core.util.g)object0).second, "second");
                ((U7.p)object1).invoke(((androidx.core.util.g)object0).first, ((androidx.core.util.g)object0).second);
                ((j)object2).f = false;
                return;
            }
            case 18: {
                RequestResult requestResult6 = (RequestResult)object0;
                List list3 = (List)((BookmarkViewModel)object2).D.getValue();
                if(list3 == null) {
                    arrayList0 = null;
                }
                else {
                    arrayList0 = new ArrayList();
                    for(Object object3: list3) {
                        if(!((Set)object1).contains(((Bookmark)object3).getId())) {
                            arrayList0.add(object3);
                        }
                    }
                }
                if(arrayList0 == null || arrayList0.isEmpty()) {
                    ((BookmarkViewModel)object2).reloadAllData();
                }
                else {
                    X x0 = ((BookmarkViewModel)object2).C;
                    List list4 = (List)x0.getValue();
                    if(list4 == null) {
                        arrayList1 = null;
                    }
                    else {
                        arrayList1 = new ArrayList();
                        for(Object object4: list4) {
                            if(!((Set)object1).contains(((Bookmark)object4).getId())) {
                                arrayList1.add(object4);
                            }
                        }
                    }
                    x0.postValue(arrayList1);
                    ((BookmarkViewModel)object2).D.postValue(arrayList0);
                    X x1 = ((BookmarkViewModel)object2).E;
                    Integer integer2 = (Integer)x1.getValue();
                    if(integer2 != null) {
                        integer0 = (int)(((int)integer2) - ((Set)object1).size());
                    }
                    x1.postValue(integer0);
                }
                ((BookmarkViewModel)object2).changeListMode();
                DeleteApiSuccess.ReleaseSelected.setDeletedCount(((Set)object1).size());
                ((BookmarkViewModel)object2).w.postValue(DeleteApiSuccess.ReleaseSelected);
                return;
            }
            case 19: {
                List list5 = ((ListTagsResult)object0).getTags();
                ((BookmarkViewModel)object2).A.postValue(list5);
                if(((A7.b)object1) != null) {
                    ((A7.b)object1).accept(((ListTagsResult)object0).getTags(), Boolean.valueOf(!((ListTagsResult)object0).isTaggedAllBookmarks()));
                }
                return;
            }
            case 20: {
                ((BookmarkViewModel)object2).G.postValue(T0.emptySet());
                ((BookmarkViewModel)object2).B.postValue(((TagBookmark)object1));
                Integer integer3 = ((ListBookmarksResult)object0).getTotalCount();
                ((BookmarkViewModel)object2).E.postValue(integer3);
                List list6 = ((ListBookmarksResult)object0).getPins();
                ((BookmarkViewModel)object2).C.postValue(list6);
                List list7 = ((ListBookmarksResult)object0).getBookmarks();
                ((BookmarkViewModel)object2).D.postValue(list7);
                ((BookmarkViewModel)object2).t.postValue(LoadingStatus.Idle);
                return;
            }
            case 21: {
                RequestResult requestResult7 = (RequestResult)object0;
                ((C)object2).getClass();
                v v4 = new v(false);
                ((C)object2).k.setValue(v4);
                List list8 = (List)((C)object2).j.getValue();
                if(list8 != null) {
                    X x2 = ((C)object2).i;
                    if(list8.size() > 1) {
                        List list9 = s0.toMutableList(list8);
                        list9.remove(((BlockMember)object1));
                        x2.setValue(list9);
                        return;
                    }
                    x2.setValue(h0.emptyList());
                    ((C)object2).m.setValue(ErrorLayoutType.EMPTY_BLOCK);
                }
                return;
            }
            case 22: {
                ((i)object2).getClass();
                List list10 = ((SuggestResult)object0).getSubkeys();
                int v5 = Z0.acc_search_result_count_info;
                net.daum.android.cafe.extension.j.showAccessibilityMessage(((i)object2).getContext(), ((i)object2).getContext().getString(v5, new Object[]{list10.size()}));
                net.daum.android.cafe.activity.search.suggest.g g0 = new net.daum.android.cafe.activity.search.suggest.g(((i)object2));
                net.daum.android.cafe.activity.search.suggest.l l0 = new net.daum.android.cafe.activity.search.suggest.l();  // 初始化器: Landroidx/recyclerview/widget/Q0;-><init>()V
                l0.c = (String)object1;
                l0.b = list10;
                l0.d = g0;
                ((i)object2).l.setAdapter(l0);
                ((i)object2).l.setLayoutManager(new LinearLayoutManager(((i)object2).getActivity()));
                return;
            }
            case 23: {
                DeleteDraftsResult deleteDraftsResult0 = (DeleteDraftsResult)object0;
                ((a)object2).invoke();
                ((m)object1).setMode(Mode.List);
                ((m)object1).loadList();
                return;
            }
            case 24: {
                ((net.daum.android.cafe.schedule.edit.q)object2).getClass();
                for(Object object5: ((ScheduleCategoryList)object0).getCategories()) {
                    ScheduleCategory scheduleCategory0 = (ScheduleCategory)object5;
                    if(scheduleCategory0.getCategoryId() == ((ScheduleData)object1).getCategory().getCategoryId()) {
                        integer0 = scheduleCategory0;
                    }
                }
                ((ScheduleData)object1).setCategory(((ScheduleCategory)integer0));
                ((net.daum.android.cafe.schedule.edit.q)object2).setScheduleData(((ScheduleData)object1));
                ((net.daum.android.cafe.schedule.edit.q)object2).a.update(((ScheduleData)object1));
                return;
            }
            default: {
                List list0 = ((MyFeedResult)object0).getFeeds();
                ((U7.p)object2).invoke(sa.b.INSTANCE.toSubscribeItemList(list0), Boolean.valueOf(!((MyFeedResult)object0).getLastPage()));
                ((ra.c)object1).c.set(true);
            }
        }
    }
}

