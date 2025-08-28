package androidx.navigation.serialization;

import U7.l;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import androidx.navigation.i;
import androidx.navigation.n;
import androidx.navigation.t0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.collections.G0;
import kotlin.jvm.internal.G;
import kotlin.reflect.A;
import kotlin.reflect.d;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.j;

public abstract class RouteSerializerKt {
    public static final t0 a(r r0, Map map0) {
        Object object0 = null;
        for(Object object1: map0.keySet()) {
            if(q.matchKType(r0, ((A)object1))) {
                object0 = object1;
                break;
            }
        }
        t0 t00 = ((A)object0) == null ? null : ((t0)map0.get(((A)object0)));
        if(t00 == null) {
            t00 = null;
        }
        if(t00 == null) {
            t00 = q.getNavType(r0);
        }
        if(!kotlin.jvm.internal.A.areEqual(t00, u.INSTANCE)) {
            kotlin.jvm.internal.A.checkNotNull(t00, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any?>");
            return t00;
        }
        return null;
    }

    public static final String b(String s, String s1, String s2, String s3) {
        return a.s(a.w("Route ", s2, " could not find any NavType for argument ", s, " of type "), s1, " - typeMap received was ", s3);
    }

    public static final int generateHashCode(b b0) {
        kotlin.jvm.internal.A.checkNotNullParameter(b0, "<this>");
        int v = b0.getDescriptor().getSerialName().hashCode();
        int v1 = b0.getDescriptor().getElementsCount();
        for(int v2 = 0; v2 < v1; ++v2) {
            v = v * 0x1F + b0.getDescriptor().getElementName(v2).hashCode();
        }
        return v;
    }

    public static final List generateNavArguments(b b0, Map map0) {
        kotlin.jvm.internal.A.checkNotNullParameter(b0, "<this>");
        kotlin.jvm.internal.A.checkNotNullParameter(map0, "typeMap");
        androidx.navigation.serialization.RouteSerializerKt.generateNavArguments.1 routeSerializerKt$generateNavArguments$10 = new U7.a(b0) {
            final b $this_generateNavArguments;

            {
                this.$this_generateNavArguments = b0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                throw new IllegalArgumentException("Cannot generate NavArguments for polymorphic serializer " + this.$this_generateNavArguments + ". Arguments can only be generated from concrete classes or objects.");
            }
        };
        if(b0 instanceof PolymorphicSerializer) {
            routeSerializerKt$generateNavArguments$10.invoke();
        }
        int v = b0.getDescriptor().getElementsCount();
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            String s = b0.getDescriptor().getElementName(v1);
            ((ArrayList)list0).add(i.navArgument(s, new l(b0, v1, map0, s) {
                final int $index;
                final String $name;
                final b $this_generateNavArguments;
                final Map $typeMap;

                {
                    this.$this_generateNavArguments = b0;
                    this.$index = v;
                    this.$typeMap = map0;
                    this.$name = s;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((n)object0));
                    return L.INSTANCE;
                }

                public final void invoke(n n0) {
                    kotlin.jvm.internal.A.checkNotNullParameter(n0, "$this$navArgument");
                    r r0 = this.$this_generateNavArguments.getDescriptor().getElementDescriptor(this.$index);
                    boolean z = r0.isNullable();
                    t0 t00 = RouteSerializerKt.a(r0, this.$typeMap);
                    if(t00 != null) {
                        n0.setType(t00);
                        n0.setNullable(z);
                        if(this.$this_generateNavArguments.getDescriptor().isElementOptional(this.$index)) {
                            n0.setUnknownDefaultValuePresent$navigation_common_release(true);
                        }
                        return;
                    }
                    String s = r0.getSerialName();
                    String s1 = this.$this_generateNavArguments.getDescriptor().getSerialName();
                    throw new IllegalArgumentException(RouteSerializerKt.b(this.$name, s, s1, this.$typeMap.toString()));
                }
            }));
        }
        return list0;
    }

    public static List generateNavArguments$default(b b0, Map map0, int v, Object object0) {
        if((v & 1) != 0) {
            map0 = G0.emptyMap();
        }
        return RouteSerializerKt.generateNavArguments(b0, map0);
    }

    public static final String generateRoutePattern(b b0, Map map0, String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(b0, "<this>");
        kotlin.jvm.internal.A.checkNotNullParameter(map0, "typeMap");
        androidx.navigation.serialization.RouteSerializerKt.generateRoutePattern.1 routeSerializerKt$generateRoutePattern$10 = new U7.a(b0) {
            final b $this_generateRoutePattern;

            {
                this.$this_generateRoutePattern = b0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                StringBuilder stringBuilder0 = new StringBuilder("Cannot generate route pattern from polymorphic class ");
                d d0 = kotlinx.serialization.descriptors.b.getCapturedKClass(this.$this_generateRoutePattern.getDescriptor());
                throw new IllegalArgumentException(j0.r(stringBuilder0, (d0 == null ? null : d0.getSimpleName()), ". Routes can only be generated from concrete classes or objects."));
            }
        };
        if(b0 instanceof PolymorphicSerializer) {
            routeSerializerKt$generateRoutePattern$10.invoke();
        }
        s s1 = s == null ? new s(b0) : new s(s, b0);
        androidx.navigation.serialization.RouteSerializerKt.generateRoutePattern.2 routeSerializerKt$generateRoutePattern$20 = new U7.q(s1) {
            final s $builder;

            {
                this.$builder = s0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((Number)object0).intValue(), ((String)object1), ((t0)object2));
                return L.INSTANCE;
            }

            public final void invoke(int v, String s, t0 t00) {
                kotlin.jvm.internal.A.checkNotNullParameter(s, "argName");
                kotlin.jvm.internal.A.checkNotNullParameter(t00, "navType");
                this.$builder.appendPattern(v, s, t00);
            }
        };
        int v = b0.getDescriptor().getElementsCount();
        for(int v1 = 0; v1 < v; ++v1) {
            String s2 = b0.getDescriptor().getElementName(v1);
            t0 t00 = RouteSerializerKt.a(b0.getDescriptor().getElementDescriptor(v1), map0);
            if(t00 == null) {
                throw new IllegalArgumentException(RouteSerializerKt.b(s2, b0.getDescriptor().getElementDescriptor(v1).getSerialName(), b0.getDescriptor().getSerialName(), map0.toString()));
            }
            routeSerializerKt$generateRoutePattern$20.invoke(v1, s2, t00);
        }
        return s1.build();
    }

    public static String generateRoutePattern$default(b b0, Map map0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            map0 = G0.emptyMap();
        }
        if((v & 2) != 0) {
            s = null;
        }
        return RouteSerializerKt.generateRoutePattern(b0, map0, s);
    }

    public static final String generateRouteWithArgs(Object object0, Map map0) {
        kotlin.jvm.internal.A.checkNotNullParameter(object0, "route");
        kotlin.jvm.internal.A.checkNotNullParameter(map0, "typeMap");
        b b0 = j.serializer(G.getOrCreateKotlinClass(object0.getClass()));
        Map map1 = new t(b0, map0).encodeToArgMap(object0);
        s s0 = new s(b0);
        androidx.navigation.serialization.RouteSerializerKt.generateRouteWithArgs.1 routeSerializerKt$generateRouteWithArgs$10 = new U7.q(map1, s0) {
            final Map $argMap;
            final s $builder;

            {
                this.$argMap = map0;
                this.$builder = s0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((Number)object0).intValue(), ((String)object1), ((t0)object2));
                return L.INSTANCE;
            }

            public final void invoke(int v, String s, t0 t00) {
                kotlin.jvm.internal.A.checkNotNullParameter(s, "argName");
                kotlin.jvm.internal.A.checkNotNullParameter(t00, "navType");
                Object object0 = this.$argMap.get(s);
                kotlin.jvm.internal.A.checkNotNull(object0);
                this.$builder.appendArg(v, s, t00, ((List)object0));
            }
        };
        int v = b0.getDescriptor().getElementsCount();
        for(int v1 = 0; v1 < v; ++v1) {
            String s1 = b0.getDescriptor().getElementName(v1);
            t0 t00 = (t0)map0.get(s1);
            if(t00 == null) {
                throw new IllegalStateException(("Cannot locate NavType for argument [" + s1 + ']').toString());
            }
            routeSerializerKt$generateRouteWithArgs$10.invoke(v1, s1, t00);
        }
        return s0.build();
    }

    public static final boolean isValueClass(r r0) {
        kotlin.jvm.internal.A.checkNotNullParameter(r0, "<this>");
        return kotlin.jvm.internal.A.areEqual(r0.getKind(), kotlinx.serialization.descriptors.A.INSTANCE) && r0.isInline() && r0.getElementsCount() == 1;
    }
}

