package es.studium.alejandromagnoapp.ui.Pais;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class PaisViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public PaisViewModel() {
        mText = new MutableLiveData<>();

        mText.setValue("Alejandro Magno era de Macedonia, un antiguo reino situado al norte de la actual Grecia, y nació allí alrededor del 356 a.C., siendo hijo del rey Filipo II. Aunque su lugar de origen es el Reino de Macedonia, su figura es disputada entre Grecia y el actual país de Macedonia del Norte, pero él pertenecía a la antigua Macedonia, cuna de su dinastía. ");
    }

    public LiveData<String> getText() {
        return mText;
    }
}