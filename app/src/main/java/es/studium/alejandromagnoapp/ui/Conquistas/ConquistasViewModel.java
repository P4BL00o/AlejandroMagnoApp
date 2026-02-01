package es.studium.alejandromagnoapp.ui.Conquistas;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ConquistasViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public ConquistasViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue(" Las conquistas de Alejandro Magno incluyeron la unificación de Grecia, la destrucción del Imperio Persa y la expansión hasta la India, abarcando desde Grecia hasta el río Indo, incluyendo Asia Menor, Siria, Egipto, Mesopotamia, Persia, Bactria y partes de Asia Central, fundando ciudades clave como Alejandría y extendiendo la cultura griega (helenismo) por todo el territorio, un vasto imperio que unió a Grecia, Turquía, Iraq, Irán, Egipto y más allá.");
    }

    public LiveData<String> getText() {
        return mText;
    }
}