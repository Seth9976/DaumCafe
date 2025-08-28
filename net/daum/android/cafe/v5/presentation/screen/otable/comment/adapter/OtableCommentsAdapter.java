package net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter;

import Ib.W1;
import Ib.X1;
import Ib.Y1;
import Ib.s1;
import Ib.t1;
import Ib.u1;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.compose.ui.contentcapture.a;
import androidx.recyclerview.widget.y0;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.z;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.Q;

public final class OtableCommentsAdapter extends y0 {
    public static final int $stable;
    public final boolean c;
    public final long d;
    public final String e;
    public final c f;
    public final B g;
    public static final z[] h;

    static {
        OtableCommentsAdapter.h = new z[]{a.z(OtableCommentsAdapter.class, "highlightCommentId", "getHighlightCommentId()Ljava/lang/String;", 0)};
        OtableCommentsAdapter.$stable = 8;
    }

    public OtableCommentsAdapter(boolean z, long v, String s, c c0) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(c0, "adapterListener");
        super(j.INSTANCE);
        this.c = z;
        this.d = v;
        this.e = s;
        this.f = c0;
        this.g = new B(null, this);
    }

    public final void addLoadingAtLast() {
        List list0 = this.getCurrentList();
        A.checkNotNullExpressionValue(list0, "getCurrentList(...)");
        if(s0.lastOrNull(list0) instanceof s) {
            return;
        }
        List list1 = this.getCurrentList();
        A.checkNotNullExpressionValue(list1, "getCurrentList(...)");
        List list2 = s0.toMutableList(list1);
        list2.add(s.INSTANCE);
        this.submitList(list2);
    }

    public final void applyComment(OtablePostComment otablePostComment0) {
        A.checkNotNullParameter(otablePostComment0, "comment");
        List list0 = this.getCurrentList();
        A.checkNotNullExpressionValue(list0, "getCurrentList(...)");
        List list1 = s0.toMutableList(list0);
        int v = 0;
        Iterator iterator0 = list1.iterator();
        while(true) {
            if(!iterator0.hasNext()) {
                v = -1;
                break;
            }
            Object object0 = iterator0.next();
            if(((w)object0) instanceof r && A.areEqual(((r)(((w)object0))).getComment().getCommentId(), otablePostComment0.getCommentId())) {
                break;
            }
            ++v;
        }
        if(v != -1) {
            list1.remove(v);
            list1.addAll(v, OtableCommentsAdapter.b(f0.listOf(otablePostComment0)));
        }
        this.submitList(list1);
    }

    public static List b(List list0) {
        q q0;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            OtablePostComment otablePostComment0 = (OtablePostComment)object0;
            switch(net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.A.$EnumSwitchMapping$1[otablePostComment0.getStatus().ordinal()]) {
                case 1: {
                    o o0 = otablePostComment0.isBlocked() ? new o(otablePostComment0.getWriter().getProfileId(), otablePostComment0.isReply()) : new r(otablePostComment0);
                    q0 = o0;
                    break;
                }
                case 2: {
                    q0 = q.INSTANCE;
                    break;
                }
                case 3: {
                    q0 = n.INSTANCE;
                    break;
                }
                case 4: {
                    q0 = p.INSTANCE;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            arrayList0.add(q0);
        }
        return s0.toMutableList(arrayList0);
    }

    public final int commentIndexToPosition(long v) {
        List list0 = this.getCurrentList();
        A.checkNotNullExpressionValue(list0, "getCurrentList(...)");
        int v1 = 0;
        for(Object object0: list0) {
            if(!(((w)object0) instanceof r) || ((r)(((w)object0))).getComment().commentIdAsLong() != v) {
                ++v1;
                continue;
            }
            return v1;
        }
        return -1;
    }

    public final r getComment(int v) {
        List list0 = this.getCurrentList();
        A.checkNotNullExpressionValue(list0, "getCurrentList(...)");
        Object object0 = s0.getOrNull(list0, v);
        return object0 instanceof r ? ((r)object0) : null;
    }

    public final String getCommentIdByPos(int v) {
        List list0 = this.getCurrentList();
        A.checkNotNullExpressionValue(list0, "getCurrentList(...)");
        Object object0 = s0.getOrNull(list0, v);
        r r0 = object0 instanceof r ? ((r)object0) : null;
        if(r0 != null) {
            OtablePostComment otablePostComment0 = r0.getComment();
            return otablePostComment0 == null ? null : otablePostComment0.getCommentId();
        }
        return null;
    }

    public final r getFirstItem() {
        return this.getComment(0);
    }

    public final String getHighlightCommentId() {
        return (String)this.g.getValue(this, OtableCommentsAdapter.h[0]);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        return ((w)this.getCurrentList().get(v)).getViewType().ordinal();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.z)z10), v);
    }

    public void onBindViewHolder(net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.z z0, int v) {
        A.checkNotNullParameter(z0, "holder");
        if(z0 instanceof i) {
            Object object0 = this.a(v);
            A.checkNotNull(object0, "null cannot be cast to non-null type net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.OtableCommentsAdapter.LocalItem.Comment");
            ((i)z0).bind(((r)object0), this.c);
            return;
        }
        if(z0 instanceof g) {
            Object object1 = this.a(v);
            A.checkNotNull(object1, "null cannot be cast to non-null type net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.OtableCommentsAdapter.LocalItem.Blind");
            ((g)z0).bind(((l)object1));
            return;
        }
        if(z0 instanceof h) {
            w w0 = (w)this.a(v);
            if(w0 instanceof o) {
                ((h)z0).bind(((m)w0), new U7.l() {
                    {
                        super(1, object0, c.class, "onClickUnblock", "onClickUnblock(Ljava/lang/String;)V", 0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((String)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(String s) {
                        A.checkNotNullParameter(s, "p0");
                        ((Q)(((c)this.receiver))).onClickUnblock(s);
                    }
                });
            }
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    public net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.z onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        switch(net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.A.$EnumSwitchMapping$0[OtableCommentsAdapter.LocalItem.ViewType.Companion.indexOf(v).ordinal()]) {
            case 1: {
                Context context0 = viewGroup0.getContext();
                A.checkNotNullExpressionValue(context0, "getContext(...)");
                Y1 y10 = Y1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(y10, "inflate(...)");
                return new i(new e(context0, y10, this.d, this.e, this.f));
            }
            case 2: {
                s1 s10 = s1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(s10, "inflate(...)");
                return new k(s10);
            }
            case 3: {
                t1 t10 = t1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(t10, "inflate(...)");
                return new x(t10);
            }
            case 4: {
                W1 w10 = W1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(w10, "inflate(...)");
                return new g(w10);
            }
            case 5: {
                X1 x10 = X1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(x10, "inflate(...)");
                return new h(x10);
            }
            case 6: {
                u1 u10 = u1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(u10, "inflate(...)");
                return new y(u10);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final int readUpToHerePosition() {
        List list0 = this.getCurrentList();
        A.checkNotNullExpressionValue(list0, "getCurrentList(...)");
        int v = 0;
        for(Object object0: list0) {
            if(!(((w)object0) instanceof u)) {
                ++v;
                continue;
            }
            return v;
        }
        return -1;
    }

    public final void removeLoadingIfExist() {
        int v1;
        List list0 = this.getCurrentList();
        A.checkNotNullExpressionValue(list0, "getCurrentList(...)");
        List list1 = s0.toMutableList(list0);
        int v = 1;
        if(s0.lastOrNull(list1) instanceof s) {
            n0.removeLast(list1);
            v1 = 1;
        }
        else {
            v1 = 0;
        }
        if(s0.firstOrNull(list1) instanceof s) {
            n0.removeFirst(list1);
        }
        else {
            v = v1;
        }
        if(v != 0) {
            this.submitList(list1);
        }
    }

    public final void setHighlightCommentId(String s) {
        this.g.setValue(this, OtableCommentsAdapter.h[0], s);
    }

    public final void showLoadingAtFirst() {
        List list0 = this.getCurrentList();
        A.checkNotNullExpressionValue(list0, "getCurrentList(...)");
        if(s0.firstOrNull(list0) instanceof s) {
            return;
        }
        List list1 = this.getCurrentList();
        A.checkNotNullExpressionValue(list1, "getCurrentList(...)");
        List list2 = s0.toMutableList(list1);
        list2.add(0, s.INSTANCE);
        this.submitList(list2);
    }

    public final void submitConvertedList(List list0, boolean z, Long long0, Runnable runnable0) {
        A.checkNotNullParameter(list0, "list");
        List list1 = OtableCommentsAdapter.b(list0);
        if(long0 != null) {
            int v = -1;
            ListIterator listIterator0 = list1.listIterator(list1.size());
            while(listIterator0.hasPrevious()) {
                w w0 = (w)listIterator0.previous();
                if(w0 instanceof r && ((r)w0).getComment().commentIdAsLong() == ((long)long0)) {
                    v = listIterator0.nextIndex();
                    break;
                }
            }
            if(v >= 0 && v < h0.getLastIndex(list1)) {
                list1.add(v + 1, new u());
            }
        }
        if(z) {
            list1.add(t.INSTANCE);
        }
        this.submitList(list1, runnable0);
    }

    public static void submitConvertedList$default(OtableCommentsAdapter otableCommentsAdapter0, List list0, boolean z, Long long0, Runnable runnable0, int v, Object object0) {
        if((v & 4) != 0) {
            long0 = null;
        }
        if((v & 8) != 0) {
            runnable0 = null;
        }
        otableCommentsAdapter0.submitConvertedList(list0, z, long0, runnable0);
    }
}

