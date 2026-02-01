 package es.studium.alejandromagnoapp.ui.Legado;
import androidx.lifecycle.ViewModelProvider;
import android.os.Bundle;
import androidx.annotation.NonNull; import androidx.annotation.Nullable; import androidx.fragment.app.Fragment;
import android.view.LayoutInflater; import android.view.View; import android.view.ViewGroup;
import es.studium.alejandromagnoapp.R;


public class LegadoFragment extends Fragment {
    private LegadoViewModel mViewModel;

    public static LegadoFragment newInstance() {
        return new LegadoFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_legado, container, false);
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(LegadoViewModel.class);
        // TODO: Use the ViewModel
    }








}
