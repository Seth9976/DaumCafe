package aa;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.util.D0;

public final class k implements a {
    public final int b;
    public final w c;

    public k(w w0, int v) {
        this.b = v;
        this.c = w0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                w w0 = this.c;
                w0.hideSoftKeyboard();
                c c0 = w0.d;
                if(c0 != null) {
                    ((e)c0).requestCreate(w0.b.createCafeForm.etName.getEditableText().toString(), w0.b.createCafeForm.etAddress.getEditableText().toString(), w0.e.toString(), w0.b.createCafeForm.cbTermsAccept.getChecked(), w0.b.createCafeForm.cbPrivateDutyAccept.getChecked());
                }
                return L.INSTANCE;
            }
            case 1: {
                this.c.hideSoftKeyboard();
                return L.INSTANCE;
            }
            case 2: {
                this.c.hideSoftKeyboard();
                return L.INSTANCE;
            }
            case 3: {
                this.c.b(false);
                this.c.hideSoftKeyboard();
                return L.INSTANCE;
            }
            case 4: {
                this.c.b(true);
                this.c.hideSoftKeyboard();
                return L.INSTANCE;
            }
            case 5: {
                D0.newInstance(this.c.getActivity(), "https://m.cafe.daum.net/_agreement/founder").handle();
                return L.INSTANCE;
            }
            default: {
                D0.newInstance(this.c.getActivity(), "https://m.cafe.daum.net/_agreement").handle();
                return L.INSTANCE;
            }
        }
    }
}

