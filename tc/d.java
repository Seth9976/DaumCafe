package Tc;

import B1.b;
import U7.a;
import U7.l;
import androidx.compose.runtime.a2;
import androidx.room.c;
import androidx.room.e;
import com.kakao.adfit.ads.media.NativeAdLoader;
import java.util.List;
import kotlin.L;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Loading;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.model.home.HomeItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeMyCafePopularArticleItem;
import net.daum.android.cafe.v5.presentation.model.request.OtableCreateDraft;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;
import net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.T;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotFragment;
import net.daum.android.cafe.widget.cafelayout.tabbar.TabBarButton.Type;
import net.daum.android.cafe.widget.cafelayout.tabbar.TabBarTextButton;
import qa.i;

public final class d implements a {
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public d(Object object0, int v, Object object1, Object object2) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        this.e = object2;
        super();
    }

    public d(OcafeViewModel ocafeViewModel0, NativeAdLoader nativeAdLoader0, List list0) {
        this.b = 4;
        super();
        this.c = ocafeViewModel0;
        this.e = nativeAdLoader0;
        this.d = list0;
    }

    @Override  // U7.a
    public final Object invoke() {
        w w1;
        boolean z = false;
        Object object0 = this.e;
        Object object1 = this.d;
        Object object2 = this.c;
        switch(this.b) {
            case 0: {
                B.replaceAll(((j)object2).a, ((List)object1), ((List)object0));
                return L.INSTANCE;
            }
            case 1: {
                boolean z1 = ((PagingLoadType)object2) == PagingLoadType.REFRESH;
                if(((CafeAsyncState)object0) instanceof Error) {
                    w w0 = ((n)object1).getLoadStates();
                    if(!z1 && ((n)object1).getLoadStates().getCanPaginate()) {
                        z = true;
                    }
                    w1 = w0.modifyState$app_prodRelease(((PagingLoadType)object2), z, new r(((Error)(((CafeAsyncState)object0))).getError().getErrorLayoutTypeCompat()));
                }
                else if(((CafeAsyncState)object0) instanceof Success) {
                    ((n)object1).addAll(((q)((Success)(((CafeAsyncState)object0))).invoke()).getItems(), z1);
                    w1 = ((n)object1).getLoadStates().modifyState$app_prodRelease(((PagingLoadType)object2), ((q)((Success)(((CafeAsyncState)object0))).getData()).getCanPaginate(), u.INSTANCE);
                }
                else if(!(((CafeAsyncState)object0) instanceof Loading)) {
                    w1 = new w(false, null, null, 7, null);
                }
                else if(z1 && ((n)object1).getLoadStates().hasErrorLayout()) {
                    w1 = ((n)object1).getLoadStates();
                }
                else {
                    w1 = ((n)object1).getLoadStates().modifyState$app_prodRelease(((PagingLoadType)object2), t.INSTANCE);
                }
                ((n)object1).setLoadStates(w1);
                return L.INSTANCE;
            }
            case 2: {
                ((l)object2).invoke(new Vc.t(((HomeMyCafePopularArticleItem)(((HomeItem)object1))).getGrpCode(), ((HomeMyCafePopularArticleItem)(((HomeItem)object1))).getGrpName()));
                TiaraSectionKt.clickCode$default(((net.daum.android.cafe.external.tiara.n)object0), Layer.cafe_popular_all, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 3: {
                e e0 = (e)object2;
                if(e0.b) {
                    throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                }
                Object object3 = ((c)object1).a.open(((String)object0));
                if(!e0.a) {
                    try {
                        e0.b = true;
                        e.access$configureDatabase(e0, ((b)object3));
                    }
                    catch(Throwable throwable0) {
                        e0.b = false;
                        throw throwable0;
                    }
                    e0.b = false;
                    return object3;
                }
                e.access$configurationConnection(e0, ((b)object3));
                return object3;
            }
            case 4: {
                return ((OcafeViewModel)object2).x.invoke(((NativeAdLoader)object0), ((List)object1).size());
            }
            case 5: {
                ((a)object2).invoke();
                TiaraSectionKt.clickCode$default(((net.daum.android.cafe.external.tiara.n)object1), (((OtableCreateDraft)object0).getTableType().isCertified() ? Layer.change_open_btn : Layer.change_verify_btn), null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 6: {
                T t0 = new T(1, ((OtableCommentWriterViewDelegator)object2), ((OtablePostComment)object1));
                ((OtablePostComment)object1).getCommentId();
                ((OtableCommentWriterViewDelegator)object2).a(t0);
                if(((a)object0) != null) {
                    ((a)object0).invoke();
                    return L.INSTANCE;
                }
                return null;
            }
            case 7: {
                if(((Boolean)((a2)object0).getValue()).booleanValue()) {
                    ((sd.a)object2).clearFocus(((sd.a)object2).getQuery().getText());
                    return L.INSTANCE;
                }
                ((OtableAddShotFragment)object1).j();
                return L.INSTANCE;
            }
            case 8: {
                net.daum.android.cafe.widget.cafelayout.tabbar.sub.c c0 = ((net.daum.android.cafe.widget.cafelayout.tabbar.sub.e)object2).e;
                if(c0 != null) {
                    c0.onClickButton(((TabBarButton.Type)object1), ((TabBarTextButton)object0));
                }
                return L.INSTANCE;
            }
            default: {
                String s = ((i)object1).getSchemeUrl();
                ((net.daum.android.cafe.activity.myfeed.subscribe.t)((pa.d)object2).c).onArticleClick(s, ((qa.j)object0).getCategory(), ((i)object1).getTitle());
                return L.INSTANCE;
            }
        }
    }
}

