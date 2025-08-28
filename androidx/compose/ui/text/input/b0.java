package androidx.compose.ui.text.input;

import androidx.compose.runtime.collection.e;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;

public final class b0 implements Runnable {
    public final TextInputServiceAndroid b;

    public b0(TextInputServiceAndroid textInputServiceAndroid0) {
        super();
        this.b = textInputServiceAndroid0;
    }

    @Override
    public final void run() {
        TextInputServiceAndroid textInputServiceAndroid0 = this.b;
        textInputServiceAndroid0.n = null;
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        Ref.ObjectRef ref$ObjectRef1 = new Ref.ObjectRef();
        e e0 = textInputServiceAndroid0.m;
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                TextInputServiceAndroid.TextInputCommand textInputServiceAndroid$TextInputCommand0 = (TextInputServiceAndroid.TextInputCommand)arr_object[v1];
                boolean z = true;
                switch(c0.$EnumSwitchMapping$0[textInputServiceAndroid$TextInputCommand0.ordinal()]) {
                    case 1: {
                        ref$ObjectRef0.element = Boolean.TRUE;
                        ref$ObjectRef1.element = Boolean.TRUE;
                        break;
                    }
                    case 2: {
                        ref$ObjectRef0.element = Boolean.FALSE;
                        ref$ObjectRef1.element = Boolean.FALSE;
                        break;
                    }
                    case 3: 
                    case 4: {
                        if(!A.areEqual(ref$ObjectRef0.element, Boolean.FALSE)) {
                            if(textInputServiceAndroid$TextInputCommand0 != TextInputServiceAndroid.TextInputCommand.ShowKeyboard) {
                                z = false;
                            }
                            ref$ObjectRef1.element = Boolean.valueOf(z);
                        }
                    }
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        e0.clear();
        boolean z1 = A.areEqual(ref$ObjectRef0.element, Boolean.TRUE);
        x x0 = textInputServiceAndroid0.b;
        if(z1) {
            ((InputMethodManagerImpl)x0).restartInput();
        }
        Boolean boolean0 = (Boolean)ref$ObjectRef1.element;
        if(boolean0 != null) {
            if(boolean0.booleanValue()) {
                ((InputMethodManagerImpl)x0).showSoftInput();
            }
            else {
                ((InputMethodManagerImpl)x0).hideSoftInput();
            }
        }
        if(A.areEqual(ref$ObjectRef0.element, Boolean.FALSE)) {
            ((InputMethodManagerImpl)x0).restartInput();
        }
    }
}

