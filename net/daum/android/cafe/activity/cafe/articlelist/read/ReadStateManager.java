package net.daum.android.cafe.activity.cafe.articlelist.read;

import U7.a;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import androidx.recyclerview.widget.Q0;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import kotlinx.coroutines.flow.h;
import n1.c;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;

public final class ReadStateManager {
    public static final int $stable = 8;
    public final J a;
    public final l b;
    public final l c;

    public ReadStateManager(J j0) {
        A.checkNotNullParameter(j0, "fragment");
        super();
        this.a = j0;
        net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager.special..inlined.viewModels.default.2 readStateManager$special$$inlined$viewModels$default$20 = new a() {
            final a $ownerProducer;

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
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, readStateManager$special$$inlined$viewModels$default$20);
        this.b = FragmentViewModelLazyKt.createViewModelLazy(j0, G.getOrCreateKotlinClass(e.class), new a() {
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
        }, new a(l0) {
            final a $extrasProducer;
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
                a a0 = this.$extrasProducer;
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
        }, new a(l0) {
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
        this.c = n.lazy(new net.daum.android.cafe.activity.cafe.articlelist.read.c(this));

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager.readUnreadExecutorManager.2.1.1 extends FunctionReferenceImpl implements U7.l {
            public net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager.readUnreadExecutorManager.2.1.1(Object object0) {
                super(1, object0, e.class, "contains", "contains(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;)Lkotlinx/coroutines/flow/Flow;", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((ReadUnreadCheckable)object0));
            }

            public final h invoke(ReadUnreadCheckable readUnreadCheckable0) {
                A.checkNotNullParameter(readUnreadCheckable0, "p0");
                return ((e)this.receiver).contains(readUnreadCheckable0);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager.readUnreadExecutorManager.2.1.2 extends FunctionReferenceImpl implements U7.l {
            public net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager.readUnreadExecutorManager.2.1.2(Object object0) {
                super(1, object0, e.class, "getPostLastCommentIdAsFlow", "getPostLastCommentIdAsFlow(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;)Lkotlinx/coroutines/flow/Flow;", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((ReadUnreadCheckable)object0));
            }

            public final h invoke(ReadUnreadCheckable readUnreadCheckable0) {
                A.checkNotNullParameter(readUnreadCheckable0, "p0");
                return ((e)this.receiver).getPostLastCommentIdAsFlow(readUnreadCheckable0);
            }
        }


        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager.special..inlined.viewModels.default.1 extends Lambda implements a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager.special..inlined.viewModels.default.1(J j0) {
                this.$this_viewModels = j0;
                super(0);
            }

            public final J invoke() {
                return this.$this_viewModels;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public final void attachReadStateExecutor(Q0 q00) {
        A.checkNotNullParameter(q00, "adapter");
        b b0 = q00 instanceof b ? ((b)q00) : null;
        if(b0 != null) {
            b0.setReadExecutor(this.getReadUnreadExecutorManager());
        }
    }

    public final J getFragment() {
        return this.a;
    }

    public final net.daum.android.cafe.activity.cafe.articlelist.read.n getReadUnreadExecutorManager() {
        return (net.daum.android.cafe.activity.cafe.articlelist.read.n)this.c.getValue();
    }
}

