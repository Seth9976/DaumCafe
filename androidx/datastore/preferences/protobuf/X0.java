package androidx.datastore.preferences.protobuf;

public abstract class x0 {
    public static final Class a;

    static {
        Class class0 = null;
        try {
            class0 = Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        }
        catch(ClassNotFoundException unused_ex) {
        }
        x0.a = class0;
    }

    public static A0 create() {
        A0 a00 = null;
        Class class0 = x0.a;
        if(class0 != null) {
            try {
                a00 = (A0)class0.getDeclaredMethod("newInstance", null).invoke(null, null);
            }
            catch(Exception unused_ex) {
            }
        }
        return a00 == null ? new A0() : a00;
    }

    public static A0 createEmpty() {
        A0 a00 = null;
        Class class0 = x0.a;
        if(class0 != null) {
            try {
                a00 = (A0)class0.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
            }
            catch(Exception unused_ex) {
            }
        }
        return a00 == null ? A0.d : a00;
    }
}

