package top.qiguaideaaaa.log.cell;

import javafx.scene.Node;

public interface JavaFXControlLogCell<T extends Node> extends LogCell{
    boolean isDisable();
    void setStyle(String style);
    void setMaxWidth(double value);
    void setMaxHeight(double value);
}
