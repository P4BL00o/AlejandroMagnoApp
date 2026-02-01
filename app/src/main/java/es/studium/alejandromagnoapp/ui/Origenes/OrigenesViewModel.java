package es.studium.alejandromagnoapp.ui.Origenes;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class OrigenesViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public OrigenesViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("");
    }

    public LiveData<String> getText() {
        return mText;
    }
    }
