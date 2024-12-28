package top.qiguaideaaaa.log.panel.javafx;

import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.cell.JavaFXControlLogCell;
import top.qiguaideaaaa.log.cell.LogCell;
import top.qiguaideaaaa.log.list.LogList;
import top.qiguaideaaaa.log.utils.LogCellConverter;

public class VBoxLogPanel<T extends JavaFXControlLogCell<?>> extends JavaFXPaneLogPanel<VBox,T> {
    public VBoxLogPanel(LogList list, VBox pane, Class<T> fClass, LogCellConverter<T> converter) {
        super(list, pane, fClass, converter);
    }

    public VBoxLogPanel(LogList list, Class<T> fClass, LogCellConverter<T> converter) {
        super(list, fClass, converter);
    }

    @Override
    public boolean add(LogCell cell) {
        if(!isValid) return false;
        if(cell == null) return false;
        T cell2;
        if(cellClass.isAssignableFrom(cell.getClass())) cell2 = (T) cell;
        else cell2 = converter.getNewLogCell(cell);
        VBox.setVgrow((Node)cell2, Priority.ALWAYS);
        super.add(cell2);
        return true;
    }

    @Override
    public void repaint(LogLevel recordLogLevel) {
        if(!isValid) return;
        if(!this.isReadyToDisplay()) return;
        Platform.runLater(() -> {
            panel.getChildren().clear();
            for(LogCell cell: logList){
                if(cell.shouldSave(recordLogLevel)){
                    cell.hideLogPrefixes(this.getHidePrefixTypes());
                    cell.displayLogPrefixes(this.getDisplayPrefixTypes());
                    T cellToAdd;
                    if(!(cellClass.isAssignableFrom(cell.getClass()))) cellToAdd = converter.getNewLogCell(cell);
                    else cellToAdd = (T) cell;
                    VBox.setVgrow((Node) cellToAdd,Priority.ALWAYS);
                    cellToAdd.refresh();
                    panel.getChildren().add((Node)cellToAdd);
                }
            }
        });
    }
}
