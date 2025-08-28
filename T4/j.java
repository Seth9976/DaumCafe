package t4;

import android.app.Activity;
import android.content.ContextWrapper;
import androidx.fragment.app.O;
import java.util.Objects;
import u4.s;

public final class j {
    public final Activity a;

    public j(Activity activity0) {
        super();
        s.checkNotNull(activity0, "Activity must not be null");
        this.a = activity0;
    }

    public j(ContextWrapper contextWrapper0) {
        super();
        throw new UnsupportedOperationException();
    }

    public final Activity zza() {
        return this.a;
    }

    public final O zzb() {
        return (O)this.a;
    }

    public final boolean zzc() {
        return Objects.nonNull(this.a);
    }

    public final boolean zzd() {
        return this.a instanceof O;
    }
}

