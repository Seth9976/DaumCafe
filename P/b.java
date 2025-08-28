package p;

import android.view.Menu;
import android.view.MenuItem;

public interface b {
    boolean onActionItemClicked(c arg1, MenuItem arg2);

    boolean onCreateActionMode(c arg1, Menu arg2);

    void onDestroyActionMode(c arg1);

    boolean onPrepareActionMode(c arg1, Menu arg2);
}

