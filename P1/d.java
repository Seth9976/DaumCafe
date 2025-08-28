package p1;

import android.util.Log;
import androidx.lifecycle.Y;
import java.io.PrintWriter;
import q1.c;

public final class d implements Y {
    public final c b;

    public d(c c0) {
        super();
        this.b = c0;
    }

    public void dump(String s, PrintWriter printWriter0) {
        printWriter0.print(s);
        printWriter0.print("mDeliveredData=");
        printWriter0.println(false);
    }

    @Override  // androidx.lifecycle.Y
    public void onChanged(Object object0) {
        if(g.c) {
            Log.v("LoaderManager", "  onLoadFinished in " + this.b + ": " + this.b.dataToString(object0));
        }
        throw null;
    }

    @Override
    public String toString() {
        throw null;
    }
}

