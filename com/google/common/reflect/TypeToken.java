package com.google.common.reflect;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.j0;
import com.google.common.base.k0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.R1;
import com.google.common.collect.j2;
import com.google.common.collect.m1;
import com.google.common.collect.y1;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;

public abstract class TypeToken extends f implements Serializable {
    final class ClassSet extends TypeSet {
        private transient ImmutableSet classes;
        private static final long serialVersionUID;

        private ClassSet(TypeToken typeToken0) {
            TypeToken.this = typeToken0;
            super(typeToken0);
        }

        public ClassSet(TypeToken typeToken0, p p0) {
            this(typeToken0);
        }

        @Override  // com.google.common.reflect.TypeToken$TypeSet
        public TypeSet classes() {
            return this;
        }

        @Override  // com.google.common.reflect.TypeToken$TypeSet
        public Object delegate() {
            return this.delegate();
        }

        @Override  // com.google.common.reflect.TypeToken$TypeSet
        public Collection delegate() {
            return this.delegate();
        }

        @Override  // com.google.common.reflect.TypeToken$TypeSet
        public Set delegate() {
            ImmutableSet immutableSet0 = this.classes;
            if(immutableSet0 == null) {
                immutableSet0 = m1.from(new u(w.a).b(ImmutableList.of(TypeToken.this))).filter(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).toSet();
                this.classes = immutableSet0;
            }
            return immutableSet0;
        }

        @Override  // com.google.common.reflect.TypeToken$TypeSet
        public TypeSet interfaces() {
            throw new UnsupportedOperationException("classes().interfaces() not supported.");
        }

        @Override  // com.google.common.reflect.TypeToken$TypeSet
        public Set rawTypes() {
            return ImmutableSet.copyOf(new u(w.b).b(TypeToken.this.getRawTypes()));
        }

        private Object readResolve() {
            return TypeToken.this.getTypes().classes();
        }
    }

    final class InterfaceSet extends TypeSet {
        private final transient TypeSet allTypes;
        private transient ImmutableSet interfaces;
        private static final long serialVersionUID;

        public InterfaceSet(TypeToken typeToken0, TypeSet typeToken$TypeSet0) {
            TypeToken.this = typeToken0;
            super(typeToken0);
            this.allTypes = typeToken$TypeSet0;
        }

        @Override  // com.google.common.reflect.TypeToken$TypeSet
        public TypeSet classes() {
            throw new UnsupportedOperationException("interfaces().classes() not supported.");
        }

        @Override  // com.google.common.reflect.TypeToken$TypeSet
        public Object delegate() {
            return this.delegate();
        }

        @Override  // com.google.common.reflect.TypeToken$TypeSet
        public Collection delegate() {
            return this.delegate();
        }

        @Override  // com.google.common.reflect.TypeToken$TypeSet
        public Set delegate() {
            ImmutableSet immutableSet0 = this.interfaces;
            if(immutableSet0 == null) {
                immutableSet0 = m1.from(this.allTypes).filter(TypeFilter.INTERFACE_ONLY).toSet();
                this.interfaces = immutableSet0;
            }
            return immutableSet0;
        }

        @Override  // com.google.common.reflect.TypeToken$TypeSet
        public TypeSet interfaces() {
            return this;
        }

        @Override  // com.google.common.reflect.TypeToken$TypeSet
        public Set rawTypes() {
            ImmutableSet immutableSet0 = TypeToken.this.getRawTypes();
            return m1.from(w.b.b(immutableSet0)).filter(new s()).toSet();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        private Object readResolve() {
            return TypeToken.this.getTypes().interfaces();
        }
    }

    static final class SimpleTypeToken extends TypeToken {
        private static final long serialVersionUID;

