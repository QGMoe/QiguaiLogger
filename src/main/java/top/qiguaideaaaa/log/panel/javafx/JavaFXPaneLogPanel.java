package top.qiguaideaaaa.log.panel.javafx;

import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.layout.Pane;
import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.cell.JavaFXControlLogCell;
import top.qiguaideaaaa.log.cell.LogCell;
import top.qiguaideaaaa.log.list.LogList;
import top.qiguaideaaaa.log.utils.LogCellConverter;

public class JavaFXPaneLogPanel<PaneClass extends Pane, JavaFXLogCell extends JavaFXControlLogCell<?>> extends JavaFXUILogPanel<PaneClass> {
    protected Class<JavaFXLogCell> cellClass;
    protected LogCellConverter<JavaFXLogCell> converter;
    protected boolean isValid = false;
    public JavaFXPaneLogPanel(LogList list, PaneClass pane, Class<JavaFXLogCell> fClass, LogCellConverter<JavaFXLogCell> converter) {
        super(list, pane);
        this.initialise(fClass,converter);
    }

    public JavaFXPaneLogPanel(LogList list, Class<JavaFXLogCell> fClass, LogCellConverter<JavaFXLogCell> converter) {
        super(list);
        this.initialise(fClass,converter);
    }

    protected void initialise(Class<JavaFXLogCell> fClass, LogCellConverter<JavaFXLogCell> converter){
        if(!(isValid = checkValid(fClass))){
            throw new ClassCastException("Type "+fClass.getName()+" doesn't extend from "+ Node.class.getName());
        }
        this.cellClass = fClass;
        this.converter = converter;
    }

    private static boolean checkValid(Class<?> fClass){
        return Node.class.isAssignableFrom(fClass);
    }

    @Override
    public boolean add(LogCell cell) {
        if(!isValid) return false;
        if(cell == null) return false;
        JavaFXLogCell cell2;
        if(cellClass.isAssignableFrom(cell.getClass())) cell2 = (JavaFXLogCell) cell;
        else cell2 = converter.getNewLogCell(cell);
        cell2.refresh();
        if(super.add(cell)){
            if(this.isReadyToDisplay()) {
                Platform.runLater(() -> this.panel.getChildren().add((Node) cell2));
            }
            return true;
        }
        return false;
    }

    @Override
    public void clear() {
        if(!isValid) return;
        this.logList.clear();
        if(!this.isReadyToDisplay()) return;
        Platform.runLater(() -> this.panel.getChildren().clear());
    }

    @Override
    public void repaint(LogLevel recordLogLevel) {
        if(!isValid) return;
        if(recordLogLevel == null) return;
        if(!this.isReadyToDisplay()) return;
        Platform.runLater(() -> {
            panel.getChildren().clear();
            for(LogCell cell: logList){
                if(cell.shouldSave(recordLogLevel)){
                    cell.hideLogPrefixes(this.getHidePrefixTypes());
                    cell.displayLogPrefixes(this.getDisplayPrefixTypes());
                    JavaFXLogCell cellToAdd;
                    if(!(cellClass.isAssignableFrom(cell.getClass()))) cellToAdd = converter.getNewLogCell(cell);
                    else cellToAdd = (JavaFXLogCell) cell;
                    cellToAdd.refresh();
                    panel.getChildren().add((Node)cellToAdd);
                }
            }
        });
    }

    public boolean isPanelValid(){
        return this.isValid;
    }

    public Class<JavaFXLogCell> getCellClass(){
        return this.cellClass;
    }
}
