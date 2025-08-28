package androidx.fragment.app;

import U7.a;
import androidx.lifecycle.D0;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.r;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.d;
import n1.c;

public abstract class FragmentViewModelLazyKt {
    public static final P0 access$viewModels$lambda-0(l l0) {
        return (P0)l0.getValue();
    }

    public static final P0 access$viewModels$lambda-1(l l0) {
        return (P0)l0.getValue();
    }

    @f
    public static final l activityViewModels(J j0, a a0) {
        A.reifiedOperationMarker(4, "VM");
        d d0 = G.getOrCreateKotlinClass(D0.class);
        androidx.fragment.app.FragmentViewModelLazyKt.activityViewModels.1 fragmentViewModelLazyKt$activityViewModels$10 = new a(j0) {
            final J $this_activityViewModels;

            {
                this.$this_activityViewModels = j0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_activityViewModels.requireActivity().getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        androidx.fragment.app.FragmentViewModelLazyKt.activityViewModels.2 fragmentViewModelLazyKt$activityViewModels$20 = new a(j0) {
            final J $this_activityViewModels;

            {
                this.$this_activityViewModels = j0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            }
        };
        if(a0 == null) {
            a0 = new a(j0) {
                final J $this_activityViewModels;

                {
                    this.$this_activityViewModels = j0;
                    super(0);
                }

                public final J0 invoke() {
                    return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, fragmentViewModelLazyKt$activityViewModels$10, fragmentViewModelLazyKt$activityViewModels$20, a0);
    }

    public static final l activityViewModels(J j0, a a0, a a1) {
        A.reifiedOperationMarker(4, "VM");
        d d0 = G.getOrCreateKotlinClass(D0.class);
        androidx.fragment.app.FragmentViewModelLazyKt.activityViewModels.4 fragmentViewModelLazyKt$activityViewModels$40 = new a(j0) {
            final J $this_activityViewModels;

            {
                this.$this_activityViewModels = j0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_activityViewModels.requireActivity().getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        androidx.fragment.app.FragmentViewModelLazyKt.activityViewModels.5 fragmentViewModelLazyKt$activityViewModels$50 = new a(a0, j0) {
            final a $extrasProducer;
            final J $this_activityViewModels;

            {
                this.$extrasProducer = a0;
                this.$this_activityViewModels = j0;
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
                    return c0 == null ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            }
        };
        if(a1 == null) {
            a1 = new a(j0) {
                final J $this_activityViewModels;

                {
                    this.$this_activityViewModels = j0;
                    super(0);
                }

                public final J0 invoke() {
                    return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, fragmentViewModelLazyKt$activityViewModels$40, fragmentViewModelLazyKt$activityViewModels$50, a1);
    }

    public static l activityViewModels$default(J j0, a a0, int v, Object object0) {
        if((v & 1) != 0) {
            a0 = null;
        }
        A.reifiedOperationMarker(4, "VM");
        d d0 = G.getOrCreateKotlinClass(D0.class);
        androidx.fragment.app.FragmentViewModelLazyKt.activityViewModels.1 fragmentViewModelLazyKt$activityViewModels$10 = new androidx.fragment.app.FragmentViewModelLazyKt.activityViewModels.1(j0);
        androidx.fragment.app.FragmentViewModelLazyKt.activityViewModels.2 fragmentViewModelLazyKt$activityViewModels$20 = new androidx.fragment.app.FragmentViewModelLazyKt.activityViewModels.2(j0);
        if(a0 == null) {
            a0 = new androidx.fragment.app.FragmentViewModelLazyKt.activityViewModels.3(j0);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, fragmentViewModelLazyKt$activityViewModels$10, fragmentViewModelLazyKt$activityViewModels$20, a0);
    }

    public static l activityViewModels$default(J j0, a a0, a a1, int v, Object object0) {
        if((v & 1) != 0) {
            a0 = null;
        }
        if((v & 2) != 0) {
            a1 = null;
        }
        A.reifiedOperationMarker(4, "VM");
        d d0 = G.getOrCreateKotlinClass(D0.class);
        androidx.fragment.app.FragmentViewModelLazyKt.activityViewModels.4 fragmentViewModelLazyKt$activityViewModels$40 = new androidx.fragment.app.FragmentViewModelLazyKt.activityViewModels.4(j0);
        androidx.fragment.app.FragmentViewModelLazyKt.activityViewModels.5 fragmentViewModelLazyKt$activityViewModels$50 = new androidx.fragment.app.FragmentViewModelLazyKt.activityViewModels.5(a0, j0);
        if(a1 == null) {
            a1 = new androidx.fragment.app.FragmentViewModelLazyKt.activityViewModels.6(j0);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, fragmentViewModelLazyKt$activityViewModels$40, fragmentViewModelLazyKt$activityViewModels$50, a1);
    }

    @f
    public static final l createViewModelLazy(J j0, d d0, a a0, a a1) {
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, a0, new a(j0) {
            final J $this_createViewModelLazy;

            {
                this.$this_createViewModelLazy = j0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                return this.$this_createViewModelLazy.getDefaultViewModelCreationExtras();
            }
        }, a1);
    }

    public static final l createViewModelLazy(J j0, d d0, a a0, a a1, a a2) {
        if(a2 == null) {
            a2 = new a(j0) {
                final J $this_createViewModelLazy;

                {
                    this.$this_createViewModelLazy = j0;
                    super(0);
                }

                public final J0 invoke() {
                    return this.$this_createViewModelLazy.getDefaultViewModelProviderFactory();
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
        }
        return new ViewModelLazy(d0, a0, a2, a1);
    }

    public static l createViewModelLazy$default(J j0, d d0, a a0, a a1, int v, Object object0) {
        if((v & 4) != 0) {
            a1 = null;
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, a0, a1);
    }

    public static l createViewModelLazy$default(J j0, d d0, a a0, a a1, a a2, int v, Object object0) {
        if((v & 4) != 0) {
            a1 = new a(j0) {
                final J $this_createViewModelLazy;

                {
                    this.$this_createViewModelLazy = j0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }

                public final c invoke() {
                    return this.$this_createViewModelLazy.getDefaultViewModelCreationExtras();
                }
            };
        }
        if((v & 8) != 0) {
            a2 = null;
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, a0, a1, a2);
    }

    @f
    public static final l viewModels(J j0, a a0, a a1) {
        androidx.fragment.app.FragmentViewModelLazyKt.viewModels.owner.2 fragmentViewModelLazyKt$viewModels$owner$20 = new a(a0) {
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
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, fragmentViewModelLazyKt$viewModels$owner$20);
        A.reifiedOperationMarker(4, "VM");
        d d0 = G.getOrCreateKotlinClass(D0.class);
        androidx.fragment.app.FragmentViewModelLazyKt.viewModels.2 fragmentViewModelLazyKt$viewModels$20 = new a(l0) {
            final l $owner$delegate;

            {
                this.$owner$delegate = l0;
                super(0);
            }

            public final O0 invoke() {
                return FragmentViewModelLazyKt.access$viewModels$lambda-0(this.$owner$delegate).getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        androidx.fragment.app.FragmentViewModelLazyKt.viewModels.3 fragmentViewModelLazyKt$viewModels$30 = new a(l0) {
            final l $owner$delegate;

            {
                this.$owner$delegate = l0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-0(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                if(r0 != null) {
                    c c0 = r0.getDefaultViewModelCreationExtras();
                    if(c0 != null) {
                        return c0;
                    }
                }
                return n1.a.INSTANCE;
            }
        };
        if(a1 == null) {
            a1 = new a(j0, l0) {
                final l $owner$delegate;
                final J $this_viewModels;

                {
                    this.$this_viewModels = j0;
                    this.$owner$delegate = l0;
                    super(0);
                }

                public final J0 invoke() {
                    P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-0(this.$owner$delegate);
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
            };
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, fragmentViewModelLazyKt$viewModels$20, fragmentViewModelLazyKt$viewModels$30, a1);
    }

    public static final l viewModels(J j0, a a0, a a1, a a2) {
        androidx.fragment.app.FragmentViewModelLazyKt.viewModels.owner.4 fragmentViewModelLazyKt$viewModels$owner$40 = new a(a0) {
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
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, fragmentViewModelLazyKt$viewModels$owner$40);
        A.reifiedOperationMarker(4, "VM");
        d d0 = G.getOrCreateKotlinClass(D0.class);
        androidx.fragment.app.FragmentViewModelLazyKt.viewModels.6 fragmentViewModelLazyKt$viewModels$60 = new a(l0) {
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
        };
        androidx.fragment.app.FragmentViewModelLazyKt.viewModels.7 fragmentViewModelLazyKt$viewModels$70 = new a(a1, l0) {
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
        };
        if(a2 == null) {
            a2 = new a(j0, l0) {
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
            };
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, fragmentViewModelLazyKt$viewModels$60, fragmentViewModelLazyKt$viewModels$70, a2);
    }

    public static l viewModels$default(J j0, a a0, a a1, int v, Object object0) {
        if((v & 1) != 0) {
            a0 = new a(j0) {
                final J $this_viewModels;

                {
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
            };
        }
        if((v & 2) != 0) {
            a1 = null;
        }
        androidx.fragment.app.FragmentViewModelLazyKt.viewModels.owner.2 fragmentViewModelLazyKt$viewModels$owner$20 = new androidx.fragment.app.FragmentViewModelLazyKt.viewModels.owner.2(a0);
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, fragmentViewModelLazyKt$viewModels$owner$20);
        A.reifiedOperationMarker(4, "VM");
        d d0 = G.getOrCreateKotlinClass(D0.class);
        androidx.fragment.app.FragmentViewModelLazyKt.viewModels.2 fragmentViewModelLazyKt$viewModels$20 = new androidx.fragment.app.FragmentViewModelLazyKt.viewModels.2(l0);
        androidx.fragment.app.FragmentViewModelLazyKt.viewModels.3 fragmentViewModelLazyKt$viewModels$30 = new androidx.fragment.app.FragmentViewModelLazyKt.viewModels.3(l0);
        if(a1 == null) {
            a1 = new androidx.fragment.app.FragmentViewModelLazyKt.viewModels.4(j0, l0);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, fragmentViewModelLazyKt$viewModels$20, fragmentViewModelLazyKt$viewModels$30, a1);
    }

    public static l viewModels$default(J j0, a a0, a a1, a a2, int v, Object object0) {
        if((v & 1) != 0) {
            a0 = new a(j0) {
                final J $this_viewModels;

                {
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
            };
        }
        if((v & 2) != 0) {
            a1 = null;
        }
        if((v & 4) != 0) {
            a2 = null;
        }
        androidx.fragment.app.FragmentViewModelLazyKt.viewModels.owner.4 fragmentViewModelLazyKt$viewModels$owner$40 = new androidx.fragment.app.FragmentViewModelLazyKt.viewModels.owner.4(a0);
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, fragmentViewModelLazyKt$viewModels$owner$40);
        A.reifiedOperationMarker(4, "VM");
        d d0 = G.getOrCreateKotlinClass(D0.class);
        androidx.fragment.app.FragmentViewModelLazyKt.viewModels.6 fragmentViewModelLazyKt$viewModels$60 = new androidx.fragment.app.FragmentViewModelLazyKt.viewModels.6(l0);
        androidx.fragment.app.FragmentViewModelLazyKt.viewModels.7 fragmentViewModelLazyKt$viewModels$70 = new androidx.fragment.app.FragmentViewModelLazyKt.viewModels.7(a1, l0);
        if(a2 == null) {
            a2 = new androidx.fragment.app.FragmentViewModelLazyKt.viewModels.8(j0, l0);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, fragmentViewModelLazyKt$viewModels$60, fragmentViewModelLazyKt$viewModels$70, a2);
    }
}

