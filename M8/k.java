package m8;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Argument;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeAlias;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ValueParameter;

public abstract class k {
    public static final ProtoBuf.Type abbreviatedType(ProtoBuf.Type protoBuf$Type0, l l0) {
        A.checkNotNullParameter(protoBuf$Type0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        if(protoBuf$Type0.hasAbbreviatedType()) {
            return protoBuf$Type0.getAbbreviatedType();
        }
        return protoBuf$Type0.hasAbbreviatedTypeId() ? l0.get(protoBuf$Type0.getAbbreviatedTypeId()) : null;
    }

    public static final List contextReceiverTypes(ProtoBuf.Class protoBuf$Class0, l l0) {
        A.checkNotNullParameter(protoBuf$Class0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        List list0 = protoBuf$Class0.getContextReceiverTypeList();
        if(list0.isEmpty()) {
            list0 = null;
        }
        if(list0 == null) {
            List list1 = protoBuf$Class0.getContextReceiverTypeIdList();
            A.checkNotNullExpressionValue(list1, "contextReceiverTypeIdList");
            list0 = new ArrayList(i0.collectionSizeOrDefault(list1, 10));
            for(Object object0: list1) {
                A.checkNotNullExpressionValue(((Integer)object0), "it");
                list0.add(l0.get(((int)(((Integer)object0)))));
            }
        }
        return list0;
    }

    public static final List contextReceiverTypes(ProtoBuf.Function protoBuf$Function0, l l0) {
        A.checkNotNullParameter(protoBuf$Function0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        List list0 = protoBuf$Function0.getContextReceiverTypeList();
        if(list0.isEmpty()) {
            list0 = null;
        }
        if(list0 == null) {
            List list1 = protoBuf$Function0.getContextReceiverTypeIdList();
            A.checkNotNullExpressionValue(list1, "contextReceiverTypeIdList");
            list0 = new ArrayList(i0.collectionSizeOrDefault(list1, 10));
            for(Object object0: list1) {
                A.checkNotNullExpressionValue(((Integer)object0), "it");
                list0.add(l0.get(((int)(((Integer)object0)))));
            }
        }
        return list0;
    }

    public static final List contextReceiverTypes(ProtoBuf.Property protoBuf$Property0, l l0) {
        A.checkNotNullParameter(protoBuf$Property0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        List list0 = protoBuf$Property0.getContextReceiverTypeList();
        if(list0.isEmpty()) {
            list0 = null;
        }
        if(list0 == null) {
            List list1 = protoBuf$Property0.getContextReceiverTypeIdList();
            A.checkNotNullExpressionValue(list1, "contextReceiverTypeIdList");
            list0 = new ArrayList(i0.collectionSizeOrDefault(list1, 10));
            for(Object object0: list1) {
                A.checkNotNullExpressionValue(((Integer)object0), "it");
                list0.add(l0.get(((int)(((Integer)object0)))));
            }
        }
        return list0;
    }

    public static final ProtoBuf.Type expandedType(ProtoBuf.TypeAlias protoBuf$TypeAlias0, l l0) {
        A.checkNotNullParameter(protoBuf$TypeAlias0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        if(protoBuf$TypeAlias0.hasExpandedType()) {
            ProtoBuf.Type protoBuf$Type0 = protoBuf$TypeAlias0.getExpandedType();
            A.checkNotNullExpressionValue(protoBuf$Type0, "expandedType");
            return protoBuf$Type0;
        }
        if(!protoBuf$TypeAlias0.hasExpandedTypeId()) {
            throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
        }
        return l0.get(protoBuf$TypeAlias0.getExpandedTypeId());
    }

    public static final ProtoBuf.Type flexibleUpperBound(ProtoBuf.Type protoBuf$Type0, l l0) {
        A.checkNotNullParameter(protoBuf$Type0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        if(protoBuf$Type0.hasFlexibleUpperBound()) {
            return protoBuf$Type0.getFlexibleUpperBound();
        }
        return protoBuf$Type0.hasFlexibleUpperBoundId() ? l0.get(protoBuf$Type0.getFlexibleUpperBoundId()) : null;
    }

    public static final boolean hasReceiver(ProtoBuf.Function protoBuf$Function0) {
        A.checkNotNullParameter(protoBuf$Function0, "<this>");
        return protoBuf$Function0.hasReceiverType() || protoBuf$Function0.hasReceiverTypeId();
    }

    public static final boolean hasReceiver(ProtoBuf.Property protoBuf$Property0) {
        A.checkNotNullParameter(protoBuf$Property0, "<this>");
        return protoBuf$Property0.hasReceiverType() || protoBuf$Property0.hasReceiverTypeId();
    }

    public static final ProtoBuf.Type inlineClassUnderlyingType(ProtoBuf.Class protoBuf$Class0, l l0) {
        A.checkNotNullParameter(protoBuf$Class0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        if(protoBuf$Class0.hasInlineClassUnderlyingType()) {
            return protoBuf$Class0.getInlineClassUnderlyingType();
        }
        return protoBuf$Class0.hasInlineClassUnderlyingTypeId() ? l0.get(protoBuf$Class0.getInlineClassUnderlyingTypeId()) : null;
    }

    public static final ProtoBuf.Type outerType(ProtoBuf.Type protoBuf$Type0, l l0) {
        A.checkNotNullParameter(protoBuf$Type0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        if(protoBuf$Type0.hasOuterType()) {
            return protoBuf$Type0.getOuterType();
        }
        return protoBuf$Type0.hasOuterTypeId() ? l0.get(protoBuf$Type0.getOuterTypeId()) : null;
    }

    public static final ProtoBuf.Type receiverType(ProtoBuf.Function protoBuf$Function0, l l0) {
        A.checkNotNullParameter(protoBuf$Function0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        if(protoBuf$Function0.hasReceiverType()) {
            return protoBuf$Function0.getReceiverType();
        }
        return protoBuf$Function0.hasReceiverTypeId() ? l0.get(protoBuf$Function0.getReceiverTypeId()) : null;
    }

    public static final ProtoBuf.Type receiverType(ProtoBuf.Property protoBuf$Property0, l l0) {
        A.checkNotNullParameter(protoBuf$Property0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        if(protoBuf$Property0.hasReceiverType()) {
            return protoBuf$Property0.getReceiverType();
        }
        return protoBuf$Property0.hasReceiverTypeId() ? l0.get(protoBuf$Property0.getReceiverTypeId()) : null;
    }

    public static final ProtoBuf.Type returnType(ProtoBuf.Function protoBuf$Function0, l l0) {
        A.checkNotNullParameter(protoBuf$Function0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        if(protoBuf$Function0.hasReturnType()) {
            ProtoBuf.Type protoBuf$Type0 = protoBuf$Function0.getReturnType();
            A.checkNotNullExpressionValue(protoBuf$Type0, "returnType");
            return protoBuf$Type0;
        }
        if(!protoBuf$Function0.hasReturnTypeId()) {
            throw new IllegalStateException("No returnType in ProtoBuf.Function");
        }
        return l0.get(protoBuf$Function0.getReturnTypeId());
    }

    public static final ProtoBuf.Type returnType(ProtoBuf.Property protoBuf$Property0, l l0) {
        A.checkNotNullParameter(protoBuf$Property0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        if(protoBuf$Property0.hasReturnType()) {
            ProtoBuf.Type protoBuf$Type0 = protoBuf$Property0.getReturnType();
            A.checkNotNullExpressionValue(protoBuf$Type0, "returnType");
            return protoBuf$Type0;
        }
        if(!protoBuf$Property0.hasReturnTypeId()) {
            throw new IllegalStateException("No returnType in ProtoBuf.Property");
        }
        return l0.get(protoBuf$Property0.getReturnTypeId());
    }

    public static final List supertypes(ProtoBuf.Class protoBuf$Class0, l l0) {
        A.checkNotNullParameter(protoBuf$Class0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        List list0 = protoBuf$Class0.getSupertypeList();
        if(list0.isEmpty()) {
            list0 = null;
        }
        if(list0 == null) {
            List list1 = protoBuf$Class0.getSupertypeIdList();
            A.checkNotNullExpressionValue(list1, "supertypeIdList");
            list0 = new ArrayList(i0.collectionSizeOrDefault(list1, 10));
            for(Object object0: list1) {
                A.checkNotNullExpressionValue(((Integer)object0), "it");
                list0.add(l0.get(((int)(((Integer)object0)))));
            }
        }
        return list0;
    }

    public static final ProtoBuf.Type type(Argument protoBuf$Type$Argument0, l l0) {
        A.checkNotNullParameter(protoBuf$Type$Argument0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        if(protoBuf$Type$Argument0.hasType()) {
            return protoBuf$Type$Argument0.getType();
        }
        return protoBuf$Type$Argument0.hasTypeId() ? l0.get(protoBuf$Type$Argument0.getTypeId()) : null;
    }

    public static final ProtoBuf.Type type(ProtoBuf.ValueParameter protoBuf$ValueParameter0, l l0) {
        A.checkNotNullParameter(protoBuf$ValueParameter0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        if(protoBuf$ValueParameter0.hasType()) {
            ProtoBuf.Type protoBuf$Type0 = protoBuf$ValueParameter0.getType();
            A.checkNotNullExpressionValue(protoBuf$Type0, "type");
            return protoBuf$Type0;
        }
        if(!protoBuf$ValueParameter0.hasTypeId()) {
            throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
        }
        return l0.get(protoBuf$ValueParameter0.getTypeId());
    }

    public static final ProtoBuf.Type underlyingType(ProtoBuf.TypeAlias protoBuf$TypeAlias0, l l0) {
        A.checkNotNullParameter(protoBuf$TypeAlias0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        if(protoBuf$TypeAlias0.hasUnderlyingType()) {
            ProtoBuf.Type protoBuf$Type0 = protoBuf$TypeAlias0.getUnderlyingType();
            A.checkNotNullExpressionValue(protoBuf$Type0, "underlyingType");
            return protoBuf$Type0;
        }
        if(!protoBuf$TypeAlias0.hasUnderlyingTypeId()) {
            throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
        }
        return l0.get(protoBuf$TypeAlias0.getUnderlyingTypeId());
    }

    public static final List upperBounds(ProtoBuf.TypeParameter protoBuf$TypeParameter0, l l0) {
        A.checkNotNullParameter(protoBuf$TypeParameter0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        List list0 = protoBuf$TypeParameter0.getUpperBoundList();
        if(list0.isEmpty()) {
            list0 = null;
        }
        if(list0 == null) {
            List list1 = protoBuf$TypeParameter0.getUpperBoundIdList();
            A.checkNotNullExpressionValue(list1, "upperBoundIdList");
            list0 = new ArrayList(i0.collectionSizeOrDefault(list1, 10));
            for(Object object0: list1) {
                A.checkNotNullExpressionValue(((Integer)object0), "it");
                list0.add(l0.get(((int)(((Integer)object0)))));
            }
        }
        return list0;
    }

    public static final ProtoBuf.Type varargElementType(ProtoBuf.ValueParameter protoBuf$ValueParameter0, l l0) {
        A.checkNotNullParameter(protoBuf$ValueParameter0, "<this>");
        A.checkNotNullParameter(l0, "typeTable");
        if(protoBuf$ValueParameter0.hasVarargElementType()) {
            return protoBuf$ValueParameter0.getVarargElementType();
        }
        return protoBuf$ValueParameter0.hasVarargElementTypeId() ? l0.get(protoBuf$ValueParameter0.getVarargElementTypeId()) : null;
    }
}

