package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Iterator;
import java.util.Map.Entry;

public final class r {
    public final Iterator a;
    public Map.Entry b;

    public r(ExtendableMessage generatedMessageLite$ExtendableMessage0) {
        super();
        Iterator iterator0 = generatedMessageLite$ExtendableMessage0.extensions.iterator();
        this.a = iterator0;
        if(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            this.b = (Map.Entry)object0;
        }
    }

    public void writeUntil(int v, i i0) {
        while(this.b != null && ((t)this.b.getKey()).getNumber() < v) {
            n.writeField(((t)this.b.getKey()), this.b.getValue(), i0);
            Iterator iterator0 = this.a;
            if(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                this.b = (Map.Entry)object0;
            }
            else {
                this.b = null;
            }
        }
    }
}

