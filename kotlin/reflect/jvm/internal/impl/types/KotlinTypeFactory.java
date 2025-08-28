package kotlin.reflect.jvm.internal.impl.types;

import U7.l;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.resolve.constants.r;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import v8.i;

public final class KotlinTypeFactory {
    public static final KotlinTypeFactory INSTANCE;

    static {
        KotlinTypeFactory.INSTANCE = new KotlinTypeFactory();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final M access$refineConstructor(KotlinTypeFactory kotlinTypeFactory0, x0 x00, k k0, List list0) {
        kotlinTypeFactory0.getClass();
        h h0 = x00.getDeclarationDescriptor();
        if(h0 != null) {
            h h1 = k0.refineDescriptor(h0);
            if(h1 != null) {
                if(h1 instanceof u0) {
                    return new M(KotlinTypeFactory.computeExpandedType(((u0)h1), list0), null);
                }
                x0 x01 = h1.getTypeConstructor().refine(k0);
                A.checkNotNullExpressionValue(x01, "descriptor.typeConstruct…refine(kotlinTypeRefiner)");
                return new M(null, x01);
            }
        }
        return null;
    }

    public static final T computeExpandedType(u0 u00, List list0) {
        A.checkNotNullParameter(u00, "<this>");
        A.checkNotNullParameter(list0, "arguments");
        return new d0(g0.INSTANCE, false).expand(f0.Companion.create(null, u00, list0), m0.Companion.getEmpty());
    }

    public static final U0 flexibleType(T t0, T t1) {
        A.checkNotNullParameter(t0, "lowerBound");
        A.checkNotNullParameter(t1, "upperBound");
        return A.areEqual(t0, t1) ? t0 : new G(t0, t1);
    }

    public static final T integerLiteralType(m0 m00, r r0, boolean z) {
        A.checkNotNullParameter(m00, "attributes");
        A.checkNotNullParameter(r0, "constructor");
        return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(m00, r0, h0.emptyList(), z, i.createErrorScope(ErrorScopeKind.INTEGER_LITERAL_TYPE_SCOPE, true, new String[]{"unknown integer literal type"}));
    }

    public static final T simpleNotNullType(m0 m00, f f0, List list0) {
        A.checkNotNullParameter(m00, "attributes");
        A.checkNotNullParameter(f0, "descriptor");
        A.checkNotNullParameter(list0, "arguments");
        x0 x00 = f0.getTypeConstructor();
        A.checkNotNullExpressionValue(x00, "descriptor.typeConstructor");
        return KotlinTypeFactory.simpleType$default(m00, x00, list0, false, null, 16, null);
    }

    public static final T simpleType(T t0, m0 m00, x0 x00, List list0, boolean z) {
        A.checkNotNullParameter(t0, "baseType");
        A.checkNotNullParameter(m00, "annotations");
        A.checkNotNullParameter(x00, "constructor");
        A.checkNotNullParameter(list0, "arguments");
        return KotlinTypeFactory.simpleType$default(m00, x00, list0, z, null, 16, null);
    }

    public static final T simpleType(m0 m00, x0 x00, List list0, boolean z) {
        A.checkNotNullParameter(m00, "attributes");
        A.checkNotNullParameter(x00, "constructor");
        A.checkNotNullParameter(list0, "arguments");
        return KotlinTypeFactory.simpleType$default(m00, x00, list0, z, null, 16, null);
    }

    public static final T simpleType(m0 m00, x0 x00, List list0, boolean z, k k0) {
        A.checkNotNullParameter(m00, "attributes");
        A.checkNotNullParameter(x00, "constructor");
        A.checkNotNullParameter(list0, "arguments");
        if(m00.isEmpty() && list0.isEmpty() && !z && x00.getDeclarationDescriptor() != null) {
            h h0 = x00.getDeclarationDescriptor();
            A.checkNotNull(h0);
            T t0 = h0.getDefaultType();
            A.checkNotNullExpressionValue(t0, "constructor.declarationDescriptor!!.defaultType");
            return t0;
        }
        KotlinTypeFactory.INSTANCE.getClass();
        h h1 = x00.getDeclarationDescriptor();
        if(h1 instanceof v0) {
            return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(m00, x00, list0, z, ((v0)h1).getDefaultType().getMemberScope(), new l(x00, list0, m00, z) {
                final List $arguments;
                final m0 $attributes;
                final x0 $constructor;
                final boolean $nullable;

                {
                    this.$constructor = x00;
                    this.$arguments = list0;
                    this.$attributes = m00;
                    this.$nullable = z;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((k)object0));
                }

                public final T invoke(k k0) {
                    A.checkNotNullParameter(k0, "refiner");
                    M m0 = KotlinTypeFactory.access$refineConstructor(KotlinTypeFactory.INSTANCE, this.$constructor, k0, this.$arguments);
                    if(m0 == null) {
                        return null;
                    }
                    T t0 = m0.getExpandedType();
                    if(t0 != null) {
                        return t0;
                    }
                    x0 x00 = m0.getRefinedConstructor();
                    A.checkNotNull(x00);
                    return KotlinTypeFactory.simpleType(this.$attributes, x00, this.$arguments, this.$nullable, k0);
                }
            });
        }
        if(h1 instanceof f) {
            if(k0 == null) {
                k0 = DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtilsKt.getModule(h1));
            }
            return list0.isEmpty() ? KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(m00, x00, list0, z, kotlin.reflect.jvm.internal.impl.descriptors.impl.M.getRefinedUnsubstitutedMemberScopeIfPossible(((f)h1), k0), new l(x00, list0, m00, z) {
                final List $arguments;
                final m0 $attributes;
                final x0 $constructor;
                final boolean $nullable;

                {
                    this.$constructor = x00;
                    this.$arguments = list0;
                    this.$attributes = m00;
                    this.$nullable = z;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((k)object0));
                }

                public final T invoke(k k0) {
                    A.checkNotNullParameter(k0, "refiner");
                    M m0 = KotlinTypeFactory.access$refineConstructor(KotlinTypeFactory.INSTANCE, this.$constructor, k0, this.$arguments);
                    if(m0 == null) {
                        return null;
                    }
                    T t0 = m0.getExpandedType();
                    if(t0 != null) {
                        return t0;
                    }
                    x0 x00 = m0.getRefinedConstructor();
                    A.checkNotNull(x00);
                    return KotlinTypeFactory.simpleType(this.$attributes, x00, this.$arguments, this.$nullable, k0);
                }
            }) : KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(m00, x00, list0, z, kotlin.reflect.jvm.internal.impl.descriptors.impl.M.getRefinedMemberScopeIfPossible(((f)h1), A0.Companion.create(x00, list0), k0), new l(x00, list0, m00, z) {
                final List $arguments;
                final m0 $attributes;
                final x0 $constructor;
                final boolean $nullable;

                {
                    this.$constructor = x00;
                    this.$arguments = list0;
                    this.$attributes = m00;
                    this.$nullable = z;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((k)object0));
                }

                public final T invoke(k k0) {
                    A.checkNotNullParameter(k0, "refiner");
                    M m0 = KotlinTypeFactory.access$refineConstructor(KotlinTypeFactory.INSTANCE, this.$constructor, k0, this.$arguments);
                    if(m0 == null) {
                        return null;
                    }
                    T t0 = m0.getExpandedType();
                    if(t0 != null) {
                        return t0;
                    }
                    x0 x00 = m0.getRefinedConstructor();
                    A.checkNotNull(x00);
                    return KotlinTypeFactory.simpleType(this.$attributes, x00, this.$arguments, this.$nullable, k0);
                }
            });
        }
        if(h1 instanceof u0) {
            String s = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.r)(((u0)h1))).getName().toString();
            A.checkNotNullExpressionValue(s, "descriptor.name.toString()");
            return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(m00, x00, list0, z, i.createErrorScope(ErrorScopeKind.SCOPE_FOR_ABBREVIATION_TYPE, true, new String[]{s}), new l(x00, list0, m00, z) {
                final List $arguments;
                final m0 $attributes;
                final x0 $constructor;
                final boolean $nullable;

                {
                    this.$constructor = x00;
                    this.$arguments = list0;
                    this.$attributes = m00;
                    this.$nullable = z;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((k)object0));
                }

                public final T invoke(k k0) {
                    A.checkNotNullParameter(k0, "refiner");
                    M m0 = KotlinTypeFactory.access$refineConstructor(KotlinTypeFactory.INSTANCE, this.$constructor, k0, this.$arguments);
                    if(m0 == null) {
                        return null;
                    }
                    T t0 = m0.getExpandedType();
                    if(t0 != null) {
                        return t0;
                    }
                    x0 x00 = m0.getRefinedConstructor();
                    A.checkNotNull(x00);
                    return KotlinTypeFactory.simpleType(this.$attributes, x00, this.$arguments, this.$nullable, k0);
                }
            });
        }
        if(!(x00 instanceof IntersectionTypeConstructor)) {
            throw new IllegalStateException("Unsupported classifier: " + h1 + " for constructor: " + x00);
        }
        return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(m00, x00, list0, z, ((IntersectionTypeConstructor)x00).createScopeForKotlinType(), new l(x00, list0, m00, z) {
            final List $arguments;
            final m0 $attributes;
            final x0 $constructor;
            final boolean $nullable;

            {
                this.$constructor = x00;
                this.$arguments = list0;
                this.$attributes = m00;
                this.$nullable = z;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((k)object0));
            }

            public final T invoke(k k0) {
                A.checkNotNullParameter(k0, "refiner");
                M m0 = KotlinTypeFactory.access$refineConstructor(KotlinTypeFactory.INSTANCE, this.$constructor, k0, this.$arguments);
                if(m0 == null) {
                    return null;
                }
                T t0 = m0.getExpandedType();
                if(t0 != null) {
                    return t0;
                }
                x0 x00 = m0.getRefinedConstructor();
                A.checkNotNull(x00);
                return KotlinTypeFactory.simpleType(this.$attributes, x00, this.$arguments, this.$nullable, k0);
            }
        });
    }

    public static T simpleType$default(T t0, m0 m00, x0 x00, List list0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            m00 = t0.getAttributes();
        }
        if((v & 4) != 0) {
            x00 = t0.getConstructor();
        }
        if((v & 8) != 0) {
            list0 = t0.getArguments();
        }
        if((v & 16) != 0) {
            z = t0.isMarkedNullable();
        }
        return KotlinTypeFactory.simpleType(t0, m00, x00, list0, z);
    }

    public static T simpleType$default(m0 m00, x0 x00, List list0, boolean z, k k0, int v, Object object0) {
        if((v & 16) != 0) {
            k0 = null;
        }
        return KotlinTypeFactory.simpleType(m00, x00, list0, z, k0);
    }

    public static final T simpleTypeWithNonTrivialMemberScope(m0 m00, x0 x00, List list0, boolean z, o o0) {
        A.checkNotNullParameter(m00, "attributes");
        A.checkNotNullParameter(x00, "constructor");
        A.checkNotNullParameter(list0, "arguments");
        A.checkNotNullParameter(o0, "memberScope");
        T t0 = new U(x00, list0, z, o0, new l(x00, list0, m00, z, o0) {
            final List $arguments;
            final m0 $attributes;
            final x0 $constructor;
            final o $memberScope;
            final boolean $nullable;

            {
                this.$constructor = x00;
                this.$arguments = list0;
                this.$attributes = m00;
                this.$nullable = z;
                this.$memberScope = o0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((k)object0));
            }

            public final T invoke(k k0) {
                A.checkNotNullParameter(k0, "kotlinTypeRefiner");
                M m0 = KotlinTypeFactory.access$refineConstructor(KotlinTypeFactory.INSTANCE, this.$constructor, k0, this.$arguments);
                if(m0 == null) {
                    return null;
                }
                T t0 = m0.getExpandedType();
                if(t0 != null) {
                    return t0;
                }
                x0 x00 = m0.getRefinedConstructor();
                A.checkNotNull(x00);
                return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(this.$attributes, x00, this.$arguments, this.$nullable, this.$memberScope);
            }
        });
        return !m00.isEmpty() ? new V(t0, m00) : t0;
    }

    public static final T simpleTypeWithNonTrivialMemberScope(m0 m00, x0 x00, List list0, boolean z, o o0, l l0) {
        A.checkNotNullParameter(m00, "attributes");
        A.checkNotNullParameter(x00, "constructor");
        A.checkNotNullParameter(list0, "arguments");
        A.checkNotNullParameter(o0, "memberScope");
        A.checkNotNullParameter(l0, "refinedTypeFactory");
        T t0 = new U(x00, list0, z, o0, l0);
        return !m00.isEmpty() ? new V(t0, m00) : t0;
    }
}

