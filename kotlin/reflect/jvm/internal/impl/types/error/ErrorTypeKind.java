package kotlin.reflect.jvm.internal.impl.types.error;

import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ErrorTypeKind extends Enum {
    private static final ErrorTypeKind[] $VALUES;
    public static final enum ErrorTypeKind AD_HOC_ERROR_TYPE_FOR_LIGHTER_CLASSES_RESOLVE;
    public static final enum ErrorTypeKind CANNOT_COMPUTE_ERASED_BOUND;
    public static final enum ErrorTypeKind CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER;
    public static final enum ErrorTypeKind CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME;
    public static final enum ErrorTypeKind CYCLIC_SUPERTYPES;
    public static final enum ErrorTypeKind CYCLIC_UPPER_BOUNDS;
    public static final enum ErrorTypeKind DONT_CARE;
    public static final enum ErrorTypeKind EMPTY_CALLABLE_REFERENCE;
    public static final enum ErrorTypeKind ERROR_CLASS;
    public static final enum ErrorTypeKind ERROR_CONSTANT_VALUE;
    public static final enum ErrorTypeKind ERROR_DATA_FLOW_TYPE;
    public static final enum ErrorTypeKind ERROR_ENUM_TYPE;
    public static final enum ErrorTypeKind ERROR_EXPECTED_TYPE;
    public static final enum ErrorTypeKind ERROR_EXPRESSION_TYPE;
    public static final enum ErrorTypeKind ERROR_FLEXIBLE_TYPE;
    public static final enum ErrorTypeKind ERROR_PROPERTY_TYPE;
    public static final enum ErrorTypeKind ERROR_RAW_TYPE;
    public static final enum ErrorTypeKind ERROR_RECEIVER_TYPE;
    public static final enum ErrorTypeKind ERROR_SUPER_TYPE;
    public static final enum ErrorTypeKind ERROR_TYPE_FOR_DESTRUCTURING_COMPONENT;
    public static final enum ErrorTypeKind ERROR_TYPE_PARAMETER;
    public static final enum ErrorTypeKind ERROR_TYPE_PROJECTION;
    public static final enum ErrorTypeKind ERROR_WHILE_RECONSTRUCTING_BARE_TYPE;
    public static final enum ErrorTypeKind FUNCTION_PLACEHOLDER_TYPE;
    public static final enum ErrorTypeKind ILLEGAL_TYPE_RANGE_FOR_DYNAMIC;
    public static final enum ErrorTypeKind IMPLICIT_RETURN_TYPE_FOR_FUNCTION;
    public static final enum ErrorTypeKind IMPLICIT_RETURN_TYPE_FOR_PROPERTY;
    public static final enum ErrorTypeKind IMPLICIT_RETURN_TYPE_FOR_PROPERTY_ACCESSOR;
    public static final enum ErrorTypeKind INCONSISTENT_SUSPEND_FUNCTION;
    public static final enum ErrorTypeKind INTERSECTION_OF_ERROR_TYPES;
    public static final enum ErrorTypeKind KAPT_ERROR_TYPE;
    public static final enum ErrorTypeKind MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER;
    public static final enum ErrorTypeKind MISSED_TYPE_FOR_PARAMETER;
    public static final enum ErrorTypeKind NOT_ANNOTATION_TYPE_IN_ANNOTATION_CONTEXT;
    public static final enum ErrorTypeKind NOT_FOUND_DESCRIPTOR_FOR_CLASS;
    public static final enum ErrorTypeKind NOT_FOUND_DESCRIPTOR_FOR_FUNCTION;
    public static final enum ErrorTypeKind NOT_FOUND_DESCRIPTOR_FOR_TYPE_PARAMETER;
    public static final enum ErrorTypeKind NOT_FOUND_FQNAME;
    public static final enum ErrorTypeKind NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION;
    public static final enum ErrorTypeKind NOT_FOUND_UNSIGNED_TYPE;
    public static final enum ErrorTypeKind NO_RECORDED_TYPE;
    public static final enum ErrorTypeKind NO_TYPE_FOR_LOOP_PARAMETER;
    public static final enum ErrorTypeKind NO_TYPE_FOR_LOOP_RANGE;
    public static final enum ErrorTypeKind NO_TYPE_SPECIFIED;
    public static final enum ErrorTypeKind PARSE_ERROR_ARGUMENT;
    public static final enum ErrorTypeKind PROHIBITED_DYNAMIC_TYPE;
    public static final enum ErrorTypeKind RECURSIVE_ANNOTATION_TYPE;
    public static final enum ErrorTypeKind RECURSIVE_TYPE;
    public static final enum ErrorTypeKind RECURSIVE_TYPE_ALIAS;
    public static final enum ErrorTypeKind RESOLUTION_ERROR_TYPE;
    public static final enum ErrorTypeKind RETURN_NOT_ALLOWED;
    public static final enum ErrorTypeKind RETURN_TYPE;
    public static final enum ErrorTypeKind RETURN_TYPE_FOR_CONSTRUCTOR;
    public static final enum ErrorTypeKind RETURN_TYPE_FOR_FUNCTION;
    public static final enum ErrorTypeKind RETURN_TYPE_FOR_PROPERTY;
    public static final enum ErrorTypeKind STAR_PROJECTION_IN_CALL;
    public static final enum ErrorTypeKind STUB_TYPE;
    public static final enum ErrorTypeKind SUPER_TYPE_FOR_ERROR_TYPE;
    public static final enum ErrorTypeKind SYNTHETIC_ELEMENT_ERROR_TYPE;
    public static final enum ErrorTypeKind TYPE_FOR_COMPILER_EXCEPTION;
    public static final enum ErrorTypeKind TYPE_FOR_DELEGATION;
    public static final enum ErrorTypeKind TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
    public static final enum ErrorTypeKind TYPE_FOR_GENERATED_ERROR_EXPRESSION;
    public static final enum ErrorTypeKind TYPE_FOR_RESULT;
    public static final enum ErrorTypeKind TYPE_WITH_MISMATCHED_TYPE_ARGUMENTS_AND_PARAMETERS;
    public static final enum ErrorTypeKind UNABLE_TO_SUBSTITUTE_TYPE;
    public static final enum ErrorTypeKind UNAVAILABLE_TYPE_FOR_DECLARATION;
    public static final enum ErrorTypeKind UNEXPECTED_FLEXIBLE_TYPE_ID;
    public static final enum ErrorTypeKind UNINFERRED_LAMBDA_CONTEXT_RECEIVER_TYPE;
    public static final enum ErrorTypeKind UNINFERRED_LAMBDA_PARAMETER_TYPE;
    public static final enum ErrorTypeKind UNINFERRED_TYPE_VARIABLE;
    public static final enum ErrorTypeKind UNIT_RETURN_TYPE_FOR_INC_DEC;
    public static final enum ErrorTypeKind UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT;
    public static final enum ErrorTypeKind UNKNOWN_TYPE;
    public static final enum ErrorTypeKind UNMAPPED_ANNOTATION_TARGET_TYPE;
    public static final enum ErrorTypeKind UNRESOLVED_CLASS_TYPE;
    public static final enum ErrorTypeKind UNRESOLVED_DECLARATION;
    public static final enum ErrorTypeKind UNRESOLVED_JAVA_CLASS;
    public static final enum ErrorTypeKind UNRESOLVED_KCLASS_CONSTANT_VALUE;
    public static final enum ErrorTypeKind UNRESOLVED_PARCEL_TYPE;
    public static final enum ErrorTypeKind UNRESOLVED_TYPE;
    public static final enum ErrorTypeKind UNRESOLVED_TYPE_ALIAS;
    public static final enum ErrorTypeKind UNRESOLVED_TYPE_PARAMETER_TYPE;
    public static final enum ErrorTypeKind UNSUPPORTED_CALLABLE_REFERENCE_TYPE;
    private final String debugMessage;
    private final boolean isUnresolved;

    private static final ErrorTypeKind[] $values() [...] // Inlined contents

    static {
        ErrorTypeKind.UNRESOLVED_TYPE = new ErrorTypeKind("UNRESOLVED_TYPE", 0, "Unresolved type for %s", true);
        ErrorTypeKind.UNRESOLVED_TYPE_PARAMETER_TYPE = new ErrorTypeKind("UNRESOLVED_TYPE_PARAMETER_TYPE", 1, "Unresolved type parameter type", true);
        ErrorTypeKind.UNRESOLVED_CLASS_TYPE = new ErrorTypeKind("UNRESOLVED_CLASS_TYPE", 2, "Unresolved class %s", true);
        ErrorTypeKind.UNRESOLVED_JAVA_CLASS = new ErrorTypeKind("UNRESOLVED_JAVA_CLASS", 3, "Unresolved java class %s", true);
        ErrorTypeKind.UNRESOLVED_DECLARATION = new ErrorTypeKind("UNRESOLVED_DECLARATION", 4, "Unresolved declaration %s", true);
        ErrorTypeKind.UNRESOLVED_KCLASS_CONSTANT_VALUE = new ErrorTypeKind("UNRESOLVED_KCLASS_CONSTANT_VALUE", 5, "Unresolved type for %s (arrayDimensions=%s)", true);
        ErrorTypeKind.UNRESOLVED_TYPE_ALIAS = new ErrorTypeKind("UNRESOLVED_TYPE_ALIAS", 6, "Unresolved type alias %s", false, 2, null);
        ErrorTypeKind.RETURN_TYPE = new ErrorTypeKind("RETURN_TYPE", 7, "Return type for %s cannot be resolved", false, 2, null);
        ErrorTypeKind.RETURN_TYPE_FOR_FUNCTION = new ErrorTypeKind("RETURN_TYPE_FOR_FUNCTION", 8, "Return type for function cannot be resolved", false, 2, null);
        ErrorTypeKind.RETURN_TYPE_FOR_PROPERTY = new ErrorTypeKind("RETURN_TYPE_FOR_PROPERTY", 9, "Return type for property %s cannot be resolved", false, 2, null);
        ErrorTypeKind.RETURN_TYPE_FOR_CONSTRUCTOR = new ErrorTypeKind("RETURN_TYPE_FOR_CONSTRUCTOR", 10, "Return type for constructor %s cannot be resolved", false, 2, null);
        ErrorTypeKind.IMPLICIT_RETURN_TYPE_FOR_FUNCTION = new ErrorTypeKind("IMPLICIT_RETURN_TYPE_FOR_FUNCTION", 11, "Implicit return type for function %s cannot be resolved", false, 2, null);
        ErrorTypeKind.IMPLICIT_RETURN_TYPE_FOR_PROPERTY = new ErrorTypeKind("IMPLICIT_RETURN_TYPE_FOR_PROPERTY", 12, "Implicit return type for property %s cannot be resolved", false, 2, null);
        ErrorTypeKind.IMPLICIT_RETURN_TYPE_FOR_PROPERTY_ACCESSOR = new ErrorTypeKind("IMPLICIT_RETURN_TYPE_FOR_PROPERTY_ACCESSOR", 13, "Implicit return type for property accessor %s cannot be resolved", false, 2, null);
        ErrorTypeKind.ERROR_TYPE_FOR_DESTRUCTURING_COMPONENT = new ErrorTypeKind("ERROR_TYPE_FOR_DESTRUCTURING_COMPONENT", 14, "%s() return type", false, 2, null);
        ErrorTypeKind.RECURSIVE_TYPE = new ErrorTypeKind("RECURSIVE_TYPE", 15, "Recursive type", false, 2, null);
        ErrorTypeKind.RECURSIVE_TYPE_ALIAS = new ErrorTypeKind("RECURSIVE_TYPE_ALIAS", 16, "Recursive type alias %s", false, 2, null);
        ErrorTypeKind.RECURSIVE_ANNOTATION_TYPE = new ErrorTypeKind("RECURSIVE_ANNOTATION_TYPE", 17, "Recursive annotation\'s type", false, 2, null);
        ErrorTypeKind.CYCLIC_UPPER_BOUNDS = new ErrorTypeKind("CYCLIC_UPPER_BOUNDS", 18, "Cyclic upper bounds", false, 2, null);
        ErrorTypeKind.CYCLIC_SUPERTYPES = new ErrorTypeKind("CYCLIC_SUPERTYPES", 19, "Cyclic supertypes", false, 2, null);
        ErrorTypeKind.UNINFERRED_LAMBDA_CONTEXT_RECEIVER_TYPE = new ErrorTypeKind("UNINFERRED_LAMBDA_CONTEXT_RECEIVER_TYPE", 20, "Cannot infer a lambda context receiver type", false, 2, null);
        ErrorTypeKind.UNINFERRED_LAMBDA_PARAMETER_TYPE = new ErrorTypeKind("UNINFERRED_LAMBDA_PARAMETER_TYPE", 21, "Cannot infer a lambda parameter type", false, 2, null);
        ErrorTypeKind.UNINFERRED_TYPE_VARIABLE = new ErrorTypeKind("UNINFERRED_TYPE_VARIABLE", 22, "Cannot infer a type variable %s", false, 2, null);
        ErrorTypeKind.RESOLUTION_ERROR_TYPE = new ErrorTypeKind("RESOLUTION_ERROR_TYPE", 23, "Resolution error type (%s)", false, 2, null);
        ErrorTypeKind.ERROR_EXPECTED_TYPE = new ErrorTypeKind("ERROR_EXPECTED_TYPE", 24, "Error expected type", false, 2, null);
        ErrorTypeKind.ERROR_DATA_FLOW_TYPE = new ErrorTypeKind("ERROR_DATA_FLOW_TYPE", 25, "Error type for data flow", false, 2, null);
        ErrorTypeKind.ERROR_WHILE_RECONSTRUCTING_BARE_TYPE = new ErrorTypeKind("ERROR_WHILE_RECONSTRUCTING_BARE_TYPE", 26, "Failed to reconstruct type %s", false, 2, null);
        ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE = new ErrorTypeKind("UNABLE_TO_SUBSTITUTE_TYPE", 27, "Unable to substitute type (%s)", false, 2, null);
        ErrorTypeKind.DONT_CARE = new ErrorTypeKind("DONT_CARE", 28, "Special DONT_CARE type", false, 2, null);
        ErrorTypeKind.STUB_TYPE = new ErrorTypeKind("STUB_TYPE", 29, "Stub type %s", false, 2, null);
        ErrorTypeKind.FUNCTION_PLACEHOLDER_TYPE = new ErrorTypeKind("FUNCTION_PLACEHOLDER_TYPE", 30, "Function placeholder type (arguments: %s)", false, 2, null);
        ErrorTypeKind.TYPE_FOR_RESULT = new ErrorTypeKind("TYPE_FOR_RESULT", 0x1F, "Stubbed \'Result\' type", false, 2, null);
        ErrorTypeKind.TYPE_FOR_COMPILER_EXCEPTION = new ErrorTypeKind("TYPE_FOR_COMPILER_EXCEPTION", 0x20, "Error type for a compiler exception while analyzing %s", false, 2, null);
        ErrorTypeKind.ERROR_FLEXIBLE_TYPE = new ErrorTypeKind("ERROR_FLEXIBLE_TYPE", 33, "Error java flexible type with id %s. (%s..%s)", false, 2, null);
        ErrorTypeKind.ERROR_RAW_TYPE = new ErrorTypeKind("ERROR_RAW_TYPE", 34, "Error raw type %s", false, 2, null);
        ErrorTypeKind.TYPE_WITH_MISMATCHED_TYPE_ARGUMENTS_AND_PARAMETERS = new ErrorTypeKind("TYPE_WITH_MISMATCHED_TYPE_ARGUMENTS_AND_PARAMETERS", 35, "Inconsistent type %s (parameters.size = %s, arguments.size = %s)", false, 2, null);
        ErrorTypeKind.ILLEGAL_TYPE_RANGE_FOR_DYNAMIC = new ErrorTypeKind("ILLEGAL_TYPE_RANGE_FOR_DYNAMIC", 36, "Illegal type range for dynamic type %s..%s", false, 2, null);
        ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER = new ErrorTypeKind("CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER", 37, "Unknown type parameter %s. Please try recompiling module containing \"%s\"", false, 2, null);
        ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME = new ErrorTypeKind("CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME", 38, "Couldn\'t deserialize type parameter %s in %s", false, 2, null);
        ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION = new ErrorTypeKind("INCONSISTENT_SUSPEND_FUNCTION", 39, "Inconsistent suspend function type in metadata with constructor %s", false, 2, null);
        ErrorTypeKind.UNEXPECTED_FLEXIBLE_TYPE_ID = new ErrorTypeKind("UNEXPECTED_FLEXIBLE_TYPE_ID", 40, "Unexpected id of a flexible type %s. (%s..%s)", false, 2, null);
        ErrorTypeKind.UNKNOWN_TYPE = new ErrorTypeKind("UNKNOWN_TYPE", 41, "Unknown type", false, 2, null);
        ErrorTypeKind.NO_TYPE_SPECIFIED = new ErrorTypeKind("NO_TYPE_SPECIFIED", 42, "No type specified for %s", false, 2, null);
        ErrorTypeKind.NO_TYPE_FOR_LOOP_RANGE = new ErrorTypeKind("NO_TYPE_FOR_LOOP_RANGE", 43, "Loop range has no type", false, 2, null);
        ErrorTypeKind.NO_TYPE_FOR_LOOP_PARAMETER = new ErrorTypeKind("NO_TYPE_FOR_LOOP_PARAMETER", 44, "Loop parameter has no type", false, 2, null);
        ErrorTypeKind.MISSED_TYPE_FOR_PARAMETER = new ErrorTypeKind("MISSED_TYPE_FOR_PARAMETER", 45, "Missed a type for a value parameter %s", false, 2, null);
        ErrorTypeKind.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER = new ErrorTypeKind("MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER", 46, "Missed a type argument for a type parameter %s", false, 2, null);
        ErrorTypeKind.PARSE_ERROR_ARGUMENT = new ErrorTypeKind("PARSE_ERROR_ARGUMENT", 0x2F, "Error type for parse error argument %s", false, 2, null);
        ErrorTypeKind.STAR_PROJECTION_IN_CALL = new ErrorTypeKind("STAR_PROJECTION_IN_CALL", 0x30, "Error type for star projection directly passing as a call type argument", false, 2, null);
        ErrorTypeKind.PROHIBITED_DYNAMIC_TYPE = new ErrorTypeKind("PROHIBITED_DYNAMIC_TYPE", 49, "Dynamic type in a not allowed context", false, 2, null);
        ErrorTypeKind.NOT_ANNOTATION_TYPE_IN_ANNOTATION_CONTEXT = new ErrorTypeKind("NOT_ANNOTATION_TYPE_IN_ANNOTATION_CONTEXT", 50, "Not an annotation type %s in the annotation context", false, 2, null);
        ErrorTypeKind.UNIT_RETURN_TYPE_FOR_INC_DEC = new ErrorTypeKind("UNIT_RETURN_TYPE_FOR_INC_DEC", 51, "Unit type returned by inc or dec", false, 2, null);
        ErrorTypeKind.RETURN_NOT_ALLOWED = new ErrorTypeKind("RETURN_NOT_ALLOWED", 52, "Return not allowed", false, 2, null);
        ErrorTypeKind.UNRESOLVED_PARCEL_TYPE = new ErrorTypeKind("UNRESOLVED_PARCEL_TYPE", 53, "Unresolved \'Parcel\' type", true);
        ErrorTypeKind.KAPT_ERROR_TYPE = new ErrorTypeKind("KAPT_ERROR_TYPE", 54, "Kapt error type", false, 2, null);
        ErrorTypeKind.SYNTHETIC_ELEMENT_ERROR_TYPE = new ErrorTypeKind("SYNTHETIC_ELEMENT_ERROR_TYPE", 55, "Error type for synthetic element", false, 2, null);
        ErrorTypeKind.AD_HOC_ERROR_TYPE_FOR_LIGHTER_CLASSES_RESOLVE = new ErrorTypeKind("AD_HOC_ERROR_TYPE_FOR_LIGHTER_CLASSES_RESOLVE", 56, "Error type in ad hoc resolve for lighter classes", false, 2, null);
        ErrorTypeKind.ERROR_EXPRESSION_TYPE = new ErrorTypeKind("ERROR_EXPRESSION_TYPE", 57, "Error expression type", false, 2, null);
        ErrorTypeKind.ERROR_RECEIVER_TYPE = new ErrorTypeKind("ERROR_RECEIVER_TYPE", 58, "Error receiver type for %s", false, 2, null);
        ErrorTypeKind.ERROR_CONSTANT_VALUE = new ErrorTypeKind("ERROR_CONSTANT_VALUE", 59, "Error constant value %s", false, 2, null);
        ErrorTypeKind.EMPTY_CALLABLE_REFERENCE = new ErrorTypeKind("EMPTY_CALLABLE_REFERENCE", 60, "Empty callable reference", false, 2, null);
        ErrorTypeKind.UNSUPPORTED_CALLABLE_REFERENCE_TYPE = new ErrorTypeKind("UNSUPPORTED_CALLABLE_REFERENCE_TYPE", 61, "Unsupported callable reference type %s", false, 2, null);
        ErrorTypeKind.TYPE_FOR_DELEGATION = new ErrorTypeKind("TYPE_FOR_DELEGATION", 62, "Error delegation type for %s", false, 2, null);
        ErrorTypeKind.UNAVAILABLE_TYPE_FOR_DECLARATION = new ErrorTypeKind("UNAVAILABLE_TYPE_FOR_DECLARATION", 0x3F, "Type is unavailable for declaration %s", false, 2, null);
        ErrorTypeKind.ERROR_TYPE_PARAMETER = new ErrorTypeKind("ERROR_TYPE_PARAMETER", 0x40, "Error type parameter", false, 2, null);
        ErrorTypeKind.ERROR_TYPE_PROJECTION = new ErrorTypeKind("ERROR_TYPE_PROJECTION", 65, "Error type projection", false, 2, null);
        ErrorTypeKind.ERROR_SUPER_TYPE = new ErrorTypeKind("ERROR_SUPER_TYPE", 66, "Error super type", false, 2, null);
        ErrorTypeKind.SUPER_TYPE_FOR_ERROR_TYPE = new ErrorTypeKind("SUPER_TYPE_FOR_ERROR_TYPE", 67, "Supertype of error type %s", false, 2, null);
        ErrorTypeKind.ERROR_PROPERTY_TYPE = new ErrorTypeKind("ERROR_PROPERTY_TYPE", 68, "Error property type", false, 2, null);
        ErrorTypeKind.ERROR_CLASS = new ErrorTypeKind("ERROR_CLASS", 69, "Error class", false, 2, null);
        ErrorTypeKind.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR = new ErrorTypeKind("TYPE_FOR_ERROR_TYPE_CONSTRUCTOR", 70, "Type for error type constructor (%s)", false, 2, null);
        ErrorTypeKind.INTERSECTION_OF_ERROR_TYPES = new ErrorTypeKind("INTERSECTION_OF_ERROR_TYPES", 71, "Intersection of error types %s", false, 2, null);
        ErrorTypeKind.CANNOT_COMPUTE_ERASED_BOUND = new ErrorTypeKind("CANNOT_COMPUTE_ERASED_BOUND", 72, "Cannot compute erased upper bound of a type parameter %s", false, 2, null);
        ErrorTypeKind.NOT_FOUND_UNSIGNED_TYPE = new ErrorTypeKind("NOT_FOUND_UNSIGNED_TYPE", 73, "Unsigned type %s not found", false, 2, null);
        ErrorTypeKind.ERROR_ENUM_TYPE = new ErrorTypeKind("ERROR_ENUM_TYPE", 74, "Not found the corresponding enum class for given enum entry %s.%s", false, 2, null);
        ErrorTypeKind.NO_RECORDED_TYPE = new ErrorTypeKind("NO_RECORDED_TYPE", 75, "Not found recorded type for %s", false, 2, null);
        ErrorTypeKind.NOT_FOUND_DESCRIPTOR_FOR_FUNCTION = new ErrorTypeKind("NOT_FOUND_DESCRIPTOR_FOR_FUNCTION", 76, "Descriptor not found for function %s", false, 2, null);
        ErrorTypeKind.NOT_FOUND_DESCRIPTOR_FOR_CLASS = new ErrorTypeKind("NOT_FOUND_DESCRIPTOR_FOR_CLASS", 77, "Cannot build class type, descriptor not found for builder %s", false, 2, null);
        ErrorTypeKind.NOT_FOUND_DESCRIPTOR_FOR_TYPE_PARAMETER = new ErrorTypeKind("NOT_FOUND_DESCRIPTOR_FOR_TYPE_PARAMETER", 78, "Cannot build type parameter type, descriptor not found for builder %s", false, 2, null);
        ErrorTypeKind.UNMAPPED_ANNOTATION_TARGET_TYPE = new ErrorTypeKind("UNMAPPED_ANNOTATION_TARGET_TYPE", 0x4F, "Type for unmapped Java annotation target to Kotlin one", false, 2, null);
        ErrorTypeKind.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT = new ErrorTypeKind("UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT", 80, "Unknown type for an array element of a java annotation argument", false, 2, null);
        ErrorTypeKind.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION = new ErrorTypeKind("NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION", 81, "No fqName for annotation %s", false, 2, null);
        ErrorTypeKind.NOT_FOUND_FQNAME = new ErrorTypeKind("NOT_FOUND_FQNAME", 82, "No fqName for %s", false, 2, null);
        ErrorTypeKind.TYPE_FOR_GENERATED_ERROR_EXPRESSION = new ErrorTypeKind("TYPE_FOR_GENERATED_ERROR_EXPRESSION", 83, "Type for generated error expression", false, 2, null);
        ErrorTypeKind.$VALUES = new ErrorTypeKind[]{ErrorTypeKind.UNRESOLVED_TYPE, ErrorTypeKind.UNRESOLVED_TYPE_PARAMETER_TYPE, ErrorTypeKind.UNRESOLVED_CLASS_TYPE, ErrorTypeKind.UNRESOLVED_JAVA_CLASS, ErrorTypeKind.UNRESOLVED_DECLARATION, ErrorTypeKind.UNRESOLVED_KCLASS_CONSTANT_VALUE, ErrorTypeKind.UNRESOLVED_TYPE_ALIAS, ErrorTypeKind.RETURN_TYPE, ErrorTypeKind.RETURN_TYPE_FOR_FUNCTION, ErrorTypeKind.RETURN_TYPE_FOR_PROPERTY, ErrorTypeKind.RETURN_TYPE_FOR_CONSTRUCTOR, ErrorTypeKind.IMPLICIT_RETURN_TYPE_FOR_FUNCTION, ErrorTypeKind.IMPLICIT_RETURN_TYPE_FOR_PROPERTY, ErrorTypeKind.IMPLICIT_RETURN_TYPE_FOR_PROPERTY_ACCESSOR, ErrorTypeKind.ERROR_TYPE_FOR_DESTRUCTURING_COMPONENT, ErrorTypeKind.RECURSIVE_TYPE, ErrorTypeKind.RECURSIVE_TYPE_ALIAS, ErrorTypeKind.RECURSIVE_ANNOTATION_TYPE, ErrorTypeKind.CYCLIC_UPPER_BOUNDS, ErrorTypeKind.CYCLIC_SUPERTYPES, ErrorTypeKind.UNINFERRED_LAMBDA_CONTEXT_RECEIVER_TYPE, ErrorTypeKind.UNINFERRED_LAMBDA_PARAMETER_TYPE, ErrorTypeKind.UNINFERRED_TYPE_VARIABLE, ErrorTypeKind.RESOLUTION_ERROR_TYPE, ErrorTypeKind.ERROR_EXPECTED_TYPE, ErrorTypeKind.ERROR_DATA_FLOW_TYPE, ErrorTypeKind.ERROR_WHILE_RECONSTRUCTING_BARE_TYPE, ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, ErrorTypeKind.DONT_CARE, ErrorTypeKind.STUB_TYPE, ErrorTypeKind.FUNCTION_PLACEHOLDER_TYPE, ErrorTypeKind.TYPE_FOR_RESULT, ErrorTypeKind.TYPE_FOR_COMPILER_EXCEPTION, ErrorTypeKind.ERROR_FLEXIBLE_TYPE, ErrorTypeKind.ERROR_RAW_TYPE, ErrorTypeKind.TYPE_WITH_MISMATCHED_TYPE_ARGUMENTS_AND_PARAMETERS, ErrorTypeKind.ILLEGAL_TYPE_RANGE_FOR_DYNAMIC, ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION, ErrorTypeKind.UNEXPECTED_FLEXIBLE_TYPE_ID, ErrorTypeKind.UNKNOWN_TYPE, ErrorTypeKind.NO_TYPE_SPECIFIED, ErrorTypeKind.NO_TYPE_FOR_LOOP_RANGE, ErrorTypeKind.NO_TYPE_FOR_LOOP_PARAMETER, ErrorTypeKind.MISSED_TYPE_FOR_PARAMETER, ErrorTypeKind.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER, ErrorTypeKind.PARSE_ERROR_ARGUMENT, ErrorTypeKind.STAR_PROJECTION_IN_CALL, ErrorTypeKind.PROHIBITED_DYNAMIC_TYPE, ErrorTypeKind.NOT_ANNOTATION_TYPE_IN_ANNOTATION_CONTEXT, ErrorTypeKind.UNIT_RETURN_TYPE_FOR_INC_DEC, ErrorTypeKind.RETURN_NOT_ALLOWED, ErrorTypeKind.UNRESOLVED_PARCEL_TYPE, ErrorTypeKind.KAPT_ERROR_TYPE, ErrorTypeKind.SYNTHETIC_ELEMENT_ERROR_TYPE, ErrorTypeKind.AD_HOC_ERROR_TYPE_FOR_LIGHTER_CLASSES_RESOLVE, ErrorTypeKind.ERROR_EXPRESSION_TYPE, ErrorTypeKind.ERROR_RECEIVER_TYPE, ErrorTypeKind.ERROR_CONSTANT_VALUE, ErrorTypeKind.EMPTY_CALLABLE_REFERENCE, ErrorTypeKind.UNSUPPORTED_CALLABLE_REFERENCE_TYPE, ErrorTypeKind.TYPE_FOR_DELEGATION, ErrorTypeKind.UNAVAILABLE_TYPE_FOR_DECLARATION, ErrorTypeKind.ERROR_TYPE_PARAMETER, ErrorTypeKind.ERROR_TYPE_PROJECTION, ErrorTypeKind.ERROR_SUPER_TYPE, ErrorTypeKind.SUPER_TYPE_FOR_ERROR_TYPE, ErrorTypeKind.ERROR_PROPERTY_TYPE, ErrorTypeKind.ERROR_CLASS, ErrorTypeKind.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR, ErrorTypeKind.INTERSECTION_OF_ERROR_TYPES, ErrorTypeKind.CANNOT_COMPUTE_ERASED_BOUND, ErrorTypeKind.NOT_FOUND_UNSIGNED_TYPE, ErrorTypeKind.ERROR_ENUM_TYPE, ErrorTypeKind.NO_RECORDED_TYPE, ErrorTypeKind.NOT_FOUND_DESCRIPTOR_FOR_FUNCTION, ErrorTypeKind.NOT_FOUND_DESCRIPTOR_FOR_CLASS, ErrorTypeKind.NOT_FOUND_DESCRIPTOR_FOR_TYPE_PARAMETER, ErrorTypeKind.UNMAPPED_ANNOTATION_TARGET_TYPE, ErrorTypeKind.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, ErrorTypeKind.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, ErrorTypeKind.NOT_FOUND_FQNAME, ErrorTypeKind.TYPE_FOR_GENERATED_ERROR_EXPRESSION};
    }

    private ErrorTypeKind(String s, int v, String s1, boolean z) {
        super(s, v);
        this.debugMessage = s1;
        this.isUnresolved = z;
    }

    public ErrorTypeKind(String s, int v, String s1, boolean z, int v1, s s2) {
        if((v1 & 2) != 0) {
            z = false;
        }
        this(s, v, s1, z);
    }

    public final String getDebugMessage() {
        return this.debugMessage;
    }

    public final boolean isUnresolved() {
        return this.isUnresolved;
    }

    public static ErrorTypeKind valueOf(String s) {
        return (ErrorTypeKind)Enum.valueOf(ErrorTypeKind.class, s);
    }

    public static ErrorTypeKind[] values() {
        return (ErrorTypeKind[])ErrorTypeKind.$VALUES.clone();
    }
}

