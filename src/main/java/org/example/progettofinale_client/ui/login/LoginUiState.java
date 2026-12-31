package org.example.progettofinale_client.ui.login;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.StringProperty;

/**
 * Represents the UI state for the login view, including error messages and button states.
 * @param errorMessage the error message to display
 * @param isErrorVisible indicates whether the error message should be visible
 * @param isErrorManaged indicates whether the error message should be managed in the layout
 * @param LoginButtonDisabled indicates whether the login button should be disabled
**/
public record LoginUiState(
        StringProperty errorMessage,
        BooleanProperty isErrorVisible,
        BooleanProperty isErrorManaged,
        BooleanProperty LoginButtonDisabled
){};
