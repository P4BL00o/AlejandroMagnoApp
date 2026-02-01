package es.studium.alejandromagnoapp.ui.Pais;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import es.studium.alejandromagnoapp.databinding.FragmentPaisBinding;

public class PaisFragment extends Fragment {

    private FragmentPaisBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        PaisViewModel homeViewModel =
                new ViewModelProvider(this).get(PaisViewModel.class);

        binding = FragmentPaisBinding.inflate(inflater, container, false);
        View root = binding.getRoot();


        final TextView textView = binding.menuPais;
        homeViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}