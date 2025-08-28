package F9;

import Ib.U0;
import Ib.V0;
import Ib.W0;
import Ld.e;
import android.content.Intent;
import android.content.IntentSender.SendIntentException;
import androidx.activity.q;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.util.concurrent.b1;
import com.google.common.util.concurrent.l1;
import com.google.common.util.concurrent.w;
import j.a;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.home.view.fancafe.CheerupWidgetView;
import net.daum.android.cafe.activity.search.result.comment.SearchCommentResultFragment;
import net.daum.android.cafe.activity.search.result.name.SearchNameResultFragment;
import net.daum.android.cafe.activity.search.result.post.SearchPostResultFragment;
import x9.j;

public final class n implements Runnable {
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public n(Object object0, int v, Object object1, int v1) {
        this.b = v1;
        this.d = object0;
        this.c = v;
        this.e = object1;
        super();
    }

    public n(Object object0, Object object1, int v, int v1) {
        this.b = v1;
        this.d = object0;
        this.e = object1;
        this.c = v;
        super();
    }

    @Override
    public final void run() {
        boolean z = true;
        Object object0 = this.e;
        int v = this.c;
        Object object1 = this.d;
        switch(this.b) {
            case 0: {
                if(((LinearLayoutManager)object1).findLastVisibleItemPosition() == v && ((LinearLayoutManager)object1).findLastCompletelyVisibleItemPosition() != v) {
                    ((t)object0).m.scrollToPosition(v);
                }
                return;
            }
            case 1: {
                A.checkNotNullParameter(((q)object1), "this$0");
                ((q)object1).dispatchResult(v, ((a)object0).getValue());
                return;
            }
            case 2: {
                A.checkNotNullParameter(((q)object1), "this$0");
                A.checkNotNullParameter(((IntentSender.SendIntentException)object0), "$e");
                ((q)object1).dispatchResult(v, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", ((IntentSender.SendIntentException)object0)));
                return;
            }
            case 3: {
                ((androidx.profileinstaller.a)object1).c.onResultReceived(v, ((Serializable)object0));
                return;
            }
            case 4: {
                l1 l10 = (l1)object0;
                w w0 = (w)object1;
                try {
                    if(l10.isCancelled()) {
                        w0.m = null;
                        w0.cancel(false);
                    }
                    else {
                        try {
                            w0.n(v, b1.getDone(l10));
                        }
                        catch(ExecutionException executionException0) {
                            w0.q(executionException0.getCause());
                        }
                        catch(Throwable throwable1) {
                            w0.q(throwable1);
                        }
                    }
                }
                catch(Throwable throwable0) {
                    w0.o(null);
                    throw throwable0;
                }
                w0.o(null);
                return;
            }
            case 5: {
                if(((List)object0).size() >= v) {
                    z = false;
                }
                ((e)object1).setLoadMore(z);
                return;
            }
            case 6: {
                if(((LinearLayoutManager)object1) != null && ((LinearLayoutManager)object1).findLastVisibleItemPosition() == v && ((LinearLayoutManager)object1).findLastCompletelyVisibleItemPosition() != v) {
                    V0 v00 = ((SearchCommentResultFragment)object0).s;
                    if(v00 != null) {
                        RecyclerView recyclerView0 = v00.rvResult;
                        if(recyclerView0 != null) {
                            recyclerView0.scrollToPosition(v);
                        }
                    }
                }
                return;
            }
            case 7: {
                if(((LinearLayoutManager)object1) != null && ((LinearLayoutManager)object1).findLastVisibleItemPosition() == v && ((LinearLayoutManager)object1).findLastCompletelyVisibleItemPosition() != v) {
                    W0 w00 = ((SearchNameResultFragment)object0).s;
                    if(w00 != null) {
                        RecyclerView recyclerView1 = w00.rvResult;
                        if(recyclerView1 != null) {
                            recyclerView1.scrollToPosition(v);
                        }
                    }
                }
                return;
            }
            case 8: {
                if(((LinearLayoutManager)object1) != null && ((LinearLayoutManager)object1).findLastVisibleItemPosition() == v && ((LinearLayoutManager)object1).findLastCompletelyVisibleItemPosition() != v) {
                    U0 u00 = ((SearchPostResultFragment)object0).s;
                    if(u00 != null) {
                        RecyclerView recyclerView2 = u00.rvResult;
                        if(recyclerView2 != null) {
                            recyclerView2.scrollToPosition(v);
                        }
                    }
                }
                return;
            }
            case 9: {
                ((CheerupWidgetView)object1).getClass();
                ((j)object0).focusOn();
                if(((CheerupWidgetView)object1).m || CheerupWidgetView.y > 1 || v != 0) {
                    ((CheerupWidgetView)object1).showCheerupCountBubble();
                }
                x9.a a0 = new x9.a(((CheerupWidgetView)object1), 3);
                ((CheerupWidgetView)object1).s.postDelayed(a0, 1300L);
                ((CheerupWidgetView)object1).m = false;
                return;
            }
            default: {
                int v1 = (((j)object1).g + ((j)object1).e) / 2 + v * ((j)object1).e;
                if(((j)object1).l) {
                    ((RecyclerView)object0).smoothScrollBy(0, v1);
                    return;
                }
                ((RecyclerView)object0).scrollBy(0, v1);
            }
        }
    }
}

