package org.example.progettofinale_client.ui.login;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.StringProperty;

public record LoginUiState(
        StringProperty errorMessage,
        BooleanProperty isErrorVisible,
        BooleanProperty isErrorManaged,
        BooleanProperty LoginButtonDisabled
){};
