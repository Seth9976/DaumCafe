package f4;

import android.view.View.OnClickListener;
import android.view.View;
import com.google.android.exoplayer2.ui.TrackSelectionView;

public final class v implements View.OnClickListener {
    public final TrackSelectionView b;

    public v(TrackSelectionView trackSelectionView0) {
        super();
        this.b = trackSelectionView0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        this.b.onClick(view0);
    }
}

