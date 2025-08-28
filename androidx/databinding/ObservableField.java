package androidx.databinding;

import java.io.Serializable;

public class ObservableField extends c implements Serializable {
    private Object mValue;
    static final long serialVersionUID = 1L;

    public ObservableField() {
        super();
    }

    public ObservableField(Object object0) {
        super();
        this.mValue = object0;
    }

    public ObservableField(o[] arr_o) {
        super(arr_o);
    }

    public Object get() {
        return this.mValue;
    }

    public void set(Object object0) {
        if(object0 != this.mValue) {
            this.mValue = object0;
            this.notifyChange();
        }
    }
}

