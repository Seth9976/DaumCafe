package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.x0;

public final class w implements y {
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        switch(v) {
            case 1: 
            case 4: {
                arr_object[0] = "b";
                break;
            }
            case 2: 
            case 7: {
                arr_object[0] = "typeCheckingProcedure";
                break;
            }
            case 8: {
                arr_object[0] = "type";
                break;
            }
            case 9: {
                arr_object[0] = "typeProjection";
                break;
            }
            case 5: 
            case 10: {
                arr_object[0] = "subtype";
                break;
            }
            case 6: 
            case 11: {
                arr_object[0] = "supertype";
                break;
            }
            default: {
                arr_object[0] = "a";
            }
        }
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch(v) {
            case 3: 
            case 4: {
                arr_object[2] = "assertEqualTypeConstructors";
                break;
            }
            case 5: 
            case 6: 
            case 7: {
                arr_object[2] = "assertSubtype";
                break;
            }
            case 8: 
            case 9: {
                arr_object[2] = "capture";
                break;
            }
            case 10: 
            case 11: {
                arr_object[2] = "noCorrespondingSupertype";
                break;
            }
            default: {
                arr_object[2] = "assertEqualTypes";
            }
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.y
    public boolean assertEqualTypeConstructors(x0 x00, x0 x01) {
        if(x00 != null) {
            if(x01 != null) {
                return x00.equals(x01);
            }
            w.a(4);
            throw null;
        }
        w.a(3);
        throw null;
    }
}

