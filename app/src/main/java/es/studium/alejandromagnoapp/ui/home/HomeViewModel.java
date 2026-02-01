package es.studium.alejandromagnoapp.ui.home;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class HomeViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public HomeViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("Esto es el menu, en el que puedes seleccionar las diferente informacion que tiene la aplicacion" +
                "sobre alejandro magno, en las tres barras superiores podras seleccionar la informacion que mas te  interese sobre:" +
                "\n" +
                "\n-Orígenes, -País, -Conquistas,-Legado");
    }

    public LiveData<String> getText() {
        return mText;
    }
}