        public SimpleTypeToken(Type type0) {
            super(type0, null);
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    static abstract class TypeFilter extends Enum implements k0 {
        private static final TypeFilter[] $VALUES;
        public static final enum TypeFilter IGNORE_TYPE_VARIABLE_OR_WILDCARD;
        public static final enum TypeFilter INTERFACE_ONLY;

        private static TypeFilter[] $values() [...] // Inlined contents

        static {
            TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD = new TypeFilter("IGNORE_TYPE_VARIABLE_OR_WILDCARD", 0) {
                {
                    super(s, v, null);
                }

                // 去混淆评级： 低(20)
                public boolean apply(TypeToken typeToken0) {
                    return !(typeToken0.runtimeType instanceof TypeVariable) && !(typeToken0.runtimeType instanceof WildcardType);
                }

                @Override  // com.google.common.reflect.TypeToken$TypeFilter
                public boolean apply(Object object0) {
                    return this.apply(((TypeToken)object0));
                }
            };
            TypeFilter.INTERFACE_ONLY = new TypeFilter("INTERFACE_ONLY", 1) {
                {
                    super(s, v, null);
                }

                public boolean apply(TypeToken typeToken0) {
                    return typeToken0.getRawType().isInterface();
                }

                @Override  // com.google.common.reflect.TypeToken$TypeFilter
                public boolean apply(Object object0) {
                    return this.apply(((TypeToken)object0));
                }
            };
            TypeFilter.$VALUES = new TypeFilter[]{TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD, TypeFilter.INTERFACE_ONLY};
        }

        private TypeFilter(String s, int v) {
            super(s, v);
        }

        public TypeFilter(String s, int v, p p0) {
            this(s, v);
        }

        @Override  // com.google.common.base.k0
        public abstract boolean apply(Object arg1);

        public static TypeFilter valueOf(String s) {
            return (TypeFilter)Enum.valueOf(TypeFilter.class, s);
        }

        public static TypeFilter[] values() {
            return (TypeFilter[])TypeFilter.$VALUES.clone();
        }
    }

    public class TypeSet extends y1 implements Serializable {
        private static final long serialVersionUID;
        private transient ImmutableSet types;

        public TypeSet(TypeToken typeToken0) {
            TypeToken.this = typeToken0;
            super();
        }

        public TypeSet classes() {
            return new ClassSet(TypeToken.this, null);
        }

        @Override  // com.google.common.collect.y1
        public Object delegate() {
            return this.delegate();
        }

        @Override  // com.google.common.collect.y1
        public Collection delegate() {
            return this.delegate();
        }

        @Override  // com.google.common.collect.y1
        public Set delegate() {
            ImmutableSet immutableSet0 = this.types;
            if(immutableSet0 == null) {
                ImmutableList immutableList0 = ImmutableList.of(TypeToken.this);
                immutableSet0 = m1.from(w.a.b(immutableList0)).filter(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).toSet();
                this.types = immutableSet0;
            }
            return immutableSet0;
        }

        public TypeSet interfaces() {
            return new InterfaceSet(TypeToken.this, this);
        }

        public Set rawTypes() {
            ImmutableSet immutableSet0 = TypeToken.this.getRawTypes();
            return ImmutableSet.copyOf(w.b.b(immutableSet0));
        }
    }

    private transient o covariantTypeResolver;
    private transient o invariantTypeResolver;
    private final Type runtimeType;
    private static final long serialVersionUID = 0x327B23B1BEFE387CL;

    public TypeToken() {
        super();
        Type type0 = this.capture();
        this.runtimeType = type0;
        j0.checkState(!(type0 instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", type0);
    }

    public TypeToken(Class class0) {
        super();
        Type type0 = this.capture();
        if(type0 instanceof Class) {
            this.runtimeType = type0;
            return;
        }
        o o0 = new o();
        j0.checkNotNull(class0);
        i i0 = new i();
        i0.visit(new Type[]{class0});
        this.runtimeType = o0.d(ImmutableMap.copyOf(((HashMap)i0.c))).resolveType(type0);
    }

    private TypeToken(Type type0) {
        super();
        this.runtimeType = (Type)j0.checkNotNull(type0);
    }

    public TypeToken(Type type0, p p0) {
        this(type0);
    }

    private static r any(Type[] arr_type) {
        return new r(arr_type, true);
    }

    private TypeToken boundAsSuperclass(Type type0) {
        TypeToken typeToken0 = TypeToken.of(type0);
        return typeToken0.getRawType().isInterface() ? null : typeToken0;
    }

    private ImmutableList boundsAsInterfaces(Type[] arr_type) {
        R1 r10 = ImmutableList.builder();
        for(int v = 0; v < arr_type.length; ++v) {
            TypeToken typeToken0 = TypeToken.of(arr_type[v]);
            if(typeToken0.getRawType().isInterface()) {
                r10.add(typeToken0);
            }
        }
        return r10.build();
    }

    private static Type canonicalizeTypeArg(TypeVariable typeVariable0, Type type0) {
        return type0 instanceof WildcardType ? TypeToken.canonicalizeWildcardType(typeVariable0, ((WildcardType)type0)) : TypeToken.canonicalizeWildcardsInType(type0);
    }

    private static WildcardType canonicalizeWildcardType(TypeVariable typeVariable0, WildcardType wildcardType0) {
        Type[] arr_type = typeVariable0.getBounds();
        ArrayList arrayList0 = new ArrayList();
        Type[] arr_type1 = wildcardType0.getUpperBounds();
        for(int v = 0; v < arr_type1.length; ++v) {
            Type type0 = arr_type1[v];
            if(!TypeToken.any(arr_type).a(type0)) {
                arrayList0.add(TypeToken.canonicalizeWildcardsInType(type0));
            }
        }
        return new Types.WildcardTypeImpl(wildcardType0.getLowerBounds(), ((Type[])arrayList0.toArray(new Type[0])));
    }

    private static ParameterizedType canonicalizeWildcardsInParameterizedType(ParameterizedType parameterizedType0) {
        Class class0 = (Class)parameterizedType0.getRawType();
        TypeVariable[] arr_typeVariable = class0.getTypeParameters();
        Type[] arr_type = parameterizedType0.getActualTypeArguments();
        for(int v = 0; v < arr_type.length; ++v) {
            arr_type[v] = TypeToken.canonicalizeTypeArg(arr_typeVariable[v], arr_type[v]);
        }
        return F.f(parameterizedType0.getOwnerType(), class0, arr_type);
    }

    private static Type canonicalizeWildcardsInType(Type type0) {
        if(type0 instanceof ParameterizedType) {
            return TypeToken.canonicalizeWildcardsInParameterizedType(((ParameterizedType)type0));
        }
        return type0 instanceof GenericArrayType ? F.d(TypeToken.canonicalizeWildcardsInType(((GenericArrayType)type0).getGenericComponentType())) : type0;
    }

    public final c constructor(Constructor constructor0) {
        j0.checkArgument(constructor0.getDeclaringClass() == this.getRawType(), "%s not declared by %s", constructor0, this.getRawType());
        return new q(this, constructor0);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof TypeToken ? this.runtimeType.equals(((TypeToken)object0).runtimeType) : false;
    }

    private static r every(Type[] arr_type) {
        return new r(arr_type, false);
    }

    private TypeToken getArraySubtype(Class class0) {
        Class class1 = class0.getComponentType();
        if(class1 != null) {
            TypeToken typeToken0 = this.getComponentType();
            Objects.requireNonNull(typeToken0);
            return TypeToken.of(TypeToken.newArrayClassOrGenericArrayType(typeToken0.getSubtype(class1).runtimeType));
        }
        String s = String.valueOf(class0);
        String s1 = String.valueOf(this);
        throw new IllegalArgumentException(a.i(s1.length() + (s.length() + 36), s, " does not appear to be a subtype of ", s1));
    }

    private TypeToken getArraySupertype(Class class0) {
        TypeToken typeToken0 = this.getComponentType();
        if(typeToken0 != null) {
            Class class1 = class0.getComponentType();
            Objects.requireNonNull(class1);
            return TypeToken.of(TypeToken.newArrayClassOrGenericArrayType(typeToken0.getSupertype(class1).runtimeType));
        }
        String s = String.valueOf(class0);
        String s1 = String.valueOf(this);
        throw new IllegalArgumentException(a.i(s1.length() + (s.length() + 23), s, " isn\'t a super type of ", s1));
    }

    public final TypeToken getComponentType() {
        Type type0 = F.c(this.runtimeType);
        return type0 == null ? null : TypeToken.of(type0);
    }

    private o getCovariantTypeResolver() {
        o o0 = this.covariantTypeResolver;
        if(o0 == null) {
            o o1 = new o();
            j0.checkNotNull(this.runtimeType);
            i i0 = new i();
            i0.visit(new Type[]{this.runtimeType});
            o0 = o1.d(ImmutableMap.copyOf(((HashMap)i0.c)));
            this.covariantTypeResolver = o0;
        }
        return o0;
    }

    public final ImmutableList getGenericInterfaces() {
        Type type0 = this.runtimeType;
        if(type0 instanceof TypeVariable) {
            return this.boundsAsInterfaces(((TypeVariable)type0).getBounds());
        }
        if(type0 instanceof WildcardType) {
            return this.boundsAsInterfaces(((WildcardType)type0).getUpperBounds());
        }
        R1 r10 = ImmutableList.builder();
        Type[] arr_type = this.getRawType().getGenericInterfaces();
        for(int v = 0; v < arr_type.length; ++v) {
            r10.add(this.resolveSupertype(arr_type[v]));
        }
        return r10.build();
    }

    public final TypeToken getGenericSuperclass() {
        Type type0 = this.runtimeType;
        if(type0 instanceof TypeVariable) {
            return this.boundAsSuperclass(((TypeVariable)type0).getBounds()[0]);
        }
        if(type0 instanceof WildcardType) {
            return this.boundAsSuperclass(((WildcardType)type0).getUpperBounds()[0]);
        }
        Type type1 = this.getRawType().getGenericSuperclass();
        return type1 == null ? null : this.resolveSupertype(type1);
    }

    private o getInvariantTypeResolver() {
        o o0 = this.invariantTypeResolver;
        if(o0 == null) {
            Type type0 = n.b.a(this.runtimeType);
            o o1 = new o();
            j0.checkNotNull(type0);
            i i0 = new i();
            i0.visit(new Type[]{type0});
            o0 = o1.d(ImmutableMap.copyOf(((HashMap)i0.c)));
            this.invariantTypeResolver = o0;
        }
        return o0;
    }

    private Type getOwnerTypeIfPresent() {
        Type type0 = this.runtimeType;
        if(type0 instanceof ParameterizedType) {
            return ((ParameterizedType)type0).getOwnerType();
        }
        return type0 instanceof Class ? ((Class)type0).getEnclosingClass() : null;
    }

    public final Class getRawType() {
        return this.getRawTypes().iterator().next();
    }

    private ImmutableSet getRawTypes() {
        j2 j20 = ImmutableSet.builder();
        new i(j20, 2).visit(new Type[]{this.runtimeType});
        return j20.build();
    }

    public final TypeToken getSubtype(Class class0) {
        j0.checkArgument(!(this.runtimeType instanceof TypeVariable), "Cannot get subtype of type variable <%s>", this);
        Type type0 = this.runtimeType;
        if(type0 instanceof WildcardType) {
            return this.getSubtypeFromLowerBounds(class0, ((WildcardType)type0).getLowerBounds());
        }
        if(this.isArray()) {
            return this.getArraySubtype(class0);
        }
        j0.checkArgument(this.getRawType().isAssignableFrom(class0), "%s isn\'t a subclass of %s", class0, this);
        TypeToken typeToken0 = TypeToken.of(this.resolveTypeArgsForSubclass(class0));
        j0.checkArgument(typeToken0.isSubtypeOf(this), "%s does not appear to be a subtype of %s", typeToken0, this);
        return typeToken0;
    }

    private TypeToken getSubtypeFromLowerBounds(Class class0, Type[] arr_type) {
        if(arr_type.length > 0) {
            return TypeToken.of(arr_type[0]).getSubtype(class0);
        }
        String s = String.valueOf(class0);
        String s1 = String.valueOf(this);
        throw new IllegalArgumentException(a.i(s1.length() + (s.length() + 21), s, " isn\'t a subclass of ", s1));
    }

    public final TypeToken getSupertype(Class class0) {
        j0.checkArgument(this.someRawTypeIsSubclassOf(class0), "%s is not a super class of %s", class0, this);
        Type type0 = this.runtimeType;
        if(type0 instanceof TypeVariable) {
            return this.getSupertypeFromUpperBounds(class0, ((TypeVariable)type0).getBounds());
        }
        if(type0 instanceof WildcardType) {
            return this.getSupertypeFromUpperBounds(class0, ((WildcardType)type0).getUpperBounds());
        }
        return class0.isArray() ? this.getArraySupertype(class0) : this.resolveSupertype(TypeToken.toGenericType(class0).runtimeType);
    }

    private TypeToken getSupertypeFromUpperBounds(Class class0, Type[] arr_type) {
        for(int v = 0; v < arr_type.length; ++v) {
            TypeToken typeToken0 = TypeToken.of(arr_type[v]);
            if(typeToken0.isSubtypeOf(class0)) {
                return typeToken0.getSupertype(class0);
            }
        }
        String s = String.valueOf(class0);
        String s1 = String.valueOf(this);
        throw new IllegalArgumentException(a.i(s1.length() + (s.length() + 23), s, " isn\'t a super type of ", s1));
    }

    public final Type getType() {
        return this.runtimeType;
    }

    public final TypeSet getTypes() {
        return new TypeSet(this);
    }

    @Override
    public int hashCode() {
        return this.runtimeType.hashCode();
    }

    private boolean is(Type type0, TypeVariable typeVariable0) {
        boolean z;
        if(this.runtimeType.equals(type0)) {
            return true;
        }
        if(type0 instanceof WildcardType) {
            WildcardType wildcardType0 = TypeToken.canonicalizeWildcardType(typeVariable0, ((WildcardType)type0));
            r r0 = TypeToken.every(wildcardType0.getUpperBounds());
            r0.getClass();
            TypeToken typeToken0 = TypeToken.of(this.runtimeType);
            Type[] arr_type = r0.a;
            for(int v = 0; true; ++v) {
                z = r0.b;
                if(v >= arr_type.length) {
                    z = !z;
                    break;
                }
                if(typeToken0.isSubtypeOf(arr_type[v]) == z) {
                    break;
                }
            }
            return z && TypeToken.every(wildcardType0.getLowerBounds()).a(this.runtimeType);
        }
        return TypeToken.canonicalizeWildcardsInType(this.runtimeType).equals(TypeToken.canonicalizeWildcardsInType(type0));
    }

    public final boolean isArray() {
        return this.getComponentType() != null;
    }

    private boolean isOwnedBySubtypeOf(Type type0) {
        for(Object object0: this.getTypes()) {
            Type type1 = ((TypeToken)object0).getOwnerTypeIfPresent();
            if(type1 != null && TypeToken.of(type1).isSubtypeOf(type0)) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    // 去混淆评级： 低(20)
    public final boolean isPrimitive() {
        return this.runtimeType instanceof Class && ((Class)this.runtimeType).isPrimitive();
    }

    public final boolean isSubtypeOf(TypeToken typeToken0) {
        return this.isSubtypeOf(typeToken0.getType());
    }

    public final boolean isSubtypeOf(Type type0) {
        boolean z;
        j0.checkNotNull(type0);
        int v = 0;
        if(type0 instanceof WildcardType) {
            r r0 = TypeToken.any(((WildcardType)type0).getLowerBounds());
            r0.getClass();
            TypeToken typeToken0 = TypeToken.of(this.runtimeType);
            Type[] arr_type = r0.a;
            while(true) {
                z = r0.b;
                if(v >= arr_type.length) {
                    break;
                }
                if(typeToken0.isSubtypeOf(arr_type[v]) != z) {
                    ++v;
                    continue;
                }
                return z;
            }
            return !z;
        }
        Type type1 = this.runtimeType;
        if(type1 instanceof WildcardType) {
            return TypeToken.any(((WildcardType)type1).getUpperBounds()).a(type0);
        }
        if(type1 instanceof TypeVariable) {
            if(type1.equals(type0) || TypeToken.any(((TypeVariable)this.runtimeType).getBounds()).a(type0)) {
                v = 1;
            }
            return v != 0;
        }
        if(type1 instanceof GenericArrayType) {
            return TypeToken.of(type0).isSupertypeOfArray(((GenericArrayType)this.runtimeType));
        }
        if(type0 instanceof Class) {
            return this.someRawTypeIsSubclassOf(((Class)type0));
        }
        if(type0 instanceof ParameterizedType) {
            return this.isSubtypeOfParameterizedType(((ParameterizedType)type0));
        }
        return type0 instanceof GenericArrayType ? this.isSubtypeOfArrayType(((GenericArrayType)type0)) : false;
    }

    private boolean isSubtypeOfArrayType(GenericArrayType genericArrayType0) {
        Type type0 = this.runtimeType;
        if(type0 instanceof Class) {
            return ((Class)type0).isArray() ? TypeToken.of(((Class)type0).getComponentType()).isSubtypeOf(genericArrayType0.getGenericComponentType()) : false;
        }
        return type0 instanceof GenericArrayType ? TypeToken.of(((GenericArrayType)type0).getGenericComponentType()).isSubtypeOf(genericArrayType0.getGenericComponentType()) : false;
    }

    private boolean isSubtypeOfParameterizedType(ParameterizedType parameterizedType0) {
        Class class0 = TypeToken.of(parameterizedType0).getRawType();
        if(!this.someRawTypeIsSubclassOf(class0)) {
            return false;
        }
        TypeVariable[] arr_typeVariable = class0.getTypeParameters();
        Type[] arr_type = parameterizedType0.getActualTypeArguments();
        for(int v = 0; v < arr_typeVariable.length; ++v) {
            if(!TypeToken.of(this.getCovariantTypeResolver().resolveType(arr_typeVariable[v])).is(arr_type[v], arr_typeVariable[v])) {
                return false;
            }
        }
        return Modifier.isStatic(((Class)parameterizedType0.getRawType()).getModifiers()) || parameterizedType0.getOwnerType() == null || this.isOwnedBySubtypeOf(parameterizedType0.getOwnerType());
    }

    public final boolean isSupertypeOf(TypeToken typeToken0) {
        return typeToken0.isSubtypeOf(this.getType());
    }

    public final boolean isSupertypeOf(Type type0) {
        return TypeToken.of(type0).isSubtypeOf(this.getType());
    }

    private boolean isSupertypeOfArray(GenericArrayType genericArrayType0) {
        Type type0 = this.runtimeType;
        if(type0 instanceof Class) {
            return ((Class)type0).isArray() ? TypeToken.of(genericArrayType0.getGenericComponentType()).isSubtypeOf(((Class)type0).getComponentType()) : ((Class)type0).isAssignableFrom(Object[].class);
        }
        return type0 instanceof GenericArrayType ? TypeToken.of(genericArrayType0.getGenericComponentType()).isSubtypeOf(((GenericArrayType)this.runtimeType).getGenericComponentType()) : false;
    }

    private boolean isWrapper() {
        return com.google.common.primitives.p.allWrapperTypes().contains(this.runtimeType);
    }

    public final c method(Method method0) {
        j0.checkArgument(this.someRawTypeIsSubclassOf(method0.getDeclaringClass()), "%s not declared by %s", method0, this);
        return new p(this, method0);
    }

    private static Type newArrayClassOrGenericArrayType(Type type0) {
        return Types.JavaVersion.JAVA7.newArrayType(type0);
    }

    public static TypeToken of(Class class0) {
        return new SimpleTypeToken(class0);
    }

    public static TypeToken of(Type type0) {
        return new SimpleTypeToken(type0);
    }

    public final TypeToken rejectTypeVariables() {
        new i(this, 1).visit(new Type[]{this.runtimeType});
        return this;
    }

    private TypeToken resolveSupertype(Type type0) {
        TypeToken typeToken0 = TypeToken.of(this.getCovariantTypeResolver().resolveType(type0));
        typeToken0.covariantTypeResolver = this.covariantTypeResolver;
        typeToken0.invariantTypeResolver = this.invariantTypeResolver;
        return typeToken0;
    }

    public final TypeToken resolveType(Type type0) {
        j0.checkNotNull(type0);
        return TypeToken.of(this.getInvariantTypeResolver().resolveType(type0));
    }

    private Type resolveTypeArgsForSubclass(Class class0) {
        if(this.runtimeType instanceof Class && (class0.getTypeParameters().length == 0 || this.getRawType().getTypeParameters().length != 0)) {
            return class0;
        }
        TypeToken typeToken0 = TypeToken.toGenericType(class0);
        TypeToken typeToken1 = typeToken0.getSupertype(this.getRawType());
        return new o().where(typeToken1.runtimeType, this.runtimeType).resolveType(typeToken0.runtimeType);
    }

    private boolean someRawTypeIsSubclassOf(Class class0) {
        for(Object object0: this.getRawTypes()) {
            if(class0.isAssignableFrom(((Class)object0))) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public static TypeToken toGenericType(Class class0) {
        if(class0.isArray()) {
            return TypeToken.of(F.d(TypeToken.toGenericType(class0.getComponentType()).runtimeType));
        }
        TypeVariable[] arr_typeVariable = class0.getTypeParameters();
        Type type0 = !class0.isMemberClass() || Modifier.isStatic(class0.getModifiers()) ? null : TypeToken.toGenericType(class0.getEnclosingClass()).runtimeType;
        return arr_typeVariable.length > 0 || type0 != null && type0 != class0.getEnclosingClass() ? TypeToken.of(F.f(type0, class0, arr_typeVariable)) : TypeToken.of(class0);
    }

    // 去混淆评级： 低(20)
    @Override
    public String toString() {
        return this.runtimeType instanceof Class ? ((Class)this.runtimeType).getName() : this.runtimeType.toString();
    }

    // 去混淆评级： 低(20)
    public final TypeToken unwrap() {
        return this.isWrapper() ? TypeToken.of(com.google.common.primitives.p.unwrap(((Class)this.runtimeType))) : this;
    }

    public final TypeToken where(g g0, TypeToken typeToken0) {
        new o();
        throw null;
    }

    public final TypeToken where(g g0, Class class0) {
        return this.where(g0, TypeToken.of(class0));
    }

    // 去混淆评级： 低(20)
    public final TypeToken wrap() {
        return this.isPrimitive() ? TypeToken.of(com.google.common.primitives.p.wrap(((Class)this.runtimeType))) : this;
    }

    public Object writeReplace() {
        return TypeToken.of(new o().resolveType(this.runtimeType));
    }
}

