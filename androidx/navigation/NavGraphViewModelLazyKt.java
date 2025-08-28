package androidx.navigation;

import U7.a;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.D0;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.navigation.fragment.g;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.d;
import n1.c;

public abstract class NavGraphViewModelLazyKt {
    public static final s access$navGraphViewModels$lambda-0(l l0) {
        return (s)l0.getValue();
    }

    public static final s access$navGraphViewModels$lambda-1(l l0) {
        return (s)l0.getValue();
    }

    public static final s access$navGraphViewModels$lambda-2(l l0) {
        return (s)l0.getValue();
    }

    public static final s access$navGraphViewModels$lambda-3(l l0) {
        return (s)l0.getValue();
    }

    @f
    public static final l navGraphViewModels(J j0, int v, a a0) {
        A.checkNotNullParameter(j0, "<this>");
        l l0 = n.lazy(new a(j0, v) {
            final int $navGraphId;
            final J $this_navGraphViewModels;

            {
                this.$this_navGraphViewModels = j0;
                this.$navGraphId = v;
                super(0);
            }

            public final s invoke() {
                return g.findNavController(this.$this_navGraphViewModels).getBackStackEntry(this.$navGraphId);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.storeProducer.1 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$10 = new a(l0) {
            final l $backStackEntry$delegate;

            {
                this.$backStackEntry$delegate = l0;
                super(0);
            }

            public final O0 invoke() {
                return NavGraphViewModelLazyKt.access$navGraphViewModels$lambda-0(this.$backStackEntry$delegate).getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        A.reifiedOperationMarker(4, "VM");
        d d0 = G.getOrCreateKotlinClass(D0.class);
        androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.1 navGraphViewModelLazyKt$navGraphViewModels$10 = new a(l0) {
            final l $backStackEntry$delegate;

            {
                this.$backStackEntry$delegate = l0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                return NavGraphViewModelLazyKt.access$navGraphViewModels$lambda-0(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras();
            }
        };
        if(a0 == null) {
            a0 = new a(l0) {
                final l $backStackEntry$delegate;

                {
                    this.$backStackEntry$delegate = l0;
                    super(0);
                }

                public final J0 invoke() {
                    return NavGraphViewModelLazyKt.access$navGraphViewModels$lambda-0(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$10, navGraphViewModelLazyKt$navGraphViewModels$10, a0);
    }

    public static final l navGraphViewModels(J j0, int v, a a0, a a1) {
        A.checkNotNullParameter(j0, "<this>");
        l l0 = n.lazy(new a(j0, v) {
            final int $navGraphId;
            final J $this_navGraphViewModels;

            {
                this.$this_navGraphViewModels = j0;
                this.$navGraphId = v;
                super(0);
            }

            public final s invoke() {
                return g.findNavController(this.$this_navGraphViewModels).getBackStackEntry(this.$navGraphId);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.storeProducer.2 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$20 = new a(l0) {
            final l $backStackEntry$delegate;

            {
                this.$backStackEntry$delegate = l0;
                super(0);
            }

            public final O0 invoke() {
                return NavGraphViewModelLazyKt.access$navGraphViewModels$lambda-1(this.$backStackEntry$delegate).getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        A.reifiedOperationMarker(4, "VM");
        d d0 = G.getOrCreateKotlinClass(D0.class);
        androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.3 navGraphViewModelLazyKt$navGraphViewModels$30 = new a(a0, l0) {
            final l $backStackEntry$delegate;
            final a $extrasProducer;

            {
                this.$extrasProducer = a0;
                this.$backStackEntry$delegate = l0;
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
                    return c0 == null ? NavGraphViewModelLazyKt.access$navGraphViewModels$lambda-1(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras() : c0;
                }
                return NavGraphViewModelLazyKt.access$navGraphViewModels$lambda-1(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras();
            }
        };
        if(a1 == null) {
            a1 = new a(l0) {
                final l $backStackEntry$delegate;

                {
                    this.$backStackEntry$delegate = l0;
                    super(0);
                }

                public final J0 invoke() {
                    return NavGraphViewModelLazyKt.access$navGraphViewModels$lambda-1(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$20, navGraphViewModelLazyKt$navGraphViewModels$30, a1);
    }

    @f
    public static final l navGraphViewModels(J j0, String s, a a0) {
        A.checkNotNullParameter(j0, "<this>");
        A.checkNotNullParameter(s, "navGraphRoute");
        l l0 = n.lazy(new a(j0, s) {
            final String $navGraphRoute;
            final J $this_navGraphViewModels;

            {
                this.$this_navGraphViewModels = j0;
                this.$navGraphRoute = s;
                super(0);
            }

            public final s invoke() {
                return g.findNavController(this.$this_navGraphViewModels).getBackStackEntry(this.$navGraphRoute);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.storeProducer.3 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$30 = new a(l0) {
            final l $backStackEntry$delegate;

            {
                this.$backStackEntry$delegate = l0;
                super(0);
            }

            public final O0 invoke() {
                return NavGraphViewModelLazyKt.access$navGraphViewModels$lambda-2(this.$backStackEntry$delegate).getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        A.reifiedOperationMarker(4, "VM");
        d d0 = G.getOrCreateKotlinClass(D0.class);
        androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.5 navGraphViewModelLazyKt$navGraphViewModels$50 = new a(l0) {
            final l $backStackEntry$delegate;

            {
                this.$backStackEntry$delegate = l0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                return NavGraphViewModelLazyKt.access$navGraphViewModels$lambda-2(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras();
            }
        };
        if(a0 == null) {
            a0 = new a(l0) {
                final l $backStackEntry$delegate;

                {
                    this.$backStackEntry$delegate = l0;
                    super(0);
                }

                public final J0 invoke() {
                    return NavGraphViewModelLazyKt.access$navGraphViewModels$lambda-2(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$30, navGraphViewModelLazyKt$navGraphViewModels$50, a0);
    }

    public static final l navGraphViewModels(J j0, String s, a a0, a a1) {
        A.checkNotNullParameter(j0, "<this>");
        A.checkNotNullParameter(s, "navGraphRoute");
        l l0 = n.lazy(new a(j0, s) {
            final String $navGraphRoute;
            final J $this_navGraphViewModels;

            {
                this.$this_navGraphViewModels = j0;
                this.$navGraphRoute = s;
                super(0);
            }

            public final s invoke() {
                return g.findNavController(this.$this_navGraphViewModels).getBackStackEntry(this.$navGraphRoute);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.storeProducer.4 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$40 = new a(l0) {
            final l $backStackEntry$delegate;

            {
                this.$backStackEntry$delegate = l0;
                super(0);
            }

            public final O0 invoke() {
                return NavGraphViewModelLazyKt.access$navGraphViewModels$lambda-3(this.$backStackEntry$delegate).getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        A.reifiedOperationMarker(4, "VM");
        d d0 = G.getOrCreateKotlinClass(D0.class);
        androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.7 navGraphViewModelLazyKt$navGraphViewModels$70 = new a(a0, l0) {
            final l $backStackEntry$delegate;
            final a $extrasProducer;

            {
                this.$extrasProducer = a0;
                this.$backStackEntry$delegate = l0;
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
                    return c0 == null ? NavGraphViewModelLazyKt.access$navGraphViewModels$lambda-3(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras() : c0;
                }
                return NavGraphViewModelLazyKt.access$navGraphViewModels$lambda-3(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras();
            }
        };
        if(a1 == null) {
            a1 = new a(l0) {
                final l $backStackEntry$delegate;

                {
                    this.$backStackEntry$delegate = l0;
                    super(0);
                }

                public final J0 invoke() {
                    return NavGraphViewModelLazyKt.access$navGraphViewModels$lambda-3(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$40, navGraphViewModelLazyKt$navGraphViewModels$70, a1);
    }

    public static l navGraphViewModels$default(J j0, int v, a a0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            a0 = null;
        }
        A.checkNotNullParameter(j0, "<this>");
        l l0 = n.lazy(new androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.backStackEntry.2(j0, v));
        androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.storeProducer.1 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$10 = new androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.storeProducer.1(l0);
        A.reifiedOperationMarker(4, "VM");
        d d0 = G.getOrCreateKotlinClass(D0.class);
        androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.1 navGraphViewModelLazyKt$navGraphViewModels$10 = new androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.1(l0);
        if(a0 == null) {
            a0 = new androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.2(l0);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$10, navGraphViewModelLazyKt$navGraphViewModels$10, a0);
    }

    public static l navGraphViewModels$default(J j0, int v, a a0, a a1, int v1, Object object0) {
        if((v1 & 2) != 0) {
            a0 = null;
        }
        if((v1 & 4) != 0) {
            a1 = null;
        }
        A.checkNotNullParameter(j0, "<this>");
        l l0 = n.lazy(new androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.backStackEntry.4(j0, v));
        androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.storeProducer.2 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$20 = new androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.storeProducer.2(l0);
        A.reifiedOperationMarker(4, "VM");
        d d0 = G.getOrCreateKotlinClass(D0.class);
        androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.3 navGraphViewModelLazyKt$navGraphViewModels$30 = new androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.3(a0, l0);
        if(a1 == null) {
            a1 = new androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.4(l0);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$20, navGraphViewModelLazyKt$navGraphViewModels$30, a1);
    }

    public static l navGraphViewModels$default(J j0, String s, a a0, int v, Object object0) {
        if((v & 2) != 0) {
            a0 = null;
        }
        A.checkNotNullParameter(j0, "<this>");
        A.checkNotNullParameter(s, "navGraphRoute");
        l l0 = n.lazy(new androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.backStackEntry.6(j0, s));
        androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.storeProducer.3 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$30 = new androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.storeProducer.3(l0);
        A.reifiedOperationMarker(4, "VM");
        d d0 = G.getOrCreateKotlinClass(D0.class);
        androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.5 navGraphViewModelLazyKt$navGraphViewModels$50 = new androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.5(l0);
        if(a0 == null) {
            a0 = new androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.6(l0);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$30, navGraphViewModelLazyKt$navGraphViewModels$50, a0);
    }

    public static l navGraphViewModels$default(J j0, String s, a a0, a a1, int v, Object object0) {
        if((v & 2) != 0) {
            a0 = null;
        }
        if((v & 4) != 0) {
            a1 = null;
        }
        A.checkNotNullParameter(j0, "<this>");
        A.checkNotNullParameter(s, "navGraphRoute");
        l l0 = n.lazy(new androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.backStackEntry.8(j0, s));
        androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.storeProducer.4 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$40 = new androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.storeProducer.4(l0);
        A.reifiedOperationMarker(4, "VM");
        d d0 = G.getOrCreateKotlinClass(D0.class);
        androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.7 navGraphViewModelLazyKt$navGraphViewModels$70 = new androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.7(a0, l0);
        if(a1 == null) {
            a1 = new androidx.navigation.NavGraphViewModelLazyKt.navGraphViewModels.8(l0);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(j0, d0, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$40, navGraphViewModelLazyKt$navGraphViewModels$70, a1);
    }
}

