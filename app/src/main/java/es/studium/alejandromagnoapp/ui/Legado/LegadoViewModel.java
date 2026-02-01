package es.studium.alejandromagnoapp.ui.Legado;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class LegadoViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public LegadoViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("");
    }

    public LiveData<String> getText() {
        return mText;
    }
}