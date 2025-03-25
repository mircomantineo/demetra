package com.example.demetra.response;

public interface ResponseHandler<T> {
        void onSuccess(T response);  // Metodo chiamato in caso di successo
        void onError(Exception e);   // Metodo chiamato in caso di errore (es. risposta non valida)
        void onFailure(Throwable t);  // Metodo chiamato in caso di fallimento (es. errore di rete)

}
